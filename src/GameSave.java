import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Stack;

public class GameSave {
    private static final String LEGACY_CARD_FILEPATH = "/img/cards/placeholderCard16x26.png";
    private static final String STATS = "name, health, maxHealth, money, shield, armor, energy, deckCapacity, discardCapacity";
    private static final String STATS_SCHEMA = "name TEXT NOT NULL, health INTEGER NOT NULL, maxHealth INTEGER NOT NULL, "
        + "money INTEGER NOT NULL, shield INTEGER NOT NULL, armor INTEGER NOT NULL, energy INTEGER NOT NULL, "
        + "deckCapacity INTEGER NOT NULL, discardCapacity INTEGER NOT NULL";
    private static final String CARD_FIELDS = "pile, position, id, name, type, damageType, blockType, specialType, energyCost, power, filepath";
    private static final String CARD_SCHEMA = "pile TEXT NOT NULL, position INTEGER NOT NULL, id TEXT, name TEXT, "
        + "type TEXT, damageType TEXT, blockType TEXT, specialType TEXT, energyCost INTEGER NOT NULL, "
        + "power INTEGER NOT NULL, filepath TEXT NOT NULL";

    public static boolean saveGame(Player player, String fileName){
        CombatLog combatLog = Game.getCombatLog();
        if(combatLog != null && !combatLog.canSaveOrLoad()){
            System.err.println("Cannot save during an animation or enemy turn.");
            return false;
        }

        try(Connection connection = DriverManager.getConnection("jdbc:sqlite:" + fileName);
            Statement statement = connection.createStatement()){
            connection.setAutoCommit(false);

            try {
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS player (" + STATS_SCHEMA + ")");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS cards (" + CARD_SCHEMA
                    + ", PRIMARY KEY (pile, position))");
                if(!hasCardFilepath(statement)){
                    statement.executeUpdate("ALTER TABLE cards ADD COLUMN filepath TEXT NOT NULL DEFAULT '"
                        + LEGACY_CARD_FILEPATH + "'");
                }
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS combat (roundCount INTEGER NOT NULL, "
                    + "playerTurn INTEGER NOT NULL, combatResult INTEGER NOT NULL, nextEnemy INTEGER NOT NULL, "
                    + "enemyCount INTEGER NOT NULL)");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS enemies (enemyPosition INTEGER PRIMARY KEY, "
                    + STATS_SCHEMA + ")");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS enemy_cards (enemyPosition INTEGER NOT NULL, "
                    + CARD_SCHEMA + ", PRIMARY KEY (enemyPosition, pile, position))");

                statement.executeUpdate("DELETE FROM enemy_cards");
                statement.executeUpdate("DELETE FROM enemies");
                statement.executeUpdate("DELETE FROM combat");
                statement.executeUpdate("DELETE FROM cards");
                statement.executeUpdate("DELETE FROM player");

                saveFighter(connection, player, -1);
                if(combatLog != null && player == Game.getPlayer()){
                    ArrayList<Enemy> enemies = combatLog.getEnemies();
                    try(PreparedStatement combat = connection.prepareStatement(
                        "INSERT INTO combat (roundCount, playerTurn, combatResult, nextEnemy, enemyCount) VALUES (?, ?, ?, ?, ?)")){
                        combat.setInt(1, combatLog.getRoundCount());
                        combat.setBoolean(2, combatLog.isPlayerTurn());
                        combat.setInt(3, combatLog.getCombatResult());
                        combat.setInt(4, combatLog.getEnemyIndex());
                        combat.setInt(5, enemies.size());
                        combat.executeUpdate();
                    }
                    for(int i = 0; i < enemies.size(); i++){
                        saveFighter(connection, enemies.get(i), i);
                    }
                }
                connection.commit();
                return true;
            }
            catch(SQLException e){
                connection.rollback();
                throw e;
            }
        }
        catch(SQLException e){
            System.err.println("Error saving game to " + new File(fileName).getAbsolutePath() + ": " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    private static void saveFighter(Connection connection, Player fighter, int enemyPosition) throws SQLException {
        String statsSql = "INSERT INTO player (" + STATS + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String cardsSql = "INSERT INTO cards (" + CARD_FIELDS + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        if(enemyPosition >= 0){
            statsSql = "INSERT INTO enemies (" + STATS + ", enemyPosition) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            cardsSql = "INSERT INTO enemy_cards (" + CARD_FIELDS
                + ", enemyPosition) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        }

        Deck deck = fighter.getDeck();
        Deck discard = fighter.getDiscard();
        ArrayList<Card> hand = fighter.getHand();
        try(PreparedStatement stats = connection.prepareStatement(statsSql);
            PreparedStatement cards = connection.prepareStatement(cardsSql)){
            stats.setString(1, fighter.getName());
            stats.setInt(2, fighter.getHealth());
            stats.setInt(3, fighter.getMaxHealth());
            stats.setInt(4, fighter.getMoney());
            stats.setInt(5, fighter.getShield());
            stats.setInt(6, fighter.getArmor());
            stats.setInt(7, fighter.getEnergy());
            stats.setInt(8, deck.getMaxSize());
            stats.setInt(9, discard.getMaxSize());
            if(enemyPosition >= 0){
                stats.setInt(10, enemyPosition);
                cards.setInt(12, enemyPosition);
            }
            stats.executeUpdate();
            for(int i = 0; i < deck.getSize(); i++){
                saveCard(cards, "deck", i, deck.getCard(i));
            }
            for(int i = 0; i < hand.size(); i++){
                saveCard(cards, "hand", i, hand.get(i));
            }
            for(int i = 0; i < discard.getSize(); i++){
                saveCard(cards, "discard", i, discard.getCard(i));
            }
        }
    }

    public static boolean loadGame(String fileName){
        CombatLog activeCombat = Game.getCombatLog();
        if(activeCombat != null && !activeCombat.canSaveOrLoad()){
            System.err.println("Cannot load during an animation or enemy turn.");
            return false;
        }
        if(!new File(fileName).exists()){
            System.err.println("No saved game found at " + new File(fileName).getAbsolutePath());
            return false;
        }

        Player player;
        CombatLog combatLog = null;
        try(Connection connection = DriverManager.getConnection("jdbc:sqlite:" + fileName);
            Statement statement = connection.createStatement();
            Statement cardStatement = connection.createStatement()){
            connection.setAutoCommit(false);

            String cardsSql = "SELECT *";
            if(!hasCardFilepath(cardStatement)){
                cardsSql += ", '" + LEGACY_CARD_FILEPATH + "' AS filepath";
            }
            try(ResultSet playerRow = statement.executeQuery("SELECT * FROM player")){
                if(!playerRow.next()){
                    System.err.println("No saved player found in " + new File(fileName).getAbsolutePath());
                    return false;
                }
                player = loadFighter(playerRow, cardStatement, cardsSql + " FROM cards", false);
            }

            boolean hasCombat;
            try(ResultSet tables = statement.executeQuery(
                "SELECT name FROM sqlite_master WHERE type = 'table' AND name = 'combat'")){
                hasCombat = tables.next();
            }
            if(hasCombat){
                try(ResultSet combat = statement.executeQuery("SELECT * FROM combat")){
                    if(combat.next()){
                        ArrayList<Enemy> enemies = new ArrayList<>();
                        try(Statement enemyStatement = connection.createStatement();
                            ResultSet enemyRows = enemyStatement.executeQuery("SELECT * FROM enemies ORDER BY enemyPosition")){
                            while(enemyRows.next()){
                                int position = enemyRows.getInt("enemyPosition");
                                if(position != enemies.size()){
                                    throw new SQLException("Invalid enemy order.");
                                }
                                enemies.add((Enemy)loadFighter(enemyRows, cardStatement,
                                    "SELECT * FROM enemy_cards WHERE enemyPosition = " + position, true));
                            }
                        }
                        int round = combat.getInt("roundCount");
                        int result = combat.getInt("combatResult");
                        int nextEnemy = combat.getInt("nextEnemy");
                        boolean playerTurn = combat.getBoolean("playerTurn");
                        combatLog = new CombatLog(player, enemies, false);
                        if(round < 1 || combatLog.getCombatResult() != result || playerTurn != (result == 0)
                            || nextEnemy < 0 || nextEnemy > enemies.size() || enemies.size() != combat.getInt("enemyCount")
                            || combat.next()){
                            throw new SQLException("Invalid saved combat state.");
                        }
                        combatLog.restoreState(round, playerTurn, result, nextEnemy);
                    }
                }
            }
            connection.commit();
        }
        catch(SQLException | IllegalArgumentException e){
            System.err.println("Error loading game from " + new File(fileName).getAbsolutePath() + ": " + e.getMessage());
            e.printStackTrace();
            return false;
        }

        if(combatLog == null){
            Game.setPlayer(player);
        }
        else {
            Game.restoreCombat(player, combatLog);
        }
        return true;
    }

    private static Player loadFighter(ResultSet stats, Statement statement, String cardsSql, boolean enemy) throws SQLException {
        Stack<Card> deckCards = new Stack<>();
        ArrayList<Card> hand = new ArrayList<>();
        Stack<Card> discardCards = new Stack<>();
        try(ResultSet cards = statement.executeQuery(cardsSql + " ORDER BY pile, position")){
            while(cards.next()){
                Card card = loadCard(cards);
                switch(cards.getString("pile")){
                    case "deck":
                        deckCards.push(card);
                        break;
                    case "hand":
                        hand.add(card);
                        break;
                    case "discard":
                        discardCards.push(card);
                        break;
                    default:
                        throw new SQLException("Unknown card pile.");
                }
            }
        }

        Deck deck = new Deck(stats.getInt("deckCapacity"), deckCards);
        Player fighter;
        if(enemy){
            fighter = new Enemy(stats.getString("name"), stats.getInt("maxHealth"), deck);
        }
        else {
            fighter = new Player(stats.getString("name"), stats.getInt("maxHealth"), deck);
        }
        fighter.setStats(stats.getInt("health"), stats.getInt("money"), stats.getInt("shield"),
            stats.getInt("armor"), stats.getInt("energy"));
        fighter.setDiscard(new Deck(stats.getInt("discardCapacity"), discardCards));
        fighter.getHand().addAll(hand);
        return fighter;
    }

    private static boolean hasCardFilepath(Statement statement) throws SQLException {
        try(ResultSet columns = statement.executeQuery("PRAGMA table_info(cards)")){
            while(columns.next()){
                if(columns.getString("name").equals("filepath")){
                    return true;
                }
            }
        }
        return false;
    }

    private static void saveCard(PreparedStatement statement, String pile, int position, Card card) throws SQLException {
        statement.setString(1, pile);
        statement.setInt(2, position);
        statement.setString(3, card.getId());
        statement.setString(4, card.getName());
        statement.setString(5, Objects.toString(card.getType(), null));
        statement.setString(6, Objects.toString(card.getDamageType(), null));
        statement.setString(7, Objects.toString(card.getBlockType(), null));
        statement.setString(8, Objects.toString(card.getSpecialType(), null));
        statement.setInt(9, card.getEnergyCost());
        statement.setInt(10, card.getPower());
        statement.setString(11, card.getFilepath());
        statement.executeUpdate();
    }

    private static Card loadCard(ResultSet cards) throws SQLException {
        String typeName = cards.getString("type");
        Card.Type type = null;
        if(typeName != null){
            type = Card.Type.valueOf(typeName);
        }
        String damageTypeName = cards.getString("damageType");
        Card.DamageType damageType = null;
        if(damageTypeName != null){
            damageType = Card.DamageType.valueOf(damageTypeName);
        }
        String blockTypeName = cards.getString("blockType");
        Card.BlockType blockType = null;
        if(blockTypeName != null){
            blockType = Card.BlockType.valueOf(blockTypeName);
        }
        String specialTypeName = cards.getString("specialType");
        Card.SpecialType specialType = null;
        if(specialTypeName != null){
            specialType = Card.SpecialType.valueOf(specialTypeName);
        }

        return new Card(cards.getString("id"), cards.getString("name"), type, damageType, blockType,
            specialType, cards.getInt("energyCost"), cards.getInt("power"), cards.getString("filepath"));
    }
}

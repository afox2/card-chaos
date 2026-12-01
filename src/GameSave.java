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

    public static void saveGame(Player player, String fileName){
        Deck deck = player.getDeck();
        ArrayList<Card> hand = player.getHand();
        Deck discard = player.getDiscard();

        try(Connection connection = DriverManager.getConnection("jdbc:sqlite:" + fileName);
            Statement statement = connection.createStatement()){
            connection.setAutoCommit(false);

            try {
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS player ("
                    + "name TEXT NOT NULL, health INTEGER NOT NULL, maxHealth INTEGER NOT NULL, "
                    + "money INTEGER NOT NULL, shield INTEGER NOT NULL, armor INTEGER NOT NULL, "
                    + "energy INTEGER NOT NULL, deckCapacity INTEGER NOT NULL, discardCapacity INTEGER NOT NULL)");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS cards ("
                    + "pile TEXT NOT NULL, position INTEGER NOT NULL, id TEXT, name TEXT, "
                    + "type TEXT, damageType TEXT, blockType TEXT, specialType TEXT, "
                    + "energyCost INTEGER NOT NULL, power INTEGER NOT NULL, filepath TEXT NOT NULL, "
                    + "PRIMARY KEY (pile, position))");
                if(!hasCardFilepath(statement)){
                    statement.executeUpdate("ALTER TABLE cards ADD COLUMN filepath TEXT NOT NULL DEFAULT '"
                        + LEGACY_CARD_FILEPATH + "'");
                }
                statement.executeUpdate("DELETE FROM cards");
                statement.executeUpdate("DELETE FROM player");

                String playerSql = "INSERT INTO player (name, health, maxHealth, money, shield, armor, "
                    + "energy, deckCapacity, discardCapacity) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try(PreparedStatement playerStatement = connection.prepareStatement(playerSql)){
                    playerStatement.setString(1, player.getName());
                    playerStatement.setInt(2, player.getHealth());
                    playerStatement.setInt(3, player.getMaxHealth());
                    playerStatement.setInt(4, player.getMoney());
                    playerStatement.setInt(5, player.getShield());
                    playerStatement.setInt(6, player.getArmor());
                    playerStatement.setInt(7, player.getEnergy());
                    playerStatement.setInt(8, deck.getMaxSize());
                    playerStatement.setInt(9, discard.getMaxSize());
                    playerStatement.executeUpdate();
                }

                String cardsSql = "INSERT INTO cards (pile, position, id, name, type, damageType, blockType, "
                    + "specialType, energyCost, power, filepath) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try(PreparedStatement cardStatement = connection.prepareStatement(cardsSql)){
                    for(int i = 0; i < deck.getSize(); i++){
                        saveCard(cardStatement, "deck", i, deck.getCard(i));
                    }
                    for(int i = 0; i < hand.size(); i++){
                        saveCard(cardStatement, "hand", i, hand.get(i));
                    }
                    for(int i = 0; i < discard.getSize(); i++){
                        saveCard(cardStatement, "discard", i, discard.getCard(i));
                    }
                }

                connection.commit();
            }
            catch(SQLException e){
                connection.rollback();
                throw e;
            }
        }
        catch(SQLException e){
            System.out.println("Error saving game: " + e.getMessage());
        }
    }

    public static void loadGame(String fileName){
        if(!new File(fileName).exists()){
            System.out.println("No saved game found.");
            return;
        }

        Player player;
        try(Connection connection = DriverManager.getConnection("jdbc:sqlite:" + fileName)){
            connection.setAutoCommit(false);
            try(Statement statement = connection.createStatement();
                Statement cardStatement = connection.createStatement();
                ResultSet playerRow = statement.executeQuery("SELECT * FROM player")){
                if(!playerRow.next()){
                    System.out.println("No saved game found.");
                    return;
                }

                Stack<Card> deckCards = new Stack<>();
                ArrayList<Card> hand = new ArrayList<>();
                Stack<Card> discardCards = new Stack<>();

                String cardsSql = "SELECT *";
                if(!hasCardFilepath(cardStatement)){
                    cardsSql += ", '" + LEGACY_CARD_FILEPATH + "' AS filepath";
                }
                cardsSql += " FROM cards ORDER BY pile, position";

                try(ResultSet cards = cardStatement.executeQuery(cardsSql)){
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

                player = new Player(playerRow.getString("name"), playerRow.getInt("maxHealth"),
                    new Deck(playerRow.getInt("deckCapacity"), deckCards));
                player.setStats(playerRow.getInt("health"), playerRow.getInt("money"), playerRow.getInt("shield"),
                    playerRow.getInt("armor"), playerRow.getInt("energy"));
                player.setDiscard(new Deck(playerRow.getInt("discardCapacity"), discardCards));
                player.getHand().addAll(hand);
            }
            connection.commit();
        }
        catch(SQLException | IllegalArgumentException e){
            System.out.println("Error loading game: " + e.getMessage());
            return;
        }

        Game.setPlayer(player);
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

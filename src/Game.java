import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Game {
    private static Player player;
    private static CombatLog combatLog;
    private static char gameState = 'm';
    private static int countdown;
    private static int moveCountdown;
    private static int movingDir;
    /*
    c = combat
    m = map
    s = shop
    */

    public static void init() {
        player = new Player("Player", 100, createPlaceholderDeck());
        moveCountdown = 0;
        WorldMap.init();
    }

    public static void startCombat(boolean startFresh) {
        if (startFresh) {
            player.shuffleDeck();
        }
        countdown = 150;
        //double rand = (new Random()).nextDouble();
        String enemyName = "Slime";
        if (WorldMap.getMapValue() == 3) {
            enemyName = "Golem";
        } else if (WorldMap.getMapValue() == 2) {
            enemyName = "Skeleton";
        }
        Enemy enemy = new Enemy(enemyName, 100);
        if (enemyName.equals("Slime")) {
            enemy.getDeck().addCard(Card.verySmallAttack());
            enemy.getDeck().addCard(Card.smallAttack());
        }
        else if (enemyName.equals("Skeleton")) {
            enemy.getDeck().addCard(Card.smallAttack());
            enemy.getDeck().addCard(Card.normalAttack());
            enemy.changeHealth(200);
        }
        else {
            enemy.getDeck().addCard(Card.heavyAttack());
            enemy.changeHealth(400);
        }
        ArrayList<Enemy> enemies = new ArrayList<>();
        enemies.add(enemy);
        combatLog = new CombatLog(player, enemies, startFresh);
        gameState = 'c';
    }

    public static void frame() {
        switch (gameState) {
            case 'c':
                combatFrame();
                if (combatLog.getCombatResult() != 0) {
                    countdown--;
                }
                if (countdown < 1) {
                    gameState = 'm';
                }
                break;
            case 'm':
                mapFrame();
                if (moveCountdown > 0) {
                    WorldMap.movePlayer(movingDir, false);
                    moveCountdown--;
                }
            break;
        }
    }

    private static void combatFrame() {
        combatLog.CurrCombat();
    }

    private static void mapFrame() {

    }

    public static char getGameState() {
        return gameState;
    }

    public static ArrayList<Card> getCards() {
        return player.getHand();
    }

    public static int getDeckSize() {
        return player.getDeck().getSize();
    }

    public static BufferedImage getTopCard() {
        Card card = player.getDeck().peek();
        if (card == null) {
            return null;
        }
        return card.getSprite();
    }

    public static Enemy getEnemy() {
        ArrayList<Enemy> enemies = combatLog.getEnemies();
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                return enemy;
            }
        }
        if (enemies.isEmpty()) {
            return null;
        }
        return enemies.get(0);
    }

    public static CombatLog getCombatLog() {
        return combatLog;
    }

    private static Deck createPlaceholderDeck() {
        Deck deck = new Deck(10);
        deck.addCard(Card.smallAttack());
        deck.addCard(Card.normalAttack());
        deck.addCard(Card.normalAttack());
        deck.addCard(Card.heavyAttack());
        deck.addCard(Card.normalShield());
        deck.addCard(Card.normalShield());
        deck.addCard(Card.basicHealing());
        deck.addCard(Card.basicHealing());
        deck.addCard(Card.Fireball());
        deck.addCard(Card.lightningBolt());
        deck.shuffle();
        return deck;
    }

    public static void click(boolean left, int x, int y) {
        switch (gameState) {
            case 'c':
                if (!left || !combatLog.isCombatActive() || !combatLog.isPlayerTurn()) {
                    break;
                }
                if (combatLog.isPlayerTurn() && x >= 94 && x <= 113 && y >= 71 && y <= 83) {
                    combatLog.endPlayerTurn();
                    break;
                }
                System.out.println(x + " " + y);
                if (combatLog.isPlayerTurn() && x > 116 && x < 136 && y > 72 && y < 81) {
                    gameState = 'm';
                }
                for (int i = 0; i < Math.min(4, player.getHand().size()); i++) {
                    int cardX = i * 18 + 21;
                    if (x >= cardX && x < cardX + 16 && y >= 61 && y < 87) {
                        combatLog.playCard(i, getEnemy());
                        break;
                    }
                }
                break;

            case 'm':

            case 's':

        }
    }

    public static void keyPress(int key) {
        switch (gameState) {
            case 'm':
                if (moveCountdown == 0) {
                    WorldMap.movePlayer(key, true);
                    movingDir = key;
                    moveCountdown = 17;
                }
        }
        if (key == KeyEvent.VK_9) {
            player.takeDamage(10);
        }
        if (key == KeyEvent.VK_0) {
            combatLog.getEnemies().get(0).takeDamage(10);
        }
        
    }

    public static Player getPlayer() {
        return player;
    }

    static void setPlayer(Player player) {
        Game.player = player;
        if (gameState == 'c') {
            startCombat(false);
        }
    }

    static void restoreCombat(Player player, CombatLog combatLog) {
        Game.player = player;
        Game.combatLog = combatLog;
        countdown = 150;
        gameState = 'c';
    }
}

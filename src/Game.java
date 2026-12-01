import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

public class Game {
    private static Player player;
    private static char gameState;
    /*
    c = combat
    m = map
    s = shop
    */

    public static void init() {
        player = new Player("Player", 100, createPlaceholderDeck());
        gameState = 'c';
    }

    public static void frame() {
        switch (gameState) {
            case 'c':
                combatFrame();
        }
    }

    private static void combatFrame() {
        if (player.getHand().size() < 4) {
            player.updateHand();
        }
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
        return player.getDeck().peek().getSprite();
    }

    private static Deck createPlaceholderDeck() {
        Deck deck = new Deck(10);
        deck.addCard(Card.verySmallAttack());
        deck.addCard(Card.lesserHealing());
        deck.addCard(Card.normalShield());
        deck.addCard(Card.Fireball());
        for (int i = 0; i < 6; i++) {
            deck.addCard(Card.basicHealing());
        }
        deck.shuffle();
        return deck;
    }

    public static void click(boolean left, int x, int y) {
        switch (gameState) {
            case 'c':
                combatButtonCheck(x, y);
            case 'm':

            case 's':

        }
    }

    private static void combatButtonCheck(int x, int y) {
        System.out.println(x + " " + y);
        if (y > 60 && y < 87) {
            if (x > 20 && x < 37) {
                player.playCard(0);
            } else if (x > 38 && x < 55) {
                player.playCard(1);
            } else if (x > 56 && x < 73) {
                player.playCard(2);
            } else if (x > 74 && x < 91) {
                player.playCard(3);
            }
        }
    }

    public static Player getPlayer() {
        return player;
    }

    static void setPlayer(Player player) {
        Game.player = player;
    }
}

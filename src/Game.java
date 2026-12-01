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

            case 'm':

            case 's':

        }
    }

    public static Player getPlayer() {
        return player;
    }

    static void setPlayer(Player player) {
        Game.player = player;
    }
}

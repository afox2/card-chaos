import java.awt.image.BufferedImage;
import java.io.IOException;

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
        gameState = 'm';
    }

    private static Deck createPlaceholderDeck() {
        Deck deck = new Deck(10);
        deck.addCard(Card.verySmallAttack());
        deck.addCard(Card.lesserHealing());
        deck.addCard(Card.normalShield());
        deck.addCard(Card.Fireball());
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

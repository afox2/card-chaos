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
        player = new Player("Player", 100);
        gameState = 'm';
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

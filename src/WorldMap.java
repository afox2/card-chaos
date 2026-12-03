import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

public class WorldMap {
    private static int[][] map;
    private static int playerX;
    private static int playerY;
    private static SpriteSheet playerSprite;
    /*
    0 = clear
    1 = enemy
    2 = boss?
    */

    public static void init() {
        /*
        int[][] temp = {{1,1,0,0,0,1,1},
                        {1,1,1,0,1,1,1},
                        {1,1,1,0,1,1,1},
                        {1,1,1,1,1,1,1},
                        {1,1,1,1,1,1,1}};
        */
        int[][] temp = {{0,0,0,0,0,0,0},
                        {1,0,0,0,0,0,1},
                        {0,0,0,0,0,0,0},
                        {0,0,1,0,0,0,0},
                        {1,0,0,1,0,0,0}};
        map = temp;
        playerX = 70;
        playerY = 36;
        playerSprite = new SpriteSheet("/img/maps/playerMapIcon19x19.png", 1, 4);
    }

    public static int getX() {
        return playerX;
    }

    public static int getY() {
        return playerY;
    }

    public static BufferedImage getPlayerSprite(int id) {
        return playerSprite.getSprite(id % 4);
    }

    public static void movePlayer(int dir) {
        switch (dir) {
            case KeyEvent.VK_LEFT:
                if (playerX > 16) {
                    playerX -= 18;
                }
                break;
            case KeyEvent.VK_RIGHT:
                if (playerX < 124) {
                    playerX += 18;
                }
                break;
            case KeyEvent.VK_UP:
                if (playerY > 0) {
                    playerY -= 18;
                }
                break;
            case KeyEvent.VK_DOWN:
                if (playerY < 72) {
                    playerY += 18;
                }
                break;
            default:
                return;
        }
        if (map[playerY / 18][playerX / 18] == 1) {
            Game.startCombat(true);
        }
    }
}

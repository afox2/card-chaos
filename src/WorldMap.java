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
        int[][] temp = {{1,1,0,0,0,1,1},
                        {1,1,1,0,1,1,1},
                        {1,1,1,0,1,1,1},
                        {1,1,1,1,1,1,1},
                        {1,1,1,1,1,1,1}};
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
        System.out.println("a");
        return playerSprite.getSprite(id % 4);
    }
}

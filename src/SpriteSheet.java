import java.awt.image.BufferedImage;
import java.awt.Graphics2D;

public class SpriteSheet {
    private BufferedImage sheet;
    private int rows;
    private int cols;
    private BufferedImage[] sprites;

    public SpriteSheet(BufferedImage sheet, int rows, int cols) {
        this.sheet = sheet;
        this.rows = rows;
        this.cols = cols;
    }

    public BufferedImage[] getSprites() {
        int width = sheet.getWidth() / cols;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

            }
        }
    }
}

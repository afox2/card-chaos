import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import javax.imageio.ImageIO;

public class SpriteSheet {
    private BufferedImage sheet;
    private int rows;
    private int cols;
    private BufferedImage[] sprites;

    public SpriteSheet(String fileName, int rows, int cols) {
        try {
        sheet = ImageIO.read(getClass().getResourceAsStream(fileName));
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.rows = rows;
        this.cols = cols;
        createSprites();
    }

    private void createSprites() {
        int width = sheet.getWidth() / cols;
        int height = sheet.getHeight() / rows;
        sprites = new BufferedImage[rows * cols];
        BufferedImage sprite;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sprite = new BufferedImage(width, height, sheet.getType());
                Graphics2D g2d = sprite.createGraphics();
                g2d.drawImage(sheet, 0, 0, width, height, j * width, i * height, (j + 1) * width, (i + 1) * height, null);
                g2d.dispose();
                sprites[i * cols + j] = sprite;
            }
        }
    }

    public BufferedImage getSprite(int index) {
        return sprites[index % sprites.length];
    }

    public int getSize() {
        return sprites.length;
    }
}

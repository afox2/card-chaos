import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Stack;

import javax.imageio.ImageIO;
import javax.swing.*;

public class Panel extends JPanel implements ActionListener {
    // delay is the number of ms between each frame
    // window length and height are the dimensions of the image that gets drawn to the frame
    static final int DELAY = 20;
    static final int WINDOW_WIDTH = 30 * 16;
    static final int WINDOW_HEIGHT = 30 * 9;
    static int frame = 0;
    private final Image cardEnergy = new ImageIcon(getClass().getResource("/img/battles/energy10x8.png")).getImage();
    private final Image energyLeft = new ImageIcon(getClass().getResource("/img/battles/energyLeft9x10.png")).getImage();
    private final Rectangle saveButton = new Rectangle(108, 8, 24, 11);
    private final Rectangle loadButton = new Rectangle(134, 8, 24, 11);
    private String saveMessage = "";
    private long saveMessageUntil;
    Timer timer;

    Panel() {
        this.setPreferredSize(new Dimension(WINDOW_WIDTH,WINDOW_HEIGHT));
        this.setBackground(Color.black);
        this.setFocusable(true);
        this.addKeyListener(new Listener());
        this.addMouseListener(new MouseListen(this));
        start();
    }

    public void start() {
        timer = new Timer(DELAY, this);
        Game.init();
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        try {
            draw(g);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics g) throws IOException {
        // img is what gets pasted into the window every frame, edit that right before g2d.dispose() to change what gets drawn
        // its dimensions are currently 512x288
        BufferedImage img = new BufferedImage(WINDOW_WIDTH / 3,WINDOW_HEIGHT / 3,BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = img.createGraphics();

        g2d = drawMap(g2d);

        switch (Game.getGameState()) {
            case 'c':
                g2d = drawCharacters(g2d);
                g2d = drawUI(g2d);
                g2d = drawCards(g2d);
                break;
            case 'm':
                g2d = drawMapIcons(g2d);
                break;
        }
        


        g2d.dispose();
        drawFrame(g, img);
    }

    private Graphics2D drawMapIcons(Graphics2D g2d) {
        g2d.drawImage(WorldMap.getPlayerSprite(frame), WorldMap.getX(), WorldMap.getY(), null);
        return g2d;
    }

    private Graphics2D drawMap(Graphics2D g2d) throws IOException {
        BufferedImage map;
        switch (Game.getGameState()) {
            case 'c':
                map = ImageIO.read(getClass().getResourceAsStream("/img/battles/forestBattle160x90.png"));
                break;
            case 'm':
                map = ImageIO.read(getClass().getResourceAsStream("/img/maps/forestMap160x90.png"));
                break;
            default:
                map = ImageIO.read(getClass().getResourceAsStream("/img/littleGuy.png"));
                break;
        }


        g2d.drawImage(map, 0, 0, WINDOW_WIDTH / 3, WINDOW_HEIGHT / 3, null);
        return g2d;
    }

    private Graphics2D drawCharacters(Graphics2D g2d) throws IOException {
        BufferedImage playerSprite = Game.getPlayer().getPlayerSprite(3, frame / 10);
        g2d.drawImage(playerSprite, 10, 10,this);

        if (Game.getEnemy() != null) {
            BufferedImage enemySprite = Game.getEnemy().getPlayerSprite(3, frame / 10);
            g2d.drawImage(enemySprite, 125, 30,this);
        }
        return g2d;
    }

    private Graphics2D drawUI(Graphics2D g2d) throws IOException {
        Player player = Game.getPlayer();
        BufferedImage healthBar = ImageIO.read(getClass().getResourceAsStream("/img/battles/HPBar160x7.png"));
        g2d.drawImage(healthBar, 0, 0, null);
        g2d.setColor(Color.RED);
        g2d.fillRect(11, 1, (int)(65 * ((double)player.getHealth() / player.getMaxHealth())), 5);
        Enemy enemy = Game.getEnemy();
        if (enemy != null && enemy.getMaxHealth() > 0) {
            int enemyHP = (int)(65 * ((double)enemy.getHealth() / enemy.getMaxHealth()));
            g2d.fillRect(149 - enemyHP, 1, enemyHP, 5);
        }
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font(Font.MONOSPACED, Font.BOLD, 8));
        drawEnergy(g2d, energyLeft, player.getEnergy(), 140, 60, 9, 10);
        CombatLog combatLog = Game.getCombatLog();
        String round = "Round " + combatLog.getRoundCount();
        g2d.drawString(round, (160 - g2d.getFontMetrics().stringWidth(round)) / 2, 15);
        if (combatLog.canSaveOrLoad()) {
            g2d.setFont(new Font("Tahoma", Font.PLAIN, 7));
            drawSaveButton(g2d, saveButton, "SAVE");
            drawSaveButton(g2d, loadButton, "LOAD");
            g2d.setFont(new Font(Font.MONOSPACED, Font.BOLD, 8));
        }
        if (System.currentTimeMillis() < saveMessageUntil) {
            int width = g2d.getFontMetrics().stringWidth(saveMessage);
            g2d.setColor(new Color(17, 38, 91));
            g2d.fillRect((160 - width) / 2 - 2, 19, width + 4, 10);
            g2d.setColor(Color.WHITE);
            g2d.drawString(saveMessage, (160 - width) / 2, 27);
        }
        g2d.setFont(new Font(Font.MONOSPACED, Font.BOLD, 10));
        if (combatLog.getCombatResult() == 1) {
            g2d.drawString("Victory", 59, 44);
        }
        else if (combatLog.getCombatResult() == 2) {
            g2d.drawString("Defeat", 62, 44);
        }
        return g2d;
    }

    private void drawSaveButton(Graphics2D g2d, Rectangle button, String text) {
        g2d.setColor(new Color(17, 38, 91));
        g2d.fillRect(button.x, button.y, button.width, button.height);
        g2d.setColor(new Color(108, 172, 215));
        g2d.drawRect(button.x, button.y, button.width - 1, button.height - 1);
        g2d.setColor(Color.WHITE);
        FontMetrics metrics = g2d.getFontMetrics();
        int width = text.length() - 1;
        for (int i = 0; i < text.length(); i++) {
            width += metrics.charWidth(text.charAt(i));
        }
        int x = button.x + (button.width - width) / 2;
        for (int i = 0; i < text.length(); i++) {
            g2d.drawString(text.substring(i, i + 1), x, button.y + 8);
            x += metrics.charWidth(text.charAt(i)) + 1;
        }
    }

    private Graphics2D drawCards(Graphics2D g2d) {
        ArrayList<Card> cards = Game.getCards();
        int size = Math.min(4, cards.size());
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font(Font.MONOSPACED, Font.BOLD, 8));
        for (int i = 0; i < size; i++) {
            Card card = cards.get(i);
            int x = i * 18 + 21;
            g2d.drawImage(card.getSprite(), x, 61, null);
            drawEnergy(g2d, cardEnergy, card.getEnergyCost(), x + 3, 50, 10, 8);
        }
        BufferedImage topCard = Game.getTopCard();
        for (int i = 0; i < Game.getDeckSize(); i++) {
            g2d.drawImage(topCard, 3, 61 - i * 2, null);
        }
        return g2d;
    }

    private void drawEnergy(Graphics2D g2d, Image sheet, int energy, int x, int y, int width, int height) {
        if (energy < 0 || energy > 99) {
            g2d.drawString(String.valueOf(energy), x, y + 8);
        }
        else {
            int sourceX = (energy % 10) * (width + 1);
            int sourceY = (energy / 10) * (height + 1);
            int spriteHeight = Math.min(height, sheet.getHeight(null) - sourceY);
            g2d.drawImage(sheet, x, y, x + width, y + spriteHeight,
                sourceX, sourceY, sourceX + width, sourceY + spriteHeight, null);
        }
    }

    private Graphics2D drawLittleGuy(Graphics2D g2d) throws IOException {
        // draws a stick figure as an example of how to add to the frame
        /*
        BufferedImage icon = ImageIO.read(getClass().getResourceAsStream("/img/littleGuy.png"));
        if (frame % 10 < 5) {
            g2d.drawImage(icon, 248, 250,264,266,0,0,16,16,this);
        } else {
            g2d.drawImage(icon, 248, 250,264,266,16,0,32,16,this);
        }
        return g2d;
        */
       SpriteSheet littleGuy = new SpriteSheet("/img/littleGuy.png", 1, 2);
       g2d.drawImage(littleGuy.getSprite(frame / 10), 248, 250,264,266,0,0,16,16,this);
       return g2d;
    }

    private void drawFrame(Graphics g, BufferedImage img) {
        // this method resizes img to fit in the window so it can be resized without messing with anything
        Rectangle bounds = battleBounds();
        g.drawImage(img, bounds.x, bounds.y, bounds.width, bounds.height, null);
    }

    private Rectangle battleBounds() {
        int width = this.getWidth();
        int height = this.getHeight();
        if (width * 9 < height * 16) {
            int battleHeight = width * 9 / 16;
            return new Rectangle(0, (height - battleHeight) / 2, width, battleHeight);
        }
        int battleWidth = height * 16 / 9;
        return new Rectangle((width - battleWidth) / 2, 0, battleWidth, height);
    }

    void click(int mouseX, int mouseY) {
        Rectangle bounds = battleBounds();
        if (bounds.contains(mouseX, mouseY)) {
            int x = (mouseX - bounds.x) * (WINDOW_WIDTH / 3) / bounds.width;
            int y = (mouseY - bounds.y) * (WINDOW_HEIGHT / 3) / bounds.height;
            if (Game.getGameState() == 'c' && (saveButton.contains(x, y) || loadButton.contains(x, y))) {
                if (!Game.getCombatLog().canSaveOrLoad()) {
                    saveMessage = "Wait for turn";
                }
                else if (saveButton.contains(x, y)) {
                    saveMessage = GameSave.saveGame(Game.getPlayer(), "save.db") ? "Saved" : "Save failed";
                }
                else {
                    saveMessage = GameSave.loadGame("save.db") ? "Loaded" : "Load failed";
                }
                saveMessageUntil = System.currentTimeMillis() + 2000;
            }
            else {
                Game.click(true, x, y);
            }
            repaint();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // everything here executes each frame, so put the method calls and stuff here
        Game.frame();

        revalidate();
        repaint();
        frame++;
    }
    
}

class MouseListen extends MouseAdapter {
    private final Panel panel;

    MouseListen(Panel panel) {
        this.panel = panel;
    }

    public void mousePressed(MouseEvent e) {
        if (SwingUtilities.isLeftMouseButton(e)) {
            panel.click(e.getX(), e.getY());
        }
    }
}

class Listener extends KeyAdapter {
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_R:
                // currently nothing happens here but whatever you put here will execute whenever you press R on the keyboard
                break;
        }
    }
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            
        }
    }
}
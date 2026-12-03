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
    private final Rectangle saveButton = new Rectangle(108, 8, 19, 8);
    private final Rectangle loadButton = new Rectangle(134, 8, 19, 8);
    private final Rectangle gameOverLoadButton = new Rectangle(70, 30, 19, 8);
    private String saveMessage = "";
    private long saveMessageUntil;
    private char saveLoadRequest;
    private CombatLog saveLoadCombat;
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
        if (Game.getGameState() == 'c') {
            g2d = drawCharacters(g2d);
            g2d = drawUI(g2d);
            if (Game.getCombatLog().getCombatResult() != 2 || !Game.getPlayer().deathFinished()) {
                g2d = drawCards(g2d);
            }
        } else if (Game.getGameState() == 'm') {
            g2d = drawMapIcons(g2d);
        }
        


        g2d.dispose();
        drawFrame(g, img);
    }

    private Graphics2D drawMapIcons(Graphics2D g2d) {
        g2d.drawImage(WorldMap.getPlayerSprite(frame / 10), WorldMap.getX(), WorldMap.getY(), null);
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
        g2d.drawImage(playerSprite, 10 + Game.getPlayer().spriteOffsetX(), 10 + Game.getPlayer().spriteOffsetY(),this);

        for (Enemy enemy : Game.getCombatLog().getEnemies()) {
            BufferedImage enemySprite = enemy.getPlayerSprite(3, frame / 10);
            if (enemy == Game.getEnemy() || (!enemy.isAlive() && !enemy.deathFinished())) {
                g2d.drawImage(enemySprite, 125 + enemy.spriteOffsetX(), 30 + enemy.spriteOffsetY(),this);
            }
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
        g2d.drawImage(new ImageIcon(getClass().getResource("/img/battles/round26x10.png")).getImage(), 61, 8, null);
        drawEnergy(g2d, energyLeft, combatLog.getRoundCount(), 87, 8, 9, 10);
        g2d.drawImage(new ImageIcon(getClass().getResource("/img/battles/save19x8.png")).getImage(), saveButton.x, saveButton.y, null);
        g2d.drawImage(new ImageIcon(getClass().getResource("/img/battles/load19x8.png")).getImage(), loadButton.x, loadButton.y, null);
        if (System.currentTimeMillis() < saveMessageUntil) {
            if (saveMessage.equals("Saved")) {
                g2d.drawImage(new ImageIcon(getClass().getResource("/img/battles/saved23x8.png")).getImage(), 68, 19, null);
            }
            else if (saveMessage.equals("Loaded")) {
                g2d.drawImage(new ImageIcon(getClass().getResource("/img/battles/loaded27x8.png")).getImage(), 66, 19, null);
            }
            else {
                int width = g2d.getFontMetrics().stringWidth(saveMessage);
                g2d.setColor(new Color(17, 38, 91));
                g2d.fillRect((160 - width) / 2 - 2, 19, width + 4, 10);
                g2d.setColor(Color.WHITE);
                g2d.drawString(saveMessage, (160 - width) / 2, 27);
            }
        }
        g2d.setFont(new Font(Font.MONOSPACED, Font.BOLD, 10));
        if (combatLog.getCombatResult() == 1 && (enemy == null || enemy.deathFinished())) {
            g2d.drawImage(new ImageIcon(getClass().getResource("/img/battles/victory70x20.png")).getImage(), 45, 30, null);
        }
        else if (combatLog.getCombatResult() == 2 && player.deathFinished()) {
            g2d.drawImage(new ImageIcon(getClass().getResource("/img/battles/gameOver160x90.png")).getImage(), 0, 0, null);
            g2d.drawImage(new ImageIcon(getClass().getResource("/img/battles/load19x8.png")).getImage(), gameOverLoadButton.x, gameOverLoadButton.y, null);
        }
        return g2d;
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
        if (energy == 100 && width == 9) {
            g2d.drawImage(new ImageIcon(getClass().getResource("/img/battles/100energyLeft9x10.png")).getImage(), x, y, null);
        }
        else if (energy < 0 || energy > 99) {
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
            if (Game.getCombatLog().getCombatResult() == 2 && Game.getPlayer().deathFinished()) {
                if (gameOverLoadButton.contains(x, y)) {
                    saveLoadRequest = 'l';
                    saveLoadCombat = Game.getCombatLog();
                    saveOrLoad();
                }
                repaint();
                return;
            }
            if (Game.getGameState() == 'c' && (saveButton.contains(x, y) || loadButton.contains(x, y))) {
                if (saveButton.contains(x, y)) {
                    saveLoadRequest = 's';
                }
                else {
                    saveLoadRequest = 'l';
                }
                saveLoadCombat = Game.getCombatLog();
                saveMessage = "Wait for turn";
                saveMessageUntil = System.currentTimeMillis() + 2000;
                saveOrLoad();
            }
            else {
                Game.click(true, x, y);
            }
            repaint();
        }
    }

    private void saveOrLoad() {
        if (saveLoadRequest == 0) {
            return;
        }
        if (saveLoadCombat != Game.getCombatLog()) {
            saveLoadRequest = 0;
            return;
        }
        if (saveLoadCombat.canSaveOrLoad()) {
            if (saveLoadRequest == 's') {
                saveMessage = GameSave.saveGame(Game.getPlayer(), "save.db") ? "Saved" : "Save failed";
            }
            else {
                saveMessage = GameSave.loadGame("save.db") ? "Loaded" : "Load failed";
            }
            saveLoadRequest = 0;
            saveMessageUntil = System.currentTimeMillis() + 2000;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // everything here executes each frame, so put the method calls and stuff here
        saveOrLoad();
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
        Game.keyPress(e.getKeyCode());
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

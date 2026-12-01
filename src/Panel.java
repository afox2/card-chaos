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
    Timer timer;
    Player player;
    Enemy enemy;
    public static boolean click = false;
    public static int mouseX = 0;
    public static int mouseY = 0;

    Panel() {
        this.setPreferredSize(new Dimension(WINDOW_WIDTH,WINDOW_HEIGHT));
        this.setBackground(Color.black);
        this.setFocusable(true);
        this.addKeyListener(new Listener());
        this.addMouseListener(new MouseListen());
        Game.init();
        start();
    }

    public void start() {
        timer = new Timer(DELAY, this);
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

        if (Game.getGameState() == 'c') {
            g2d = drawMap(g2d);
            g2d = drawCharacters(g2d);
            g2d = drawUI(g2d);
            g2d = drawCards(g2d);
        }
        


        g2d.dispose();
        drawFrame(g, img);
    }

    private Graphics2D drawMap(Graphics2D g2d) throws IOException {
        BufferedImage map = ImageIO.read(getClass().getResourceAsStream("/img/battles/forestBattle160x90.png"));
        g2d.drawImage(map, 0, 0, WINDOW_WIDTH / 3, WINDOW_HEIGHT / 3, null);
        return g2d;
    }

    private Graphics2D drawCharacters(Graphics2D g2d) throws IOException {
        BufferedImage playerSprite = player.getPlayerSprite(3, frame / 10);
        g2d.drawImage(playerSprite, 10, 10,this);

        if (enemy != null) {
            BufferedImage enemySprite = enemy.getPlayerSprite(3, frame / 10);
            g2d.drawImage(enemySprite, 125, 30,this);
        }
        return g2d;
    }

    private Graphics2D drawUI(Graphics2D g2d) throws IOException {
        BufferedImage healthBar = ImageIO.read(getClass().getResourceAsStream("/img/battles/HPBar160x7.png"));
        g2d.drawImage(healthBar, 0, 0, null);
        g2d.setColor(Color.RED);
        g2d.fillRect(11, 1, (int)(65 * ((double)player.getHealth() / player.getMaxHealth())), 5);
        int enemyHP = (int)(65 * ((double)enemy.getHealth() / enemy.getMaxHealth()));
        g2d.fillRect(149 - enemyHP, 1, enemyHP, 5);
        return g2d;
    }

    private Graphics2D drawCards(Graphics2D g2d) {
        ArrayList<Card> hand = Game.getCards();
        for (int i = 0; i < hand.size(); i++) {
            g2d.drawImage(hand.get(i).getSprite(), i * 18 + 21, 61, null);
        }
        for (int i = 0; i < Game.getDeckSize(); i++) {
            g2d.drawImage(Game.getTopCard(), 3, 61 - i * 2, null);
        }
        return g2d;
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
        int width = this.getWidth();
        int height = this.getHeight();
        if (width / 16 < height / 9) {
            g.drawImage(img, 0, (height - (width * 9 / 16)) / 2, width, width * 9 / 16, null);
        } else {
            g.drawImage(img, (width - (height * 16 / 9)) / 2, 0, height * 16 / 9, height, null);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // everything here executes each frame, so put the method calls and stuff here
        player = Game.getPlayer();
        if (enemy == null) {
            enemy = new Enemy("Slime", 100);
        }

        if (click) {
            int width = this.getWidth();
            int height = this.getHeight();
            if (width / 16 < height / 9) {
                mouseY -= (height - (width * 9 / 16)) / 2;
                height = width * 9 / 16;
            } else {
                mouseX -= (width - (height * 16 / 9)) / 2;
                width = height * 16 / 9;
            }
            mouseX = mouseX * 160 / width;
            mouseY = mouseY * 90 / height;
            Game.click(true, mouseX, mouseY);
            //enemy.takeDamage(10);
            click = false;
            //System.out.println("Enemy HP: " + enemy.getHealth());
        }

        Game.frame();

        revalidate();
        repaint();
        frame++;
    }
    
}

class MouseListen extends JFrame implements MouseListener {
    public void mouseClicked(MouseEvent e) {
        
    }
    public void mousePressed(MouseEvent e) {
        Panel.click = true;
        Panel.mouseX = e.getX();
        Panel.mouseY = e.getY();
        
    }
    public void mouseReleased(MouseEvent e) {
        
    }
    public void mouseEntered(MouseEvent e) {
        
    }
    public void mouseExited(MouseEvent e) {
        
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
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

public class Player {
    private String name;
    private int health;
    private int maxHealth;
    private int money;
    private Deck deck;
    private Deck discard; //player's discard pile
    private ArrayList<Card> hand; //player's shown hand
    private int shield;
    private int energy; //current energy
    private int armor;
    private int animationState = 3;
    private int animationFrame;
    private int pendingDamage;
    private SpriteSheet[] sprites = new SpriteSheet[4];
    public Player(String name, int health, Deck deck) { //creates player with a preset deck
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.money = 0;
        this.deck = deck; //could set a default deck once we have some cards
        this.discard = new Deck(10);
        this.hand = new ArrayList<>();
        this.shield = 0; //place holder number for now
        this.energy = 100; //place holder number for now
        this.armor = 0; //place holder number for now
        loadSprites(name.toLowerCase());
    }

    public Player(String name, int health) { //creates player with empty deck
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.deck = new Deck(10); // empty deck
        this.discard = new Deck(10);
        this.hand = new ArrayList<>();
        this.shield = 0; //place holder number for now
        this.energy = 100; //place holder number for now
        this.armor = 0; //place holder number for now
        loadSprites(name.toLowerCase());
    }

    private void loadSprites(String name) {
      String folder;
      String action;
      String damage;
      String death;
      String idle;
      int actionFrames;
      int deathFrames;
      int idleFrames;
      switch (name) {
        case "player":
          folder = "/img/player/player";
          action = "Action24x44";
          damage = "Damage20x44";
          death = "Death27x44";
          idle = "Idle20x44";
          actionFrames = 6;
          deathFrames = 9;
          idleFrames = 4;
          break;
        case "slime":
        case "poisonslime":
          folder = "/img/enemies/slime/slime";
          if (name.equals("poisonslime")) {
            folder = "/img/enemies/poisonSlime/poisonSlime";
          }
          action = "Action19x24";
          damage = "Damage23x17";
          death = "Death23x14";
          idle = "Idle19x19";
          actionFrames = 9;
          deathFrames = 8;
          idleFrames = 4;
          break;
        case "skeleton":
          folder = "/img/enemies/skeleton/skeleton";
          action = "Action26x40";
          damage = "Damage20x40";
          death = "Death27x41";
          idle = "Idle20x40";
          actionFrames = 6;
          deathFrames = 9;
          idleFrames = 4;
          break;
        case "golem":
          folder = "/img/enemies/golem/golem";
          action = "Action27x42";
          damage = "Damage27x42";
          death = "Death27x43";
          idle = "Idle27x43";
          actionFrames = 8;
          deathFrames = 23;
          idleFrames = 20;
          break;
        default:
          return;
      }
      sprites[0] = new SpriteSheet(folder + action + ".png", 1, actionFrames);
      sprites[1] = new SpriteSheet(folder + damage + ".png", 1, 6);
      sprites[2] = new SpriteSheet(folder + death + ".png", 1, deathFrames);
      sprites[3] = new SpriteSheet(folder + idle + ".png", 1, idleFrames);
    }
    public boolean isAlive() {
      return health > 0; 
    }

    public String getName() {
      return name;
    }

    public int getHealth() {
      return health;
    }

    public int getMaxHealth() {
      return maxHealth;
    }

    public int getMoney() {
      return money;
    }

    public int getShield() {
      return shield;
    }

    public int getArmor() {
      return armor;
    }

    public int getEnergy() {
      return energy;
    }

    public Deck getDeck() {
      return deck;
    }

    public Deck getDiscard() {
      return discard;
    }

    public ArrayList<Card> getHand() {
      return hand;
    }

    void setStats(int health, int money, int shield, int armor, int energy) {
      this.health = health;
      this.maxHealth = health;
      this.money = money;
      this.shield = shield;
      this.armor = armor;
      this.energy = energy;
    }

    public void changeHealth(int newHealth) {
        this.health = newHealth;
        this.maxHealth = newHealth;
    }

    void setDiscard(Deck discard) {
      this.discard = discard;
    }

    public void takeDamage(int damage){
        animationState = 1;
        animationFrame = Panel.frame;
        int remainingDamage = Math.max(0, damage - armor);
        int absorbed = Math.min(shield, remainingDamage);

        shield -= absorbed; // reduce shield by absorbed damage
        health = Math.max(0, health - (remainingDamage - absorbed));
    }
    public void heal(int amount) {
        health = Math.min(maxHealth, health + amount); // ensure health does not exceed max health
    }
    public void addMoney(int amount){
      money +=amount;
    }
    public void spendMoney(int amount){
      money -= amount;
    }
    public void addShield(int amount){
        shield += amount;
    }
    public void addArmor(int amount){
        armor += amount;
    }
    public void spendEnergy(int amount){
        energy = Math.max(0, energy - amount);
    }
    public void resetEnergy(){
        energy = 100;
    }
    public void updateHand(){
      while(hand.size()<4){
        if(deck.getSize()==0){
          if(discard.getSize()==0){
            break;
          }
          while(discard.getSize()>0){
            deck.addCardToPile(discard.getCard());
          }
          deck.shuffle();
        }
        hand.add(deck.getCard());
      }
    }
    public void toDiscard(Card card) {
      discard.addCardToPile(card);
    }
    public void useCard(Card card, Enemy enemy){
        spendEnergy(card.getEnergyCost());
        if(card.getType().equals(Card.Type.Damage)){
            attackAnimation();
            enemy.delayDamageAnimation(this, card.getPower()); //for now assume all damage is physical
        }
        else if(card.getType().equals(Card.Type.Health)){
            heal(card.getPower());
        }
        else if(card.getType().equals(Card.Type.Block)){
            addShield(card.getPower());
        }
    }

    void attackAnimation() {
        animationState = 0;
        animationFrame = Panel.frame;
    }

    int animationLength() {
        if (sprites[animationState] == null) {
            return 0;
        }
        return sprites[animationState].getSize() * 10;
    }

    void delayDamageAnimation(Player attacker, int damage) {
        pendingDamage = damage;
        animationState = 1;
        animationFrame = Panel.frame + attacker.animationLength();
    }

    boolean isAnimating() {
        updateAnimation();
        return animationState != 3 && !deathFinished();
    }

    private void updateAnimation() {
        if (pendingDamage != 0 && Panel.frame >= animationFrame) {
            takeDamage(pendingDamage);
            pendingDamage = 0;
        }
        if (animationState != 3 && Panel.frame >= animationFrame + animationLength()) {
            if (!isAlive() && animationState != 2) {
                animationFrame += animationLength();
                animationState = 2;
            }
            else if (isAlive()) {
                animationState = 3;
            }
        }
        if (!isAlive() && animationState == 3) {
            animationState = 2;
            animationFrame = Panel.frame;
        }
    }

    int spriteOffsetX() {
        if (Panel.frame < animationFrame) {
            return 0;
        }
        if (name.equalsIgnoreCase("player") && animationState == 2) {
            return -3;
        }
        if (name.equalsIgnoreCase("skeleton")) {
            if (animationState == 0) {
                return -6;
            }
            if (animationState == 2) {
                return -4;
            }
        }
        if ((name.equalsIgnoreCase("slime") || name.equalsIgnoreCase("poisonslime")) && animationState != 3 && animationState != 0) {
            return -2;
        }
        return 0;
    }

    int spriteOffsetY() {
        //if (Panel.frame < animationFrame) {
        //    return 0;
        //}
        if (name.equalsIgnoreCase("slime") || name.equalsIgnoreCase("poisonslime")) {
            if (animationState == 0) {
                if (name.equalsIgnoreCase("poisonslime")) {
                    return -5;
                }
                return -4;
            }
            if (animationState == 1) {
                return 0;
            }
            if (animationState == 2) {
                return 5;
            }
        }
        if (name.equalsIgnoreCase("skeleton")) {
          if (animationState == 2) {
            return -14;
          }
          return -13;
        }
        if (name.equalsIgnoreCase("golem")) {
          if (animationState == 0 || animationState == 1) {
            return -13;
          }
          return -14;
        }
        return 0;
    }

    boolean deathFinished() {
        return !isAlive() && (sprites[2] == null || (animationState == 2 && Panel.frame - animationFrame >= sprites[2].getSize() * 10));
    }

    public BufferedImage getPlayerSprite(int state, int frame) throws IOException {
      updateAnimation();
      if (animationState != 3 && Panel.frame >= animationFrame) {
        if (deathFinished()) {
          return null;
        }
        if (sprites[animationState] != null) {
          return sprites[animationState].getSprite((Panel.frame - animationFrame) / 10);
        }
      }
      switch (state) {
        case 3: // idle
          if (sprites[3] != null) {
            return sprites[3].getSprite(frame);
          }
          break;
      }
      return null;
    }

    public void shuffleDeck() {
      while (hand.size() > 0) {
        deck.addCardToPile(hand.remove(0));
      }
      while (discard.getSize() > 0) {
        deck.addCardToPile(discard.getCard());
      }
      deck.shuffle();
    }
}
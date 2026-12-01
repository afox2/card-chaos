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
      switch (name) {
        case "player":
          sprites[0] = new SpriteSheet("/img/player/playerAction24x44.png", 1, 6);


          sprites[3] = new SpriteSheet("img/player/playerIdle20x44.png", 1, 4);
          break;
        case "slime":



          sprites[3] = new SpriteSheet("img/enemies/slime/slimeIdle19x19.png", 1, 4);
          break;
      }
      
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
      this.money = money;
      this.shield = shield;
      this.armor = armor;
      this.energy = energy;
    }

    void setDiscard(Deck discard) {
      this.discard = discard;
    }

    public void takeDamage(int damage){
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
      while(hand.size()<4 && deck.getSize()>0){
        hand.add(deck.getCard());
      }
    }
    //adds card to discard and reshuffles the deck from discard if empty
    public void toDiscard(Card card) {
      discard.addCard(card);
      if(this.deck.getSize()==0){
        discard.shuffle();
        this.deck = discard;
        this.discard = new Deck(10);
      }
    }
    public void useCard(Card card, Enemy enemy){
        spendEnergy(card.getEnergyCost());
        if(card.getType().equals(Card.Type.Damage)){
            enemy.takeDamage(card.getPower()); //for now assume all damage is physical
        }
        else if(card.getType().equals(Card.Type.Health)){
            heal(card.getPower());
        }
        else if(card.getType().equals(Card.Type.Block)){
            addShield(card.getPower());
        }
    }

    public void playCard(int id) { // placeholder to test clicking
      if (id < hand.size()) {
        hand.remove(id);
      }
    }

    public BufferedImage getPlayerSprite(int state, int frame) throws IOException {
      switch (state) {
        case 3: // idle
          return sprites[3].getSprite(frame);
      }
      return null;
    }
}

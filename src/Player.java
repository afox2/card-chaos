import java.util.ArrayList;

public class Player {
    private String name;
    private int health;
    private int maxHealth;
    private Deck deck;
    private Deck discard; //player's discard pile
    private ArrayList<Card> hand; //player's shown hand
    private int shield;
    private int energy; //current energy
    private int armor;
    public Player(String name, int health, Deck deck) { //creates player with a preset deck
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.deck = deck; //could set a default deck once we have some cards
        this.discard = new Deck(10);
        this.hand = new ArrayList<>();
        this.shield = 0; //place holder number for now
        this.energy = 100; //place holder number for now
        this.armor = 0; //place holder number for now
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

    public int getShield() {
      return shield;
    }

    public int getArmor() {
      return armor;
    }

    public int getEnergy() {
      return energy;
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
}

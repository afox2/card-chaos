import java.util.Random;
public class Enemy {
    private int health; //current health
    private int maxHealth;
    private Deck deck; //enemy's deck of cards
    private Deck discard; //enemy's discard pile
    private String name;
    private int shield;
    private int energy; //current energy
    private int armor;
    public Enemy(String name, int health, Deck deck) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.deck = deck;
        this.energy = 100; //place holder number for now
        this.armor = 0; //place holder number for now
        this.shield = 0; //place holder number for now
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
    private void takeDamage(int damage){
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
    private void useCard(Card card){
        spendEnergy(card.getEnergyCost());
        if(card.getType().equals(Card.Type.Damage)){
            Player.takeDamage(card.getPower()); //for now assume all damage is physical
        }
        else if(card.getType().equals(Card.Type.Health)){
            heal(card.getPower());
        }
        else if(card.getType().equals(Card.Type.Block)){
            addShield(card.getPower());
        }
    }
    private void drawCard(){
        int rand = new Random().nextInt(deck.getSize());
        useCard(deck.getCard(rand));
    }
}
>>>>>>> 958efc2 (updated Enemy class)

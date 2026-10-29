public class Player {
    private int health;
    private int maxHealth;
    private String name;
    private Deck deck;
    private Deck discard; //enemy's discard pile
    private int shield;
    private int energy; //current energy
    private int armor;
    public Player(String name, int health, Deck deck) {
        this.name = name;
        this.health = health;
        this.deck = deck; //could set a default deck once we have some cards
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
}

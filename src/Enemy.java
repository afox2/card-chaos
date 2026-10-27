
public class Enemy
 {
   private final String name; //enemy name
   private final int maxHealth;
   private int health; //current health
   private int shield;
   private int armor;
   private int energy; //current energy

   public Enemy(String name) {
      this.name = name;
      this.maxHealth = 100; //place holder number for now
      this.health = 100; //place holder number for now
      this.shield = 50; //place holder number for now
      this.armor = 0; //place holder number for now
      this.energy = 100; //place holder number for now
   }

   public void takeDamage(int damage) {
      int remainingDamage = Math.max(0, damage - armor);
      int absorbed = Math.min(shield, remainingDamage);

      shield -= absorbed; // reduce shield by absorbed damage
      health = Math.max(0, health - (remainingDamage - absorbed));
   }

   public void heal(int amount) {
      health = Math.min(maxHealth, health + amount); // ensure health does not exceed max health
   }

   public void addShield(int amount) {
      shield += amount;
   }

   public void addArmor(int amount) {
      armor += amount;
   }

   public boolean spendEnergy(int cost) {
      if (cost > energy || cost < 0) {
         return false;
      }
      energy -= cost;
      return true;
   }

   public void resetEnergy() {
      energy = 100;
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
}
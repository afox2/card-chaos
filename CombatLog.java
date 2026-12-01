import java.util.random;
public class CombatLog {
  private Player player;
  private int roundCount;
  private boolean combatActive;
  private ArrayList<Enemy> enemies;
  private int enemyCount = 0;
  private int[] rewards = new int[5];
  private int combatResult;
  public CombatLog(Player player, ArrayList<Enemy> enemies) {
    this.player = player;
    this.enemies = enemies;
    roundCount = 1;
    combatResult = 0; // still going #
    combatActive = true;
  }

  //getters & setters
  public int getCombatResult() {
    return combatResult;
  }
  public int getHealth() {
    return health;
  }
  public int getMaxHealth() {
    return maxHealth;
  }
  public int getEnergy() {
    return energy;
  }
  public int getMaxEnergy() {
    return maxEnergy;
  }
  public void setHealth(int health) {
    this.health = health;
  }
  public void setMaxHealth(int maxHealth) {
    this.maxHealth = Maxhealth;
  }
  public void setEnergy(int energy) {
    this.energy = energy;
  }
  public void setMaxEnergy(int maxEnergy) {
    this.maxEnergy = maxEnergy;
  }

  //During Combat action Methods
  public void drawToFour() {
    while (hand.size() < 4 && !drawingDeck.isEmpty()) {
      hand.add(drawingDeck.drawCard());
    }
  }
  
  public void resetEnergy() {
    Energy = MaxEnergy;
  }
  
  public boolean spendEnergy(int Eamount) {
    if (energy >= Eamount) {
      energy -= Eamount;
      return true;
    }
    
    return false;
  }

  private void CheckCombatStatus() {
    if (player.getHealth() <= 0) {
      combatResult = 2; // lose #
      combatActive = false;
      return;
    }

    enemycount = 0;
    for (int i = 0; i < enemies.size(); i++) {
      if (enemies.get(i).getHealth() > 0) {
        enemyCount++;
      }
    }

    if (enemyCount == 0) {
      combatResult = 1; // win #
      combatActive = false;
      calcRewards();
    }
  }

  public void takeDamage(int damage) {
    health -= damage;

    if (health < 0) {
      health = 0;
    }
  }

  public void heal(int amount) {
    health += amount;

    if (health > maxHealth) {
      health = maxHealth;
    }
  }

  public boolean flee() {
    int chance = random.nextInt(1, 11);
    if(chance<=6){
      return true; //successful flee, should end combat
    }
    return false; //unsuccessful flee, should set energy to 0 to end turn
  }

  //actual combat methods
  public CombatLog(Player player, ArrayList<Enemy> enemies) {
    this.player = player;
    this.enemies = enemies;
    roundCount = 1;
    combatActive = true;
  }
  
  public void CurrCombat() {
    while (combatActive == true) {
      CheckCombatStatus();
      
      if (combatActive == false) {
        break;
      }

      System.out.print(RoundCount);
      PlayerTurn();
      CheckCombatStatus();
      if (!combatActive) {
        return;
      }
      
      EnemyTurn();
      CheckCombatStatus();
      if (!combatActive) {
        return;
      }
      roundCount++;
    }
  }

  private void PlayerTurn() {
    player.resetEnergy();
    player.drawToFour();
    while (player.getEnergy() > 0) {
      if (player.hasPlayableCard() == false) {
        break;
      }
      /*
      run all combat stuff here
      play card
      discard
      effects
      all that and more
      */

      CheckCombatStatus();
      if (!combatActive) {
        return;
      }
    }
  }

  private void EnemyTurn() {
    for (int i = 0; i < enemies.size(); i++) {
      Enemy currEnemy = enemies.get(i);
      
      if (currEnemy.getHealth() > 0) {
        currEnemy.resetEnergy();
        currEnemy.drawToFour();

        while (currEnemy.getEnergy() > 0) {
          if (currEnemy.hasPlayableCard() == false) {
            break;
          }
          /*
          run all combat stuff here
          play card
          discard
          effects
          all that and more
          */

          CheckCombatStatus();
          if (!combatActive) {
            return;
          }
        }
      }
    }
  }

  //post combat methods
  private void calcRewards() {
    if (enemyType.equals("skeleton")) {
      /*
      Rand bones 1-10
      Rand gold 1-10
      add rewards to rewards array
      */
      int rewardBones = random.nextInt(1, 11);
      int rewardGold = random.nextInt(1, 11);
    }
    else if (enemyType.equals("slime")) {
      //add rewards
      int rewardSlime = random.nextInt(1, 11);
      int rewardGold = random.nextInt(1, 11);
    }
    else if (enemyType.equals("poisonSlime")) {
      //add rewards
      int rewardSlime = random.nextInt(5, 16);
      int rewardGold = random.nextInt(5, 16);
    }
    else if (enemyType.equals("golem")) {
      //add rewards
      int rewardStone = random.nextInt(1, 11);
      int rewardGold = random.nextInt(10, 21);
    }
  }
  
}

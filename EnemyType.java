import java.util.ArrayList;

public class EnemyType {
  public enum Difficulty {
    normal, boss
  }
  
  public static class MaterialDrop {
    private final MaterialType material;
    private final int minAmount;
    private final int maxAmount;
    private final int dropChance;

    public MaterialDrop(MaterialType material, int minAmount,
      int maxAmount, int dropChance) {
      this.material = material;
      this.minAmount = minAmount;
      this.maxAmount = maxAmount;
      this.dropChance = dropChance;
    }
    public MaterialType getMaterial() {
      return material;
    }
    public int getMinAmount() {
      return minAmount;
    }
    public int getMaxAmount() {
      return maxAmount;
    }
    public int getDropChance() {
      return dropChance;
    }
  }

  private final String id;
  private final String name;
  private final Difficulty difficulty;
  private final String description;
  private final int health;
  private final int defense;
  private final int goldMin;
  private final int goldMax;
  private final ArrayList<MaterialDrop> materialDrops;
  
  public EnemyType(String id, String name, String description, Difficulty difficulty, int health, int defense, int goldMin, int goldMax, ArrayList<MaterialDrop> materialDrops) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.difficulty = difficulty;
    this.health = health;
    this.defense = defense;
    this.goldMin = goldMin;
    this.goldMax = goldMax;
    this.materialDrops = new ArrayList<>(materialDrops);
  }

  public String getId() {
    return id;
  }
  public String getName() {
    return name;
  }
  public String getDescription() {
    return description;
  }
  public Difficulty getDifficulty() {
    return difficulty;
  } 
  public int getHealth() {
    return health;
  }
  public int getDefense() {
    return defense;
  }
  public int getGoldMin() {
    return goldMin;
  }
  public int getGoldMax() {
    return goldMax;
  }
  public ArrayList<MaterialDrop> getMaterialDrops() {
    return new ArrayList<>(materialDrops);
  }

//the actual enemies
  public static EnemyType slime() {
      ArrayList<MaterialDrop> drops = new ArrayList<>();

      drops.add(new MaterialDrop(new MaterialTypes().slime(), 2, 5, 100));
      return new EnemyType("001", "Slime", "A gooey creature", Difficulty.normal, 50, 20, 1, 4, drops);
  }

  public static EnemyType skeleton() {
      ArrayList<MaterialDrop> drops = new ArrayList<>();

      drops.add(new MaterialDrop(new MaterialTypes().bones(), 1, 3, 100));
      return new EnemyType("002", "Skeleton", "An angry undead creature", Difficulty.normal, 100, 50, 2, 8, drops);
  }
  
  public static EnemyType dragon() {
    ArrayList<MaterialDrop> drops = new ArrayList<>();

    drops.add(new MaterialDrop(new MaterialTypes().diamond(), 1, 2, 50));
    return new EnemyType("003", "Dragon", "A massive fabled lizard", Difficulty.boss, 400, 100, 100, 200, drops);
  }

  public static EnemyType golem() {
    ArrayList<MaterialDrop> drops = new ArrayList<>();

    drops.add(new MaterialDrop(new MaterialTypes().emerald(), 1, 2, 50));
    return new EnemyType("004", "Golem", "A large creature made of various rocks and ores", Difficulty.boss, 500, 200, 100, 300, drops);
  }
}

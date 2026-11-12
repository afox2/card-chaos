public class MaterialType {
  public enum Rarity {
    Common, Uncommon, Rare, Epic, Legendary
  }
  private final String id;
  private final String name;
  private final String description;
  private final int goldValue;
  private final Rarity rarity;

  public MaterialType(String id, String name, String description, int goldValue, Rarity rarity) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.goldValue = goldValue;
    this.rarity = rarity;
  }
  public String getID() {
    return id;
  }
  public String getName() {
    return name;
  }
  public String getDescription() {
    return description;
  }
  public int getGoldValue() {
    return goldValue;
  }
  public Rarity getRarity() {
    return rarity;
  }

  public MaterialType slime() {
    return new MaterialType("001", "Slime", "Sticky stuff dropped by slimes", 2, Rarity.Commmon);
  }
  public MaterialType bones() {
    return new MaterialType("002", "bones", "Skeleton bones dropped by skeletons", 4, Rarity.Commmon);
  }
  public MaterialType diamond() {
    return new MaterialType("003", "diamond", "Strong material", 50, Rarity.Epic);
  }
  public MaterialType emerald() {
    return new MaterialType("004", "emerald", "Super strong and rare material", 70, Rarity.Legendary);
  }







}

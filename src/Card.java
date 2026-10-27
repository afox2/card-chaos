<<<<<<< HEAD
public class Card {
   public enum Type{
      Damage, Health, Block
   }
   public enum DamageType{
      Poison, Burn, Stun, Electric, Physical, None
   }
   public enum BlockType{
      Shield, Armor, Water, None
   }
   private final String id;  //distinguish a card
   private final String name; //card name
   private final Type type; //card type
   private final DamageType damageType; //damage type
   private final BlockType blockType; //block type
   private final int energyCost; //enery cost
   private final int power; //strength of the card
   public Card(String id, String name, Type type, DamageType damageType, BlockType blockType, int energyCost, int power) {
      this.id = id;
      this.name = name;
      this.type = type;
      this.damageType = damageType;
      this.blockType = blockType;
      this.energyCost = energyCost;
      this.power = power;
   }
   public String getId() {
      return id;
   }
   public String getName() {
      return name;
   }
   public Type getType() {
      return type;
   }
   public DamageType getDamageType() {
      return damageType;
   }
   public BlockType getBlockType() {
      return blockType;
   }
   public int getEnergyCost() {
      return energyCost;
   }
   public int getPower() {
      return power;
   }
}
=======
public class Card {
    private String name;
    public Card(String name) {
        this.name = name;
    }
    public String toString() {
        return name;
    }
}
>>>>>>> fd071ba (add deck class)

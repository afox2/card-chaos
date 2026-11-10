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

//cards and their info

//Basic Attacks (No Effects)
public Card verySmallAttack() { 
   this.damage = 5;
   this.energyCost = 1;
}
public Card smallAttack() { 
   this.damage = 15;
   this.energyCost = 5;
}
public Card NormalAttack() { 
   this.damage = 30;
   this.energyCost = 10;
}
public Card HeavyAttack() { 
   this.damage = 45;
   this.energyCost = 15;
}

//Healing Cards
public Card lesserHealing() { 
   this.heal = 15;
   this.energyCost = 5;
}
public Card basicHealing() { 
   this.heal = 30;
   this.energyCost = 10;
}
public Card greaterHealing() { 
   this.heal = 45;
   this.energyCost = 15;
}

//Defense Cards (Acts like Overshield, Status’ Don’t Activate when Shield is Active)
public Card normalShield() { 
   this.shieldIncrease = 25;
   this.energyCost = 10;
}
public Card greaterShield() { 
   this.shieldIncrease = 40;
   this.energyCost = 15;
}

//Attack Raising (Happens on Next Turn)
public Card lesserAtkInc() { 
   this.attackIncrease = 10;
   this.energyCost = 10;
}
public Card normalAtkInc() { 
   this.attackIncrease = 20;
   this.energyCost = 20;
}

//Dodge Increase (Only works on first damaging card next turn)
public Card normalDodgeInc() { 
   this.dodgeChance = 20;
   this.energyCost = 15;
}

//Special Effects
public Card Fireball() { 
   this.damage = 55;
   this.damageType = "burn";
   this.energyCost = 30;
}
public Card lightningBolt() { 
   this.damage = 45;
   this.damageType = "static";
   this.energyCost = 15;
}
public Card waterSplash() { 
   this.damage = 0;
   this.damageType = "water";
   this.energyCost = 10;
}
public Card poisonDart() { 
   this.damage = 20;
   this.damageType = "poison";
   this.energyCost = 20;
}
public Card curseEnemy() { 
   this.damage = 0;
   this.damageType = "cursed";
   this.energyCost = 20;
}
public Card blessPlayer() { 
   this.damage = 0;
   this.damageType = "blessed";
   this.energyCost = 15;
}

/*
Fire - When burning taking 20 damage per turn (up to 2 stacks), lasts 3 turns
Static - When static’d, energy cost is increased by 2x, lasts 2 turns
Water - Clears user of any current negative special effects
Poison - When poisoned take 5 damage, doubling every turn (ex: 5, 10, 20, 40), lasts 4 turns
Cursed - Increase next turn’s incoming damage by 2x
Blessed - Reduce next turn’s incoming damage by half
*/








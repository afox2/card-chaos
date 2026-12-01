import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Card {
   public enum Type{
      Damage, Health, Block, Special
   }
   public enum DamageType{
      Poison, Burn, Stun, Static, Physical, None
   }
   public enum BlockType{
      Shield, Armor, Water, None
   }
   public enum SpecialType {
      AttackIncrease, DodgeIncrease, Water, Curse, Bless, None
   }
   private final String id;  //distinguish a card
   private final String name; //card name
   private final Type type; //card type
   private final DamageType damageType; //damage type
   private final BlockType blockType; //block type
   private final SpecialType specialType; // if card does obscure effects
   private final int energyCost; //enery cost
   private final int power; //strength of the card
   private BufferedImage sprite;
   public Card(String id, String name, Type type, DamageType damageType, BlockType blockType, SpecialType specialType, int energyCost, int power, String filepath) {
      this.id = id;
      this.name = name;
      this.type = type;
      this.damageType = damageType;
      this.blockType = blockType;
      this.specialType = specialType;
      this.energyCost = energyCost;
      this.power = power;
      try {
         sprite = ImageIO.read(getClass().getResourceAsStream(filepath));
      } catch (IOException e) {
         sprite = null;
      }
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
   public SpecialType getSpecialType() {
      return specialType;
   }
   public int getEnergyCost() {
      return energyCost;
   }
   public int getPower() {
      return power;
   }

   public BufferedImage getSprite() {
      return sprite;
   }
   //cards and their info

   //Basic Attacks (No Effects)
   public static Card verySmallAttack() {
      return new Card("001", "Very Small Attack", Card.Type.Damage, Card.DamageType.Physical, Card.BlockType.None, Card.SpecialType.None, 1, 5, "/img/cards/verySmallAttackCard16x26.png");
   }
   public static Card smallAttack() {
      return new Card("002", "Small Attack", Card.Type.Damage, Card.DamageType.Physical, Card.BlockType.None, Card.SpecialType.None, 5, 15, "/img/cards/smallAttackCard16x26.png");
   }
   public static Card normalAttack() {
      return new Card("003", "Normal Attack", Card.Type.Damage, Card.DamageType.Physical, Card.BlockType.None, Card.SpecialType.None, 10, 30, "/img/cards/attackCard16x26.png");
   }
   public static Card heavyAttack() {
      return new Card("004", "Heavy Attack", Card.Type.Damage, Card.DamageType.Physical, Card.BlockType.None, Card.SpecialType.None, 15, 45, "/img/cards/largeAttackCard16x26.png");
   }

   //Healing Cards
   public static Card lesserHealing() {
      return new Card("005", "Lesser Heal", Card.Type.Health, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.None, 5, 15, "/img/cards/healCard16x26.png");
   }
   public static Card basicHealing() {
      return new Card("006", "Heal", Card.Type.Health, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.None, 10, 30, "/img/cards/healCard16x26.png");
   }
   public static Card greaterHealing() {
      return new Card("007", "Greater Heal", Card.Type.Health, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.None, 15, 45, "/img/cards/healCard16x26.png");
   }

   //Defense Cards (Acts like Overshield, Status’ Don’t Activate when Shield is Active)
   public static Card normalShield() {
      return new Card("008", "Block", Card.Type.Block, Card.DamageType.None, Card.BlockType.Shield, Card.SpecialType.None, 10, 25, "/img/cards/shieldCard16x26.png");
   }
   public static Card greaterShield() {
      return new Card("009", "Greater Block", Card.Type.Block, Card.DamageType.None, Card.BlockType.Shield, Card.SpecialType.None, 15, 40, "/img/cards/shieldCard16x26.png");
   }

   //Attack Raising (Happens on Next Turn)
   public static Card lesserAtkInc() {
      return new Card("010", "Small Attack Increase", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.AttackIncrease, 10, 10, "/img/cards/attackUpCard16x26.png");
   }
   public static Card normalAtkInc() {
      return new Card("011", "Normal Block", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.AttackIncrease, 20, 20, "/img/cards/attackUpCard16x26.png");
   }

   //Dodge Increase (Only works on first damaging card next turn)
   public static Card normalDodgeInc() {
      return new Card("012", "Dodge Increase", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.DodgeIncrease, 15, 20, "/img/cards/evasivenessUpCard16x26.png");
   }

   //Special Effects
   public static Card Fireball() {
      return new Card("013", "Fireball", Card.Type.Damage, Card.DamageType.Burn, Card.BlockType.None, Card.SpecialType.None, 30, 55, "/img/cards/burnCard16x26.png");
   }
   public static Card lightningBolt() {
      return new Card("014", "Lightning Bolt", Card.Type.Damage, Card.DamageType.Static, Card.BlockType.None, Card.SpecialType.None, 15, 45, "/img/cards/zapCard16x26.png");
   }
   public static Card waterSplash() {
      return new Card("015", "Water Splash", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.Water, 10, 0, "/img/cards/healCard16x26.png");
   }
   public static Card poisonDart() {
      return new Card("016", "Poison Dart", Card.Type.Damage, Card.DamageType.Poison, Card.BlockType.None, Card.SpecialType.None, 20, 20, "/img/cards/placeholderCard16x26.png");
   }
   public static Card curseEnemy() {
      return new Card("017", "Curse", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.Curse, 20, 0, "/img/cards/poisonCard16x26.png");
   }
   public static Card blessPlayer() {
      return new Card("018", "Blessing", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.Bless, 15, 0, "/img/cards/placeholderCard16x26.png");
   }
}



/*
Fire - When burning taking 20 damage per turn (up to 2 stacks), lasts 3 turns
Static - When static’d, energy cost is increased by 2x, lasts 2 turns
Water - Clears user of any current negative special effects
Poison - When poisoned take 5 damage, doubling every turn (ex: 5, 10, 20, 40), lasts 4 turns
Cursed - Increase next turn’s incoming damage by 2x
Blessed - Reduce next turn’s incoming damage by half
*/

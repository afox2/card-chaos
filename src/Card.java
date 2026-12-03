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
   private final String filepath;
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
      this.filepath = filepath;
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

   public String getFilepath() {
      return filepath;
   }

   public BufferedImage getSprite() {
      return sprite;
   }
   //cards and their info

   //Basic Attacks (No Effects)
   public static Card verySmallAttack() {
      return new Card("001", "Very Small Attack", Card.Type.Damage, Card.DamageType.Physical, Card.BlockType.None, Card.SpecialType.None, 2, 5, "/img/cards/verySmallAttackCard16x26.png");
   }
   public static Card smallAttack() {
      return new Card("002", "Small Attack", Card.Type.Damage, Card.DamageType.Physical, Card.BlockType.None, Card.SpecialType.None, 10, 15, "/img/cards/smallAttackCard16x26.png");
   }
   public static Card normalAttack() {
      return new Card("003", "Normal Attack", Card.Type.Damage, Card.DamageType.Physical, Card.BlockType.None, Card.SpecialType.None, 20, 30, "/img/cards/attackCard16x26.png");
   }
   public static Card heavyAttack() {
      return new Card("004", "Heavy Attack", Card.Type.Damage, Card.DamageType.Physical, Card.BlockType.None, Card.SpecialType.None, 30, 45, "/img/cards/largeAttackCard16x26.png");
   }

   //Healing Cards
   public static Card lesserHealing() {
      return new Card("005", "Lesser Heal", Card.Type.Health, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.None, 10, 15, "/img/cards/healCard16x26.png");
   }
   public static Card basicHealing() {
      return new Card("006", "Heal", Card.Type.Health, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.None, 20, 30, "/img/cards/healCard16x26.png");
   }
   public static Card greaterHealing() {
      return new Card("007", "Greater Heal", Card.Type.Health, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.None, 30, 45, "/img/cards/healCard16x26.png");
   }

   //Defense Cards (Acts like Overshield, Status’ Don’t Activate when Shield is Active)
   public static Card normalShield() {
      return new Card("008", "Block", Card.Type.Block, Card.DamageType.None, Card.BlockType.Shield, Card.SpecialType.None, 20, 25, "/img/cards/shieldCard16x26.png");
   }
   public static Card greaterShield() {
      return new Card("009", "Greater Block", Card.Type.Block, Card.DamageType.None, Card.BlockType.Shield, Card.SpecialType.None, 30, 40, "/img/cards/shieldCard16x26.png");
   }

   //Attack Raising (Happens on Next Turn)
   public static Card lesserAtkInc() {
      return new Card("010", "Small Attack Increase", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.AttackIncrease, 20, 10, "/img/cards/attackUpCard16x26.png");
   }
   public static Card normalAtkInc() {
      return new Card("011", "Normal Attack Increase", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.AttackIncrease, 40, 20, "/img/cards/attackUpCard16x26.png");
   }

   //Dodge Increase (Works on next turn)
   public static Card normalDodgeInc() {
      return new Card("012", "Dodge Increase", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.DodgeIncrease, 30, 20, "/img/cards/evasivenessUpCard16x26.png");
   }

   //Special Effects
   public static Card Fireball() {
      return new Card("013", "Fireball", Card.Type.Damage, Card.DamageType.Burn, Card.BlockType.None, Card.SpecialType.None, 60, 55, "/img/cards/burnCard16x26.png");
   }
   public static Card lightningBolt() {
      return new Card("014", "Lightning Bolt", Card.Type.Damage, Card.DamageType.Static, Card.BlockType.None, Card.SpecialType.None, 30, 45, "/img/cards/zapCard16x26.png");
   }
   public static Card waterSplash() {
      return new Card("015", "Water Splash", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.Water, 20, 0, "/img/cards/healCard16x26.png");
   }
   public static Card poisonDart() {
      return new Card("016", "Poison Dart", Card.Type.Damage, Card.DamageType.Poison, Card.BlockType.None, Card.SpecialType.None, 40, 20, "/img/cards/placeholderCard16x26.png");
   }
   public static Card curseEnemy() {
      return new Card("017", "Curse", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.Curse, 40, 0, "/img/cards/poisonCard16x26.png");
   }
   public static Card blessPlayer() {
      return new Card("018", "Blessing", Card.Type.Special, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.Bless, 30, 0, "/img/cards/placeholderCard16x26.png");
   }

//creating effects
public static class StatusEffects {
  private int burnStacks;
  private int burnTurns;
  private int poisonDamage;
  private int poisonTurns;
  private int staticTurns;
  private int curseTurns;
  private int blessTurns;
  private int attackIncrease;
  private int attackTurns;
  private int dodgeChance;
  private int dodgeTurns;

  public StatusEffects() {
    burnStacks = 0;
    burnTurns = 0;
    poisonDamage = 0;
    poisonTurns = 0;
    staticTurns = 0;
    curseTurns = 0;
    blessTurns = 0;
    attackIncrease = 0;
    attackTurns = 0;
    dodgeChance = 0;
    dodgeTurns = 0;
  }
   
   public int getEnergyCost(int energyCost) {
     if (staticTurns > 0) {
       energyCost *= 2;
     }
   
     return energyCost;
   }
   
   public int modifyIncomingDamage(int damage) {
     if (curseTurns > 0) {
       damage *= 2;
     }
   
     if (blessTurns > 0) {
       damage /= 2;
     }
   
     return damage;
   }
   
   public void endTurn() {
     if (attackTurns > 0) {
       attackTurns--;
   
       if (attackTurns == 0) {
         attackIncrease = 0;
       }
     }
   
     if (dodgeTurns > 0) {
       dodgeTurns--;
   
       if (dodgeTurns == 0) {
         dodgeChance = 0;
       }
     }
   
     if (staticTurns > 0) {
       staticTurns--;
     }
   
     if (curseTurns > 0) {
       curseTurns--;
     }
   
     if (blessTurns > 0) {
       blessTurns--;
     }
   }

   public int getAttackDamage(int damage) {
     if (attackTurns > 0) {
       damage += attackIncrease;
   
       attackIncrease = 0;
       attackTurns = 0;
     }
   
     return damage;
   }
   
   public boolean dodgeAttack() {
     if (dodgeTurns > 0) {
       int roll = (int)(Math.random() * 100);
   
       return roll < dodgeChance;
     }
   
     return false;
   }
}

//all the burn, and specials
   public void applySpecial(StatusEffects effects) {
     if (specialType == SpecialType.AttackIncrease) {
       applyAttackIncrease(effects);
     }
     else if (specialType == SpecialType.DodgeIncrease) {
       applyDodgeIncrease(effects);
     }
     else if (specialType == SpecialType.Water) {
       clearNegativeEffects(effects);
     }
     else if (specialType == SpecialType.Curse) {
       applyCurse(effects);
     }
     else if (specialType == SpecialType.Bless) {
       applyBless(effects);
     }
   }
   
   public void applyDamageEffect(StatusEffects effects) {
     if (damageType == DamageType.Burn) {
       applyBurn(effects);
     }
     else if (damageType == DamageType.Poison) {
       applyPoison(effects);
     }
     else if (damageType == DamageType.Static) {
       applyStatic(effects);
     }
   }
   
   public void applyBurn(StatusEffects effects) {
     if (effects.burnStacks < 2) {
       effects.burnStacks++;
     }
   
     effects.burnTurns = 3;
   }
   
   public void applyPoison(StatusEffects effects) {
     effects.poisonDamage = 5;
     effects.poisonTurns = 4;
   }
   
   public void applyStatic(StatusEffects effects) {
     effects.staticTurns = 2;
   }
      
   public void applyCurse(StatusEffects effects) {
     effects.curseTurns = 2;
   }
   
   public void applyBless(StatusEffects effects) {
     effects.blessTurns = 2;
   }
   
   public void applyAttackIncrease(StatusEffects effects) {
     effects.attackIncrease = power;
     effects.attackTurns = 2;
   }
   
   public void applyDodgeIncrease(StatusEffects effects) {
     effects.dodgeChance = power;
     effects.dodgeTurns = 2;
   }
   
//damage over time
   public int startTurnDamage(StatusEffects effects) {
     int damage = 0;
   
     if (effects.burnTurns > 0) {
       damage += effects.burnStacks * 20;
       effects.burnTurns--;
   
       if (effects.burnTurns == 0) {
         effects.burnStacks = 0;
       }
     }
   
     if (effects.poisonTurns > 0) {
       damage += effects.poisonDamage;
       effects.poisonDamage *= 2;
       effects.poisonTurns--;
   
       if (effects.poisonTurns == 0) {
         effects.poisonDamage = 0;
       }
     }
   
     return damage;
   }

//water
   public void clearNegativeEffects(StatusEffects effects) {
     effects.burnStacks = 0;
     effects.burnTurns = 0;
     effects.poisonDamage = 0;
     effects.poisonTurns = 0;
     effects.staticTurns = 0;
     effects.curseTurns = 0;
   }

   public String toString() {
      return name;
   }
}

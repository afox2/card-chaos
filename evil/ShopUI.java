import java.util.ArrayList;

public class Shop {
//variables and constructor
  private Player player;
  private ArrayList<Item> shopItems;

  public Shop(Player player) {
    this.player = player;
    shopItems = new ArrayList<Items>();
  }

//actual shop stuff
//loads the items into the shop
  public void loadItems() {
    shopItems.clear();
    
    Card cards = new Card("000", "Temporary", Card.Type.Damage, Card.DamageType.None, Card.BlockType.None, Card.SpecialType.None, 0, 0);
    MaterialTypes materials = new MaterialTypes();
  
    addShopItem(cards.normalAttack(), 1);
    addShopItem(cards.basicHealing(), 1);
    addShopItem(cards.Fireball(), 1);
    addShopItem(cards.normalShield(), 1);
  
    addShopItem(materials.slime(), 10);
    addShopItem(materials.bones(), 5);
    addShopItem(materials.diamond(), 2);
    addShopItem(materials.emerald(), 1);
  }

  //adds an item and sets its stock
  public void addShopItem(Item item, int amount) {
    item.setAmount(amount);
    shopItems.add(item);
  }

  public boolean buyItem(Item item) {
//checks if item is in stock and player has enough gold
    if (item.getAmount() <= 0) {
      return false;
    }
    if (player.getGold() < item.getValue()) {
      return false;
    }

//player has enough gold, buys item, adds to inventory, then lowers stock of item
    player.setGold(player.getGold() - item.getValue());
    player.addItem(item);
    item.setAmount(item.getAmount() - 1);

    return true;
  }
  
 public String inspectItem(Item item) {
  if (item == null) {
   return "No item selected";
  }

  if (item.getType().equals("Material")) {
   MaterialType material = (MaterialType) item;
   String details = "";

   details += "Name: " + material.getName() + "\n";
   details += "Description: " + material.getDescription() + n";
   details += "Value: " + material.getValue() + "\n";
   details += "Rarity: " + material.getRarity() + "\n";
   return details;
  }
 }
  
  public boolean checkItemStock(Item item) {
    if (item.getAmount() > 0) {
      return true;
    }

    return false;
  }
}

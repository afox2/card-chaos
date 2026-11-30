import java.util.ArrayList;

public class Shop {
//variables and constructor
  private Player player;
  private ArrayList<Item> shopItems;

  public Shop(Player player) {
    this.player = player;
    shopItems = new ArrayList<Itmes>();
  }

//actual shop stuff
  public void loadItems(Item item) {
    /*
    loads all items to shop
    3 col, 2 row
    col 1 = materials -- bones, slime
    col 2 = cards -- card1, card 2
    col 3 = rare materials -- diamond, emerald

    row 1, cheaper
    row 2, more expensive than row 1
    */
  }

  public boolean buyItem(Item item) {
//checks if item is in stock and player has enough gold
    if (item.getAmoount() <= 0) {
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

   details += "Name: " + material.getName() + "/n";
   details += "Description: " + material.getDescription() + "/n";
   details += "Value: " + material.getValue() + "/n";
   details += "Rarity: " + material.getRarity() + "/n";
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

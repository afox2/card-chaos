import java.util.ArrayList;

public class ArmoryUI {
//variables and constructor
  private Player player;
  private ArrayList<Item> inventory;
  private ArrayList<Item> deck;
  public ArmoryUI(Player player) {
    this.player = player;
    inventory = player.getInventory();
    deck = player.getDeck();
  }

// upgrade stuff
  public boolean checkUpgradeMaterials(Card card) {
    int requiredMaterials = card.getUpgradeCost();
    int owned = 0;

    for (int i = 0; i < inventory.size(); i++) {
      Item item = inventory.get(i);

      if (item.getName().equals(card.getUpgradeMaterial())) {
        owned = item.getAmount();
      }
    }

    if (owned >= requiredMaterials) {
      return true;
    }
    return false;
  }
  
  public boolean upgradeCard(Card card) {
    if (!checkUpgradeMaterials(card)) {
      return false;
    }

    for (int i = 0; i < inventory.size(); i++) {
      Item item = inventory.get(i);

      if (item.getName().equals(card.getUpgradeMaterial())) {
        item.setAmount(item.getAmount() - card.getUpgradeCost());
        card.setLevel(card.getLevel() + 1);
        return true;
      }
    }
    return false;
  }

//selling stuff, cards, materials
  public boolean sellCard(Card card) {
    if (!inventory.contains(card)) {
      return false;
    }

    int sellPrice = (card.getValue() / 2);
    inventory.remove(card);
    deck.remove(card);
    player.setGold(player.getGold() + sellPrice);
    return true;
  }

  public boolean sellMaterial(Item item, int amountSold) {
    if (!inventory.contains(item)) {
      return false;
    }
    if (item.getType().equals("Card")) {
      return false;
    }
    if (item.getAmount() < amountSold || amountSold <= 0) {
      return false;
    }

    int sellPrice = (item.getValue() / 2) * amountSold;
    item.setAmount(item.getAmount() - amountSold);
    player.setGold(player.getGold() + sellPrice);
    if (item.getAmount() == 0) {
      inventory.remove(item);
    }

    return true;
  }
}

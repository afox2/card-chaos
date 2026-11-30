import java.util.ArrayList;

public class InventoryUI {
//declare variables and constructor
 private Player player;
 private ArrayList<Item> inventory;
 private ArrayList<Item> deck;
 private int deckLimit;
 public InventoryUI(Player player) {
  this.player = player;
  inventory = player.getInventory();
  deck = player.getDeck();
  deckLimit = 10;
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
  
 }

//deck stuff, size, add, remove
 public boolean checkDeckSpace() {
  if(deck.size() < deckLimit) {
   return true;
  }
  return false;
 }

 public boolean addCardToDeck(Item item) {
  if(!checkDeckSpace()) {
   return false;
  }
  if(!item.getType().equals("Card")) {
   return false;
  }
  
  deck.add(item);
  return true;
 }

 public boolean removeCardFromDeck(Item item) {
  if (deck.contains(item)) {
   deck.remove(item);
   return true;
  }
  return false;
  }


//filter options in inventory, card type, card level, materials vs cards only
 public ArrayList<Card> filterCardType(String type) {
  ArrayList<Card> filteredCards = new ArrayList<Card>();

  for (int i = 0; i < player.getInventory().size(); i++) {
   Item item = player.getInventory().get(i);

   if (item.getType().equals("Card")) {
    Card card = (Card) item;

    if (card.getCardType().equals(type)) {
     filteredCards.add(card);
    }
   }
  }
  return filteredCards;
 }

 public ArrayList<Card> filterCardLevel(int level) {
  ArrayList<Card> filteredCards = new ArrayList<Card>();

  for (int i = 0; i < player.getInventory().size(); i++) {
   Item item = player.getInventory().get(i);

   if (item.getType().equals("Card")) {
    Card card = (Card) item;

    if (card.getLevel() == level) {
     filteredCards.add(card);
    }
   }
  }
  return filteredCards;
 }

 public ArrayList<Item> filterCardVsMaterial(boolean showCards, boolean showMaterials) {
  ArrayList<Item> filteredItems = new ArrayList<Item>();

  for (int i = 0; i < player.getInventory().size(); i++) {
   Item item = player.getInventory().get(i);

   if (item.getType().equals("Card") && showCards) {
     filteredItems.add(item);
   }
   else if (item.getType().equals("Material") && showMaterials) {
     filteredItems.add(item);
   }
  }
  return filteredItems;
 }
}

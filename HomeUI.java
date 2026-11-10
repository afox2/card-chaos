public class HomeUI {
  private Player player;
  private WorldMap worldMap;
  private Shop shop;
  private Inventory inventory;
  private Armory armory;
  private Level level;

  public HomeUI(Player player) {
    this.player = player;
    worldMap = new WorldMap();

    shop = new Shop(player);
    inventory = new Inventory(player);
    armory = new Armory(player);
    level = new Level(player);
  }


  //if clicks to view more of world; move camera to show other parts
}

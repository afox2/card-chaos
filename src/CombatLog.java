import java.util.ArrayList;
import java.util.Random;

public class CombatLog {
  private final Player player;
  private final ArrayList<Enemy> enemies;
  private final Random random = new Random();
  private int roundCount;
  private boolean combatActive;
  private boolean playerTurn;
  private int enemyIndex;
  private int combatResult;
  private boolean enemyTurnStarted;
  private boolean endTurnRequested;

  public CombatLog(Player player, ArrayList<Enemy> enemies) {
    this(player, enemies, true);
  }

  CombatLog(Player player, ArrayList<Enemy> enemies, boolean startFresh) {
    this.player = player;
    this.enemies = enemies;
    roundCount = 1;
    combatResult = 0; // still going #
    combatActive = true;
    checkCombatStatus();
    if (combatActive) {
      playerTurn = true;
      if (startFresh) {
        startPlayerTurn();
      }
    }
  }

  public int getCombatResult() {
    return combatResult;
  }

  public int getRoundCount() {
    return roundCount;
  }

  public boolean isCombatActive() {
    return combatActive;
  }

  public boolean isPlayerTurn() {
    return playerTurn;
  }

  boolean canSaveOrLoad() {
    return (playerTurn || !combatActive) && !animationsPlaying();
  }

  private boolean animationsPlaying() {
    boolean playing = player.isAnimating();
    for (Enemy enemy : enemies) {
      if (enemy.isAnimating()) {
        playing = true;
      }
    }
    return playing;
  }

  ArrayList<Enemy> getEnemies() {
    return enemies;
  }

  int getEnemyIndex() {
    return enemyIndex;
  }

  void restoreState(int roundCount, boolean playerTurn, int combatResult, int enemyIndex) {
    this.roundCount = roundCount;
    this.playerTurn = playerTurn;
    this.combatResult = combatResult;
    this.enemyIndex = enemyIndex;
    combatActive = combatResult == 0;
  }

  //During Combat action Methods
  public boolean playCard(int cardIndex, Enemy enemy) {
    if (!combatActive || !playerTurn || animationsPlaying() || cardIndex < 0 || cardIndex >= player.getHand().size()) {
      return false;
    }

    Card card = player.getHand().get(cardIndex);
    if (!canPlayCard(player, card)) {
      return false;
    }
    if (card.getType() == Card.Type.Damage && (enemy == null || !enemy.isAlive() || !enemies.contains(enemy))) {
      return false;
    }

    player.useCard(card, enemy);
    player.toDiscard(player.getHand().remove(cardIndex));
    checkCombatStatus();
    return true;
  }

  public void endPlayerTurn() {
    if (combatActive && playerTurn) {
      endTurnRequested = true;
    }
    if (endTurnRequested && !animationsPlaying()) {
      playerTurn = false;
      enemyIndex = 0;
      endTurnRequested = false;
    }
  }

  public boolean flee() {
    int chance = random.nextInt(10) + 1;
    if (chance <= 6) {
      return true; //successful flee, should end combat
    }
    return false; //unsuccessful flee, should set energy to 0 to end turn
  }

  //actual combat methods
  public void CurrCombat() {
    if (animationsPlaying()) {
      return;
    }
    if (combatActive) {
      checkCombatStatus();
    }
    if (combatActive && endTurnRequested) {
      endPlayerTurn();
    }
    if (!combatActive || playerTurn) {
      return;
    }

    while (enemyIndex < enemies.size()) {
      Enemy currEnemy = enemies.get(enemyIndex);
      if (currEnemy.isAlive()) {
        enemyTurn(currEnemy);
        break;
      }
      enemyIndex++;
    }

    if (combatActive && enemyIndex >= enemies.size()) {
      roundCount++;
      startPlayerTurn();
    }
  }

  private void startPlayerTurn() {
    playerTurn = true;
    player.resetEnergy();
    player.updateHand();
  }

  private void enemyTurn(Enemy currEnemy) {
    if (!enemyTurnStarted) {
      currEnemy.resetEnergy();
      currEnemy.updateHand();
      enemyTurnStarted = true;
    }
    ArrayList<Card> hand = currEnemy.getHand();
    int i = 0;
    while (i < hand.size()) {
      Card card = hand.get(i);
      if (!canPlayCard(currEnemy, card)) {
        i++;
        continue;
      }

      currEnemy.useCard(card, player);
      currEnemy.toDiscard(hand.remove(i));
      checkCombatStatus();
      return;
    }
    enemyIndex++;
    enemyTurnStarted = false;
  }

  private boolean canPlayCard(Player player, Card card) {
    return card.getType() != null && card.getEnergyCost() <= player.getEnergy();
  }

  private void checkCombatStatus() {
    if (!player.isAlive()) {
      combatResult = 2; // lose #
    }
    else {
      for (Enemy enemy : enemies) {
        if (enemy.isAlive()) {
          return;
        }
      }
      combatResult = 1; // win #
    }
    combatActive = false;
    playerTurn = false;
  }
}

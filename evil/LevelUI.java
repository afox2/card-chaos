import java.util.ArrayList;

public class LevelUI {
//variables and constructor
  private Player player;
  private CombatLog combatLog;
  private int selectedLevel;
  private boolean levelActive;
  private ArrayList<Enemy> enemies;
  private boolean[] levelsBeaten;
  public LevelUI(Player player) {
    this.player = player;
    selectedLevel = 0;
    levelActive = false;
    enemies = new ArrayList<Enemy>();
    levelsBeaten = new boolean[0];
  }

  public void selectedLevel(int levelNum) {
    selectedLevel = levelNum;
    loadEnemies();
  }

  public void loadEnemies() {
    if (selectedLevel == 1) {
      enemies.add(new Enemy("Slime"));
    }
    else if (selectedLevel == 2) {
      enemies.add(new Enemy("Skeleton"));
    }
    else if (selectedLevel == 3) {
      enemies.add(new Enemy("Dragon"));
    }
    else if (selectedLevel == 4) {
      enemies.add(new Enemy("Golem"));
    }
  }

  public boolean checkLevelBeaten() {
    return levelsBeaten[selectedLevel - 1];
  }
  public ArrayList<Enemy> getEnemies() {
    return enemies;
  }

  public boolean startLeveL() {
    if (levelActive) {
      return false;
    }

    loadEnemies();
    combatLog = new CombatLog(player, enemies);
    levelActive = true;
    return true;
  }

  public void beatLevel() {
    levelsBeaten[selectedLevel - 1] = true;
    levelActive = false;
  }

  public void checkCombatResult() {
    if (combatLog.getCombatResult() == 1) {
      levelsBeaten[selectedLevel - 1] = true;
      levelActive = false;
    }
    else if (combatLog.getCombatResult() == 2) {
      levelActive = false;
    }
  }
}

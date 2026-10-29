public class CombatLog {
  private int TurnCount;
  private boolean CombatActive;
  
  check enemy count
  if enemycount <= 0; set combatactive to false
    load rewards and finished combat interface
  if enemycount > 0; continue combat

  rewards calc (short for calculator)
    check enemy type
    add random # rewards from enemy type to reward pool
  
  check all players and enemies health
  if player health <= 0; 
  if enemy health <= 0; increment enemycount
  if health > 0; continue 
  
  if turncount % 2 = 1; do player turn
  
    run player turn
    check if player drawing deck has cards
    if not; reshuffle discard pile and set as drawing deck
    if it has cards; continue 

    if player uses card
    if card does damage do damage
    if card does effect do effect
    spend energy from card
    add used card to discard pile 
    add card from drawing deck to hand
  
    check if player energy is empty
    if; energy is empty then end player turn
    else; energy is not empty then allow player to play again

    if player clicks end turn; skip to enemy turn
  
    increment TurnCount

  if turncount % 2 = 0; do enemy turn
    check if enemy drawing deck has cards
    if not reshuffle discard pile and set as drawing deck
    if has cards; continue

    Random Select card from enemy hand
    if card does damage do damage
    if card does effect do effect
    spend energy from card
    add used card to discard pile 
    add card from drawing deck to hand
    
    check if player energy is empty
    if; energy is empty then end player turn
    else; energy is not empty then allow player to play again

    increment TurnCount
    rerun loop
}

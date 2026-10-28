public class CombatLog {
  private int TurnCount;
  private boolean CombatActive;
  
  
  check all players and enemies health
  if health <= 0; set enemy to dead
  if health > 0; keep turns going
  
  if turncount % 2 = 1; do player turn
  
    run player turn
    check if player drawing deck has cards
    if not; reshuffle discard pile and set as drawing deck
    if it has cards; continue 
  
    if player uses card--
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

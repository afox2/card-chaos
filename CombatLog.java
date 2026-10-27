public class CombatLog {

  check all players and enemies health
  if health <= 0; set enemy to dead
  if health > 0; keep turns going
  
  
  loop running turn orders
    run active player turn
    check if player drawing deck has cards
    if not; reshuffle discard pile and set as drawing deck
    if it has cards; continue 
  
    if player uses card--
    if card does damage do damage
    if card does effect do effect
    spend energy from card
    add used card to discard pile 
  
    check if player energy is empty
    if; energy is empty then end player turn
    else; energy is not empty then allow player to play again

    rerun loop


  
  if player turn done
  start enemy turn
  set enemy to active player and run loop

  if setting active player strat, then would have to set all values to null
  and assign everything in the loop to which entity was running the turn

  



}

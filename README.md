## Running the Project
In order to use our project, run App.java in src. This should open a window containing the world map for our game. 
In order to interact with the world map, you can move the player character using the arrow keys on the keyboard.

## Entering Combat
Moving the player over a unique square on the map (i.e. not only trees) will enter the player into a battle. Note that moving the character over the path or houses will not enter a battle. Once in a battle, you should be able to see the player’s health (top left), enemy’s health (top right), your deck (bottom left), and your current hand (bottom middle). In order to perform combat, you can click on any of the cards in your hand. These cards either damage the enemy, heal the player’s health, or give the player a shield. Each card costs energy to use, which can be seen as a number above each card. The player’s energy can be seen on the bottom right, starting at 100 and resetting after each turn. Clicking the “End Turn” button will end the player’s turn, allowing the enemy to attack, reducing the player’s health. If the player still has health after the enemy attacks, it returns to the player's turn, adding new cards to the hand from the deck. If the deck becomes empty, it will reshuffle back. This continues until either the player’s or enemy’s health becomes zero, or the “Flee” button is clicked, at which point, combat is ended and the player will return to the world map. Health and shield carry over into the world map.

## Saving/Loading
There is a save and load feature. By clicking the “Save” button in the top right, it saves all the player’s current attributes. The player can then return to that save point at any time by clicking the “Load” button in the top right.

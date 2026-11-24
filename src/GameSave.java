import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class GameSave {
    public static void saveGame(Player player, String fileName){
        try(FileWriter writer = new FileWriter(fileName)){
            writer.write("name=" + player.getName() + "\n");
            // save other player stuff that needs to be saved
        }
        catch(IOException e){
            System.out.println("Error saving game: " + e.getMessage());
        }
    }
    public static void loadGame(String fileName){
        //read from text file to load player data
    }
    public static void main(String[] args){
        String saveFile = "save.txt";
        saveGame(new Player("test", 100), saveFile);
        loadGame(saveFile);
    }
}

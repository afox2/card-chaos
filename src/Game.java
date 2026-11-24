public class Game {
    private static Player player;
    private static char state;
    /*
    c = combat
    m = map
    s = shop
    */

    public static void init() {
        player = new Player("Player", 100);
        state = 'm';
    }

    public static void click(boolean left, int x, int y) {
        switch (state) {
            case 'c':

            case 'm':

            case 's':
                
        }
    }
}

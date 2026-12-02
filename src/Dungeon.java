import java.util.ArrayList;
import java.util.List;


public class Dungeon {

    // members
    private final char[][] map;
    private final int height;
    private final int width;
    private final TileManager tileManager; //obj

    private final List<Things> things = new ArrayList<>();

    // Constructeur
    public Dungeon(int height, int width, TileManager tileManager) {
        this.height = height;
        this.width = width;
        this.tileManager = tileManager;
        this.map = new char[height][width];


        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
               if (i == 0 || i == height - 1 || j == 0 || j == width - 1) {
                    this.map[i][j] = 'W';
                } else {
                    this.map[i][j] = ' ';
                }
            }
        }

        fillThingsArray();
    }

    // methodes

    public void fillThingsArray() {
        things.clear(); // évite les doublons si on rappelle la méthode

        int tileWidth = (int) tileManager.getWidth();
        int tileHeight = (int) tileManager.getHeight();

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                int x = j * tileWidth;
                int y = i * tileHeight;

                if (map[i][j] == 'W') {
                    things.add(new SolidThings(tileHeight, tileWidth, x, y));
                } else if (map[i][j] == ' ') {
                    things.add(new Things(tileHeight, tileWidth, x, y));
                }
            }
        }
    }

    public List<Things> getThings() {
        return this.things;
    }

     public void displayDungeonInConsole(Hitbox hero) {
        int heroColumn = (int) (hero.getX() / tileManager.getWidth());
        int heroRow = (int) (hero.getY() / tileManager.getHeight());

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (i == heroRow && j == heroColumn) {
                    System.out.print('H');
                } else {
                    System.out.print(map[i][j]);
                }
            }
            System.out.println();
        }
    }

        
    }


    


public class Main {
    public static void main(String[] args) {
        TileManager tiles = new TileManager(10, 10);
        Dungeon dungeon = new Dungeon(6, 12, tiles);
        dungeon.fillThingsArray(); // inutile si tu l'appelles dans le constructeur
        System.out.println(dungeon.getThings().size()); // doit afficher 72
    }
}
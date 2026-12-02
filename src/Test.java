public class Test {

    // (String name, double height, double width, double x, double y)
    public static void main(String[] args) {
        Hitbox premierInstance = new Hitbox("Instance1", 10.0, 5.73, 3.2, 3.3);
        Hitbox deuxiemeInstance = new Hitbox("Instance2", 31, 8, 2, 3);
        Hitbox troisiemeInstance = new Hitbox("Instance3", 1, 2, 3, 3);
        Hitbox quatriemeInstance = new Hitbox("Instance4", 2, 2, 50, 50); // loin de tout

        System.out.println("--- Test 1 vs 2 (attendu : true) ---");
        System.out.println("Résultat : " + premierInstance.intersect(deuxiemeInstance));

        System.out.println("\n--- Test 1 vs 3 (attendu : true) ---");
        System.out.println("Résultat : " + premierInstance.intersect(troisiemeInstance));

        System.out.println("\n--- Test 1 vs 4 (attendu : false) ---");
        System.out.println("Résultat : " + premierInstance.intersect(quatriemeInstance));

        System.out.println("\n--- Test 4 vs 1, sens inverse (attendu : false) ---");
        System.out.println("Résultat : " + quatriemeInstance.intersect(premierInstance));

        TileManager tiles = new TileManager(10, 10);
        Dungeon dungeon = new Dungeon(6, 12, tiles);
        Hitbox hero = new Hitbox("Hero", 10, 10, 35, 25); // colonne 3, ligne 2
        dungeon.displayDungeonInConsole(hero);
    }
}
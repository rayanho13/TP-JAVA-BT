public final class Hero extends DynamicThings {
    
    // 1. L'instance référence la classe Hero elle-même
    private static volatile Hero instance = null;

   
    private Hero(int height, int width, int x, int y, int speedX, int speedY) {
        super(height, width, x, y, speedX, speedY);
    }

    // 4. Point d'accès global à l'instance unique
    public static Hero getInstance(int height, int width, int x, int y, int speedX, int speedY) {
        if (instance == null) { // Test 1 (non synchronisé)
            synchronized (Hero.class) {
                if (instance == null) { 
                    instance = new Hero(height, width, x, y, speedX, speedY);
                }
            }
        }
        return instance;
    }

        public void moveIfPossible(double x, double y, Dungeon dungeon) {


}

}
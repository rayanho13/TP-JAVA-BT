public class SolidThings extends Things { 
    // extends pour la dérivation et pour pouvoir appeler super 

    private Hitbox hitBox;


    public SolidThings(int height, int width, int x, int y) {

    super(height, width, x, y);
    this.hitBox = new Hitbox("SolidThing", height, width, x, y);

    }

    
    public Hitbox getHitbox() {
        return this.hitBox;
    }




}
import java.awt.Image; // bonne librairie

public class SolidThings extends Things { 
    // extends pour la dérivation et pour pouvoir appeler super 
    private Hitbox hitBox;

    // 1er constructeur
    public SolidThings(int height, int width, int x, int y) {
        super(height, width, x, y); // Appelle Things(height, width, x, y)
        this.hitBox = new Hitbox("SolidThing", height, width, x, y);
    }

    // 2nd constructeur
// 2nd constructeur : (x, y, image)
    public SolidThings(int x, int y, Image image) {
        super(x, y, image); // Appelle Things(x, y, image) qui calcule déjà width et height !
        
        // On crée la hitbox avec la taille extraite de l'image
        this.hitBox = new Hitbox("SolidThing", this.height, this.width, this.x, this.y);




}

}
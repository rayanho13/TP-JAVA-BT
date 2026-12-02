public class Hitbox {

    // members
    private final double height;
    private final String name;
    private final double width;
    private final double x;
    private final double y;

    // constructeur

    public Hitbox(String name, double height, double width, double x, double y) {
        // creation d'instance locale
        this.height = height;
        this.name = name;
        this.width = width;
        this.x = x;
        this.y = y;
    }


    // methodes //

    // getter
    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public String getName() {
        return this.name;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWidth() {
        return this.width;
    }


public boolean intersect(Hitbox anotherHitbox) {
    

Hitbox gauche;
if (this.x <= anotherHitbox.x) {
    gauche = this;
} else {
    gauche = anotherHitbox;
}


Hitbox droite;
if (gauche == this) {
    droite = anotherHitbox;
} else {
    droite = this;
}
    
    boolean xOverlap;

if (gauche.width > (droite.x - gauche.x)) {
    xOverlap = true;
} else {
    xOverlap = false;
}

    Hitbox haut;
    Hitbox bas;

if (this.y <= anotherHitbox.y) {
    haut = this;
    bas = anotherHitbox;
} else {
    haut = anotherHitbox;
    bas = this;
}

boolean yOverlap;

if (haut.height > (bas.y - haut.y)) {
    yOverlap = true;
} else {
    yOverlap = false;
}


    return xOverlap && yOverlap;
}


}


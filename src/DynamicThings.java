import java.awt.Image; // bonne librairie

public class DynamicThings extends AnimatedThings {

    // attributs propres à DynamicThings
    private int speedX;
    private int speedY;

    public DynamicThings(int height, int width, int x, int y, int speedX, int speedY) {
        super(height, width, x, y);
        this.speedX = speedX;
        this.speedY = speedY;
    }

    public int getSpeedX() {
        return this.speedX;
    }

    public int getSpeedY() {
        return this.speedY;
    }

    public DynamicThings(int x, int y, Image image) {
    super(x, y, image);
}

}
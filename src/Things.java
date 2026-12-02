import java.awt.Image; // bonne librairie

public class Things {

    // attributs
    protected  int height;
    protected int width;
    protected int x;
    protected int y;
    protected Image image;


public Things(int height, int width, int x, int y) {
    this.height = height;
    this.width = width;
    this.x = x;
    this.y = y;


}

public Things(int x, int y, Image image) {
    this.x = x;
    this.y = y;
    this.image = image;

    this.width = image.getWidth(null);
    this.height = image.getHeight(null);
}



}

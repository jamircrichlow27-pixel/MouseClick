import java.awt.*;

public class DreParker {
    String name;
    Image image;
    int xpos;
    int ypos;
    double dx;
    double dy;
    int width;
    int height;
    Rectangle hitbox;
    boolean up = false;
    boolean down = false;
    boolean left = false;
    boolean right = false;
    boolean isClicked = false;


    public DreParker(int xposInput, int yposInput, double dxInput,
                          double dyInput, int widthInput, int heightInput){
        xpos = xposInput;
        ypos = yposInput;
        dx = dxInput;
        dy = dyInput;
        width = widthInput;
        height = heightInput;
        hitbox = new Rectangle(xpos,ypos,width,height);
    }


    public static void main(String[] args) {

    }


}

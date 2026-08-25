package libs.render;

//import javafx.scene.paint.Color;
import libs.utils.MyStringBuilder;

public class Dot {
    private final int x;
    private final int y;
    private final double z;
    private MyColor myColor;

    public Dot(int x, int y, double z){
        this.x = x;
        this.y = y;
        this.z = z;
        this.myColor = new MyColor(0,0,0);
    }

    public Dot(int x, int y, MyColor myColor, double z){
        this.myColor = myColor;
        this(x, y, z);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public MyColor getColor() {
        return myColor;
    }

    public String toString(){
        MyStringBuilder myStringBuilder = new MyStringBuilder("x: ");
        myStringBuilder.add(x);
        myStringBuilder.add("; y: ");
        myStringBuilder.add(y);
        myStringBuilder.add("; z: ");
        myStringBuilder.add(z);
        myStringBuilder.add("; colour: ");
        myStringBuilder.add(myColor.toString());
        return myStringBuilder.resultString();
    }
}

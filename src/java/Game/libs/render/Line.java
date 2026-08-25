package libs.render;

import javafx.scene.paint.Color;
import libs.utils.MyStringBuilder;

public class Line {
    private Dot A;
    private Dot B;
    private final double  k;
    private final double deltaX;
    private final double deltaY;
    private final boolean isLineMoreVertical;

    public Line(Dot A, Dot B){
        if (A.getX() < B.getX()) {
            this.A = A;
            this.B = B;
        }else {
            this.A = B;
            this.B = A;
        }

        deltaX = this.B.getX() - this.A.getX();
        deltaY = this.B.getY() - this.A.getY();
        if (deltaX != 0) {
            this.k = deltaY / deltaX;
        }else {
            this.k = 0;
        }

        this.isLineMoreVertical = Math.abs(k) > 1;
        /*
        if (isLineMoreVertical){
            if (getAY() < getBY()){
                replaceDots();
            }
        }

         */
    }

    public Dot getA() {
        return A;
    }

    public Dot getB() {
        return B;
    }

    public double getK() {
        return k;
    }

    public double getDeltaX() {
        return deltaX;
    }

    public double getDeltaY() {
        return deltaY;
    }

    public int getAX(){
        return A.getX();
    }

    public int getAY(){
        return A.getY();
    }

    public MyColor getColorA(){
        return A.getColor();
    }

    public int getBX(){
        return B.getX();
    }

    public int getBY(){
        return B.getY();
    }

    public MyColor getColorB(){
        return B.getColor();
    }

    public boolean isLineMoreVertical() {
        return isLineMoreVertical;
    }

    public void replaceDots(){
        Dot c = A;
        A = B;
        B = c;
    }

    @Override
    public String toString() {
        MyStringBuilder myStringBuilder = new MyStringBuilder("Dot A: ");
        myStringBuilder.add(A);
        myStringBuilder.add("\nDot B: ");
        myStringBuilder.add(B);
        return myStringBuilder.resultString();
    }
}

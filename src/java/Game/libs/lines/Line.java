package libs.lines;

import libs.math.MyMath;
import libs.render.Dot;

import java.util.ArrayList;

public abstract class Line {
    private Dot A;
    private Dot B;
    private double deltaX;
    private double deltaY;

    public Line(Dot A, Dot B){
        this.A = A;
        this.B = B;
        this.deltaX = MyMath.abs(A.getX()-B.getX());
        this.deltaY = MyMath.abs(A.getY()-B.getY());
    }

    public Line(Dot A){
        this.A = A;
        this.B = A;
        this.deltaX = 0;
        this.deltaY = 0;
    }

    public Line createLine(Dot A, Dot B){
        if ((MyMath.abs(A.getX() - B.getX()) < MyMath.eps) && (MyMath.abs(A.getY() - B.getY()) < MyMath.eps)){
            return new PointLine(A);
        } else if (MyMath.abs(A.getY() - B.getY()) < MyMath.eps) {
            return new VerticalLine(A, B);
        }else if (MyMath.abs(A.getX() - B.getX()) < MyMath.eps){
            return new HorizontalLine(A, B);
        }
        return new DiagonalLine(A, B);
    }

    public Dot getA() {
        return A;
    }

    public Dot getB() {
        return B;
    }

    public double getAX() {
        return A.getX();
    }

    public double getBX() {
        return B.getX();
    }

    public double getAY() {
        return A.getY();
    }

    public double getBY() {
        return B.getY();
    }

    public double getDeltaX(){
        return deltaX;
    }

    public double getDeltaY(){
        return deltaY;
    }
    public abstract ArrayList<Dot> rasterizationLine(Rasterizer rasterizer);
}

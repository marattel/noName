package libs.lines;

import libs.math.MyMath;
import libs.render.Dot;

public class Axis {
    private double mainA;
    private double mainB;
    private double secondaryA;
    private double secondaryB;

    public Axis(Dot A, Dot B, boolean isXMainAxis){
        if (isXMainAxis){
            if (A.getX() < B.getX()){
                this.mainA = A.getX();
                this.mainB = B.getX();
                this.secondaryA = A.getY();
                this.secondaryB = B.getY();
            }else {
                this.mainA = B.getX();
                this.mainB = A.getX();
                this.secondaryA = B.getY();
                this.secondaryB = A.getY();
            }
        }else {
            if (A.getX() < B.getX()){
                this.mainA = A.getY();
                this.mainB = B.getY();
                this.secondaryA = A.getX();
                this.secondaryB = B.getX();
            }else {
                this.mainA = B.getY();
                this.mainB = A.getY();
                this.secondaryA = B.getX();
                this.secondaryB = A.getX();
            }
        }

    }

    public double getMainA() {
        return mainA;
    }

    public double getMainB() {
        return mainB;
    }

    public double getSecondaryA() {
        return secondaryA;
    }

    public double getSecondaryB() {
        return secondaryB;
    }
}

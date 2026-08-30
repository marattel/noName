package libs.lines;

import libs.render.Dot;

import java.util.ArrayList;

public class DiagonalLine extends Line implements SlopedRasterLine {
    //private double mainAxis;
    //private double secondaryAxis;
    private Axis axis;

    public DiagonalLine(Dot A, Dot B){
        super(A, B);
        if (this.getDeltaX() > this.getDeltaY()){
            axis = new Axis(A.getX(), B.getX(), A.getY(), B.getY());
        }else {
            axis = new Axis(A.getX(), B.getX(), A.getY(), B.getY());
        }
    }

    @Override
    public Dot createDot(double mainAxisCoordinate, double secondaryAxisCoordinate) {
        return null;
    }

    @Override
    public ArrayList<Dot> rasterizationLine(Rasterizer rasterizer) {
        return rasterizer.rasterization(this);
    }
}

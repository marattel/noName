package libs.lines;

import libs.render.Dot;

import java.util.ArrayList;

public class PointLine extends Line{
    public PointLine(Dot A){
        super(A);
    }

    @Override
    public ArrayList<Dot> rasterizationLine(Rasterizer rasterizer) {
        ArrayList<Dot> result = new ArrayList<>();
        result.add(this.getA());
        return result;
    }
}

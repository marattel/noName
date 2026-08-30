package libs.lines;

import libs.render.Dot;
import libs.render.MyColor;

import java.util.ArrayList;

public class VerticalLine extends Line{
    public VerticalLine(Dot A, Dot B){
        if (A.getY() > B.getY()){
            Dot temp = B;
            B = A;
            A = temp;
        }
        super(A, B);
    }

    @Override
    public ArrayList<Dot> rasterizationLine(Rasterizer rasterizer) {
        Dot A = this.getA();
        Dot B = this.getB();
        /*
        if (A.getY() > B.getY()){
            Dot temp = A;
            A = B;
            B = temp;
        }
         */
        ArrayList<Dot> dots = new ArrayList<>();
        dots.add(A);
        dots.add(B);
        int x = A.getX();
        for (int y = A.getY() + 1; y < B.getY(); y++){
            double progress = (double)(y - A.getY()) / Math.abs(this.getDeltaY());
            MyColor color = A.getColor().interpolateColor(B.getColor(), progress);
            dots.add(new Dot(x, y, color, 0)); //ноль надо будет заменить на z для z-буфера
        }
        return dots;
    }
}

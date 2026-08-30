package libs.lines;

import libs.render.Dot;
import libs.render.MyColor;

import java.util.ArrayList;

public class HorizontalLine extends Line{
    public HorizontalLine(Dot A, Dot B){
        if (A.getX() > B.getX()){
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
        ArrayList<Dot> dots = new ArrayList<>();
        dots.add(A);
        dots.add(B);
        int y = A.getY();
        for (int x = A.getX() + 1; x < B.getX(); x++){
            double progress = (double)(x - A.getX()) / this.getDeltaX();
            MyColor color = A.getColor().interpolateColor(B.getColor(), progress);
            dots.add(new Dot(x, y, color, 0)); //ноль надо будет заменить на z для z-буфера
        }
        return dots;
    }
}

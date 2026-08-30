package libs.lines;

import libs.render.Dot;
import libs.render.MyColor;

import java.util.ArrayList;

public class XiaolinWu implements Rasterizer{
    @Override
    public ArrayList<Dot> rasterization(@org.jetbrains.annotations.UnknownNullability SlopedRasterLine line) {
        ArrayList <Dot> dots = new ArrayList<>();
        Dot A = line.getA();
        Dot B = line.getB();
        double k = line.getK();
        dots.add(A);
        dots.add(B);
        //boolean isLineMoreVertical = line.isLineMoreVertical();
        //if (isLineMoreVertical) {
            if (line.getAX() + 1 >= line.getBX()){
                //System.out.println(11);
                //line.replaceDots();
            }
            for (int x = line.getAX() + 1; x < line.getBX(); x++) {
                System.out.println("more vertical");
                double idealY = A.getY() + k * (x - A.getX());
                double fraction = idealY - (int)idealY;
                MyColor color1 = interpolateColor(A, B, isLineMoreVertical, x, 1 - fraction);
                MyColor color2 = interpolateColor(A, B, isLineMoreVertical, x, fraction);
                dots.add(new Dot(x, (int) idealY, color1, 0)); //ноль надо будет заменить на z для z-буфера
                dots.add(new Dot(x, (int) idealY + 1, color2, 0)); //ноль надо будет заменить на z для z-буфера
            }
        //}else {
            if (line.getAY() + 1 >= line.getBY()){
                //System.out.println(11);
                //line.replaceDots();
            }
            for (int y = line.getAY() + 1; y < line.getBY(); y++) {
                System.out.println("more horizontal");
                double idealX = A.getX() + k * (y - A.getY());
                double fraction = idealX - (int)idealX;
                MyColor color1 = A.getColor().interpolateColor(B.getColor(), 1 - fraction);
                MyColor color2 = A.getColor().interpolateColor(B.getColor(), fraction);
                dots.add(new Dot((int) idealX, y, color1, 0)); //ноль надо будет заменить на z для z-буфера
                dots.add(new Dot((int) idealX + 1, y, color2, 0)); //ноль надо будет заменить на z для z-буфера
            }
        }
        System.out.println(dots);
        System.out.println(dots.size());
        return dots;
    }
}

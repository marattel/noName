package libs.render;


import java.util.ArrayList;

public class XiaolinWu {
    public static ArrayList<Dot> calculateAllHorizontalLineDots(Line line){
        Dot A = line.getA();
        Dot B = line.getB();
        ArrayList<Dot> dots = new ArrayList<>();
        dots.add(A);
        dots.add(B);
        int y = A.getY();
        for (int x = A.getX() + 1; x < B.getX(); x++){
            double progress = (double)(x - A.getX()) / line.getDeltaX();
            MyColor color = interpolateColor(A.getColor(), B.getColor(), progress);
            dots.add(new Dot(x, y, color, 0)); //ноль надо будет заменить на z для z-буфера
        }
        return dots;
    }
    public static ArrayList<Dot> calculateAllVerticalLineDots(Line line){
        Dot A = line.getA();
        Dot B = line.getB();
        if (A.getY() > B.getY()){
            Dot temp = A;
            A = B;
            B = temp;
        }
        ArrayList<Dot> dots = new ArrayList<>();
        dots.add(A);
        dots.add(B);
        int x = A.getX();
        for (int y = A.getY() + 1; y < B.getY(); y++){
            double progress = (double)(y - A.getY()) / Math.abs(line.getDeltaY());
            MyColor color = interpolateColor(A.getColor(), B.getColor(), progress);
            dots.add(new Dot(x, y, color, 0)); //ноль надо будет заменить на z для z-буфера
        }
        return dots;
    }
    public static ArrayList<Dot> calculateAllWuLineDots(Line line){
        ArrayList <Dot> dots = new ArrayList<>();
        Dot A = line.getA();
        Dot B = line.getB();
        double k = line.getK();
        dots.add(A);
        dots.add(B);
        boolean isLineMoreVertical = line.isLineMoreVertical();
        if (isLineMoreVertical) {
            if (line.getAX() + 1 >= line.getBX()){
                //System.out.println(11);
                line.replaceDots();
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
        }else {
            if (line.getAY() + 1 >= line.getBY()){
                //System.out.println(11);
                line.replaceDots();
            }
            for (int y = line.getAY() + 1; y < line.getBY(); y++) {
                System.out.println("more horizontal");
                double idealX = A.getX() + k * (y - A.getY());
                double fraction = idealX - (int)idealX;
                MyColor color1 = interpolateColor(A, B, isLineMoreVertical, y, 1 - fraction);
                MyColor color2 = interpolateColor(A, B, isLineMoreVertical, y, fraction);
                dots.add(new Dot((int) idealX, y, color1, 0)); //ноль надо будет заменить на z для z-буфера
                dots.add(new Dot((int) idealX + 1, y, color2, 0)); //ноль надо будет заменить на z для z-буфера
            }
        }
        System.out.println(dots);
        System.out.println(dots.size());
        return dots;
    }
    public static ArrayList<Dot> calculateAllLineDots(int x1, int y1, MyColor color1, int x2, int y2, MyColor color2){
        Dot A = new Dot(x1, y1, color1, 0); //ноль надо будет заменить на z для z-буфера
        Dot B = new Dot(x2, y2, color2, 0); //ноль надо будет заменить на z для z-буфера
        return calculateAllLineDots(new Line(A, B));
    }
    public static ArrayList<Dot> calculateAllLineDots(Dot A, Dot B){
        return calculateAllLineDots(new Line(A, B));
    }
    public static ArrayList<Dot> calculateAllLineDots(Line line){
        System.out.println(line);
        double EPS = 1e-12;
        if ((line.getDeltaX() <= EPS) && (Math.abs(line.getDeltaY()) <= EPS)){
            System.out.println("dot");
            ArrayList<Dot> dot = new ArrayList<>();
            dot.add(line.getA());
            return dot;
        }
        if (line.getDeltaX() <= EPS){
            System.out.println("vertical");
            return calculateAllVerticalLineDots(line);
        }
        if (Math.abs(line.getDeltaY()) <= EPS){
            System.out.println("horizontal");
            return calculateAllHorizontalLineDots(line);
        }
        System.out.println("line");
        return calculateAllWuLineDots(line);
    }
    public static MyColor interpolateColor(Dot A, Dot B, boolean isLineMoreVertical, double mainAxisValue, double intensityColor) {
        MyColor color1 = A.getColor();
        MyColor color2 = B.getColor();
        double deltaMainAxis, mainAxis1;
        if (isLineMoreVertical){
            deltaMainAxis = B.getX() - A.getX();
            mainAxis1 = A.getX();
        }else {
            deltaMainAxis = B.getY() - A.getY();
            mainAxis1 = A.getY();
        }
        double partPathTraveled = (mainAxisValue - mainAxis1)/deltaMainAxis;
        double r = color1.getRed() * (1 - partPathTraveled) + color2.getRed() * partPathTraveled;
        double g = color1.getGreen() * (1 - partPathTraveled) + color2.getGreen() * partPathTraveled;
        double b = color1.getBlue() * (1 - partPathTraveled) + color2.getBlue() * partPathTraveled;
        return new MyColor(r, g, b, intensityColor);
    }
    private static MyColor interpolateColor(MyColor color1, MyColor color2, double progress) {
        double r = color1.getRed() * (1 - progress) + color2.getRed() * progress;
        double g = color1.getGreen() * (1 - progress) + color2.getGreen() * progress;
        double b = color1.getBlue() * (1 - progress) + color2.getBlue() * progress;
        return new MyColor(r, g, b, 1.0);  // Всегда непрозрачный
    }
}

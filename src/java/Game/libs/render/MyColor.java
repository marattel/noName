package libs.render;

import libs.utils.MyStringBuilder;

public final class MyColor{
    private double r;
    private double g;
    private double b;
    private double a;


    public MyColor(double r, double g, double b){
        ODZ(new double[] {r, g, b});
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = 1;
    }

    public MyColor(double r, double g, double b, double a){
        ODZ(new double[] {r, g, b, a});
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
    }


    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getG() {
        return g;
    }

    public double getR() {
        return r;
    }

    public void setA(double a) {
        ODZ(a);
        this.a = a;
    }

    public void setB(double b) {
        ODZ(b);
        this.b = b;
    }

    public void setG(double g) {
        ODZ(g);
        this.g = g;
    }

    public void setR(double r) {
        ODZ(r);
        this.r = r;
    }

    public double getRed(){
        return r;
    }

    public double getGreen(){
        return g;
    }

    public double getBlue(){
        return b;
    }


    public MyColor interpolateColor(MyColor color2, double progress) {
        double r = this.getRed() * (1 - progress) + color2.getRed() * progress;
        double g = this.getGreen() * (1 - progress) + color2.getGreen() * progress;
        double b = this.getBlue() * (1 - progress) + color2.getBlue() * progress;
        double a = this.getA() * (1 - progress) + color2.getA() * progress;
        return new MyColor(r, g, b, a);
    }

    public javafx.scene.paint.Color toJavaFXColor(){
        return new javafx.scene.paint.Color(r, g, b, a);
    }

    private static void ODZ(double a){
        if (!(a >= 0 && a <= 1)){
            throw new IllegalArgumentException("MyColor работает со значениями от 0 до 1");
        }
    }

    private static void ODZ(double [] arr){
        for (int i = 0; i < arr.length; i++){
            ODZ(arr[i]);
        }
    }

    @Override
    public String toString() {
        MyStringBuilder myStringBuilder = new MyStringBuilder("(MyColor: Red: ");
        myStringBuilder.add(getR());
        myStringBuilder.add("; Green: ");
        myStringBuilder.add(getG());
        myStringBuilder.add("; Blue: ");
        myStringBuilder.add(getB());
        myStringBuilder.add("; Alfa: ");
        myStringBuilder.add(getA());
        myStringBuilder.add(")");
        return myStringBuilder.resultString();
    }
}

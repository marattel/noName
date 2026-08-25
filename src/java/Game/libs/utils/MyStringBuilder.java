package libs.utils;

public class MyStringBuilder {
    private char[] string;
    private int factLength = 0;

    public MyStringBuilder(){
        this.string = new char[10];
    }
    public MyStringBuilder(String startString){
        char[] arr = startString.toCharArray();
        this.string = new char[arr.length * 2];
        add(arr);
    }

    public void add(String string){
        char[] arr = string.toCharArray();
        add(arr);
    }

    public void add(int data){
        add(Integer.toString(data));
    }

    public void add(float data){
        add(Float.toString(data));
    }

    public void add(double data){
        add(Double.toString(data));
    }

    public void add(char[] arr){
        if (this.string.length < this.factLength + arr.length){
            resize((this.factLength + arr.length) * 2);
        }
        for (int i = 0; i < arr.length; i++) {
            this.string[this.factLength + i] = arr[i];
        }
        this.factLength = this.factLength + arr.length;
    }

    public void add(Object object){
        add(object.toString());
    }

    private void resize(int length){
        char[] newString = new char[length];
        for (int i = 0; i < factLength; i++){
            newString[i] = this.string[i];
        }
        this.string = newString;
    }

    public String resultString(){
        char[] resultString = new char[this.factLength];
        for (int i = 0; i < this.factLength; i++){
            resultString[i] = this.string[i];
        }
        return new String(resultString);
    }

    @Override
    public String toString() {
        return this.resultString();
    }
}

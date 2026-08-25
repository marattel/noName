package libs.utils;

import java.util.ArrayList;
import java.util.List;

public class MassiveTools {
    public static String massiveToString(String [] arr){
        MyStringBuilder answer = new MyStringBuilder("['");
        for (int i = 0; i < arr.length; i++){
            answer.add(arr[i]);
            if (i < arr.length - 1) {
                answer.add("', '");
            }else {
                answer.add("']");
            }
        }
        return answer.resultString();
    }

    public static char[] listToMassive(List<Character> arr){
        char[] result = new char[arr.size()];
        for (int i = 0; i < result.length; i++){
            result[i] = arr.get(i);
        }
        return result;
    }

    /*
    public static <T> T[] listToMassive(ArrayList<T> arr){
        T[] result = (T[]) new Object[arr.size()];
        for (int i = 0; i < arr.size(); i++){
            result[i] = arr.get(i);
        }
        return result;
    }
     */


    public static <T> ArrayList massiveToList(T[] mass){
        ArrayList<T> result = new ArrayList<>();
        for (int i = 0; i < mass.length; i++){
            result.add(mass[i]);
        }
        return result;
    }
}

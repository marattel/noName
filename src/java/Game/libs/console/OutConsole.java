package libs.console;

public interface OutConsole {

    void print(String string);

    default void print(Object object){
        if (object == null) {
            println("null");
        }else {
            print(object.toString());
        }
    }

    default void println(String string){
        print(string);
        print("\n");
    }

    default void println(Object object){
        if (object == null) {
            println("null");
        }else {
            println(object.toString());
        }
    }

    default void println(){
        print("\n");
    }
}

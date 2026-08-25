package libs.console;

public class SystemOut implements OutConsole{

    public SystemOut(){}

    @Override
    public void print(String string) {
        System.out.print(string);
    }
}

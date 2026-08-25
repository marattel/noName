package libs;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.PixelWriter;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.canvas.Canvas;
import libs.console.DevConsole;
import libs.console.OutConsole;
import libs.math.Camera;
import libs.math.LinearAlgebra.Vector3D;
import libs.render.Dot;
import libs.render.Holst;
import libs.render.Model;
import libs.render.MyColor;
import libs.utils.ObjReader;


public class Window extends Application implements Holst, Runnable{
    public static int width = 800;
    public static int height = 600;
    public static Holst me;
    public static List<Model> toRender;
    public static PixelWriter pixelWriter;
    public static Color defaultColor;
    public static List<Dot> toDraw;
    public static List<Camera> cameras;

    private TextArea outArea;
    private TextField textField;
    private DevConsole devConsole;
    private OutConsole outConsole;

    @Override
    public void run() {
        //Stage primaryStage = new Stage();
        String[] args = new String[0];
        Application.launch(Window.class, args);
        //start(primaryStage);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        me = this;
        defaultColor = Color.WHITE;
        Canvas canvas = new Canvas(width, height);
        this.pixelWriter = canvas.getGraphicsContext2D().getPixelWriter();
        Group root = new Group(canvas);
        Scene scene = new Scene(root, width, height);
        primaryStage.setScene(scene);
        primaryStage.show();


        outArea = new TextArea();
        outArea.setEditable(false);
        textField = new TextField();
        BorderPane consoleRoot = new BorderPane();
        consoleRoot.setCenter(outArea);
        consoleRoot.setBottom(textField);

        class ConsoleInGUI implements OutConsole{
            @Override
            public void print(String string) {
                outArea.appendText(string);
            }
        }

        outConsole = new ConsoleInGUI();

        toRender = new ArrayList<>();
        toRender.add(ObjReader.read("Test02.obj"));
        toDraw = new ArrayList<>();
        cameras = new ArrayList<>();
        cameras.add(new Camera(new Vector3D(0.5f, 0.5f, 15), new Vector3D(0.5f, 0.5f, 0), new Vector3D(0, 1, 0)));

        devConsole = new DevConsole(toRender, cameras, outConsole, this);
        textField.setOnAction(event -> {
            String command = textField.getText();
            if (command.isEmpty()){
                return;
            }
            outConsole.println("> " + command);
            textField.clear();
            devConsole.executeCommand(command);
        });

        Scene consoleScene = new Scene(consoleRoot, 700, 500);
        Stage consoleStage = new Stage();
        consoleStage.setScene(consoleScene);
        consoleStage.show();
    }

    public void clearScreen(MyColor color){
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                pixelWriter.setColor(x, y, color.toJavaFXColor());
            }
        }
    }

    public void drawAllDots(){
        clearScreen(new MyColor(1,1,1));
        for (int i = 0; i < toDraw.size(); i++){
            pixelWriter.setColor(toDraw.get(i).getX(), toDraw.get(i).getY(), toDraw.get(i).getColor().toJavaFXColor());
        }
        toDraw.clear();
    }

    public void setPixel(Dot dot){
        toDraw.add(dot);
        //pixelWriter.setColor(dot.getX(), dot.getY(), dot.getColor());
    }
    public int getWidth(){
        return width;
    }
    public int getHeight(){
        return height;
    }

    public Holst getHolst(){
        return this;
    }

    public static Holst getMe() {
        return me;
    }
}

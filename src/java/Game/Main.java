import javafx.application.Application;
import libs.console.DevConsole;
import libs.console.SystemOut;
import libs.gameLogic.Dice;
import libs.gameLogic.MyRandom;

import libs.math.Camera;
import libs.math.LinearAlgebra.Vector3D;
import libs.render.Model;
import libs.utils.ObjReader;
import libs.Window;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        //Dice dice = new Dice(new MyRandom());
        //System.out.println(dice.roll());
        //List<Model> forRender = new ArrayList<>();
        //Model model = ObjReader.read("Test02B.obj");
        //System.out.println(model);
        //model.getAffineTransformer().changeModelMatrixForScaling(10,100,100);
        //forRender.add(model);
        //List<Camera> cameras = new ArrayList<>();
        //cameras.add(new Camera(new Vector3D(0, 0, -15), new Vector3D(1, 0, 0), new Vector3D(0, 1, 0), 100, 100, 100, 10));
        //DevConsole devConsole = new DevConsole(forRender, cameras, new Scanner(System.in), new SystemOut(), null);
        //Thread threadDevConsole = new Thread(devConsole);
        //threadDevConsole.start();

        //Application.launch(UIForConsole.class, args);

        //Thread threadWindow = new Thread();

        Application.launch(Window.class, args);
    }
}

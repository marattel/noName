package libs.console;

import libs.math.LinearAlgebra.Vector3D;
import libs.render.*;
import libs.Window;
import libs.math.Camera;
import libs.utils.MassiveTools;

import java.util.List;
import java.util.Scanner;

public class DevConsole implements Runnable{
    Scanner consoleScanner;
    String journal;
    Holst holst;

    List<Model> listForRender;
    List<Camera> listCameras;

    //int width = 800;
    //int height = 600;
    Render render;
    OutConsole outConsole;

    public DevConsole(List<Model> listForRender, List<Camera> listCameras, Scanner consoleScanner, OutConsole outConsole, Holst holst){
        this.listForRender = listForRender;
        this.consoleScanner = consoleScanner;
        this.journal = "";
        this.listCameras = listCameras;
        this.render = new Render(listForRender, listCameras, 0, holst);
        this.outConsole = outConsole;
        this.holst = holst;
    }

    public DevConsole(List<Model> listForRender, List<Camera> listCameras, OutConsole outConsole, Holst holst){
        this.listForRender = listForRender;
        this.journal = "";
        this.listCameras = listCameras;
        this.render = new Render(listForRender, listCameras, 0, holst);
        this.outConsole = outConsole;
        this.holst = holst;
    }

    @Override
    public void run() {
        runInSystemConsole();
    }

    public void runInSystemConsole(){
        if (consoleScanner == null){
            throw new IllegalArgumentException("Вы инициализировали консоль разработчика без сканера используйте его из GUI, используя команду executeCommand(String input) где input вход консоли, или добавьте сканер, чтобы использовать его.");
        }
        while (true){
            String input = consoleScanner.nextLine();
            executeCommand(input);
        }
    }

    public void executeCommand(String input){
        try {
            String [] commands = input.split("\\s+");
            this.journal = journal + MassiveTools.massiveToString(commands);
            for (int i = 0; i < commands.length; i++) {
                if (commands[i].equals("help")) {
                    outConsole.println("здесь пусто");
                }else if (commands[i].equals("consoleInfo")) {
                    outConsole.println(journal);
                }else if (commands[i].equals("exit")) {
                    System.exit(0);
                    //return;
                }else if (commands[i].equals("getInfoForModelInRender")) {
                    if (i < commands.length - 1){
                        int index = Integer.parseInt(commands[i + 1]);
                        outConsole.println(listForRender.get(index).toString());
                    }
                }else if (commands[i].equals("render")) {
                    render.render();
                }else if (commands[i].equals("drawDots")){
                    javafx.application.Platform.runLater(() -> {
                        List<Dot> dots = render.getDotsToRender();
                        for (int index = 0; index < dots.size(); index++) {
                            holst.setPixel(dots.get(index));
                        }
                        holst.drawAllDots();
                        outConsole.println("готово!");
                        //Window.(render.dotsToRender);
                    });
                }else if (commands[i].equals("viewMatrix")) {
                    outConsole.println(listCameras.get(0).getLookAtMatrix().toString());
                }else if (commands[i].equals("projectionMatrix")) {
                    outConsole.println(listCameras.get(0).getProjectionMatrix().toString());
                }else if (commands[i].equals("goTo")) {
                    Vector3D eye = listCameras.getFirst().getEye();
                    listCameras.getFirst().setEye(eye.sum(new Vector3D(Float.parseFloat(commands[i + 1]), Float.parseFloat(commands[i + 2]), Float.parseFloat(commands[i + 3]))));
                }else if (commands[i].equals("clear")) {
                        holst.clearScreen(new MyColor(1,1,1));
                }else if (commands[i].equals("renderLevel")) {
                    render.setRenderLevel(Integer.parseInt(commands[i+1]));
                }else if (commands[i].equals("imp")) {
                    if (commands[i+1].equals("1")){
                        render.render();
                        javafx.application.Platform.runLater(() -> {
                            List<Dot> dots = render.getDotsToRender();
                            for (int index = 0; index < dots.size(); index++) {
                                holst.setPixel(dots.get(index));
                            }
                            holst.drawAllDots();
                            outConsole.println("готово!");
                        });
                    }
                }else {
                    outConsole.println("Нет такой команды!");
                }
            }
        } catch (Exception e) {
            outConsole.println(e);
        }
    }
}

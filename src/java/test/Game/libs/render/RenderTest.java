package Game.libs.render;

import libs.math.Camera;
import libs.math.LinearAlgebra.Vector3D;
import libs.math.MyMath;
import libs.render.*;
import libs.utils.MassiveTools;
import libs.utils.ObjReader;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RenderTest {
    @Test
    public void testRenderOnModel02(){
        Model model02 = ObjReader.read("Test02.obj");
        Camera camera = new Camera(
                new Vector3D(0.5f ,0.5f, 15),
                new Vector3D(0.5f ,0.5f, 0),
                new Vector3D(0, 1, 0),
                MyMath.toRadians(70),
                800f/600f,
                0.1f,
                100
                );
        ArrayList<Camera> cameras = new ArrayList<>();
        cameras.add(camera);
        ArrayList<Model> models = new ArrayList<>();
        models.add(model02);

        ArrayList<Dot> correctDots = new ArrayList<>();


        class TestHolst implements Holst {
            private ArrayList<Dot> dots;

            public TestHolst(){
                dots = new ArrayList<>();
            }

            @Override
            public void clearScreen(MyColor color) {

            }

            @Override
            public void drawAllDots() {
                //System.out.println(MassiveTools.listToMassive(dots));
                assertEquals(correctDots, dots);
            }

            @Override
            public void setPixel(Dot dot) {
                dots.add(dot);
            }

            @Override
            public int getHeight() {
                return 600;
            }

            @Override
            public int getWidth() {
                return 800;
            }
        }
        TestHolst testHolst = new TestHolst();
        Render renderForTest = new Render(models, cameras, 0, testHolst);
        renderForTest.render();
    }
}

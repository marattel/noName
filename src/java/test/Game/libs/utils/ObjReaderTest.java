package Game.libs.utils;

import libs.math.LinearAlgebra.Vector3D;
import libs.render.Model;
import libs.render.Polygon;
import libs.utils.MassiveTools;
import libs.utils.ObjReader;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ObjReaderTest {
    @Test
    public void readTestModel02(){
        Model testModel = ObjReader.read("Test02.obj");
        ArrayList<Vector3D> vert = new ArrayList<Vector3D>();
        vert.add(new Vector3D(0,0,0));
        vert.add(new Vector3D(1, 0, 0));
        vert.add(new Vector3D(0,1,0));
        vert.add(new Vector3D(1,1,0));
        ArrayList<Polygon> polygons = new ArrayList<>();
        polygons.add(new Polygon(MassiveTools.massiveToList(new Integer []{0, 1, 2}), new ArrayList<>(), new ArrayList<>()));
        polygons.add(new Polygon(MassiveTools.massiveToList(new Integer []{1, 3, 2}), new ArrayList<>(), new ArrayList<>()));
        Model correctModel = new Model(vert, new ArrayList<>(), new ArrayList<>(), polygons);
        assertEquals(correctModel, testModel);
    }
}

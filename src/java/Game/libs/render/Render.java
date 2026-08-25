package libs.render;

import libs.math.Camera;
import libs.math.LinearAlgebra.Matrix4x4;
import libs.math.LinearAlgebra.Vector3D;
import libs.math.LinearAlgebra.Vector4D;

import java.util.ArrayList;
import java.util.List;

public class Render {
    private List<Model> forRender;
    private List<Camera> cameras;
    private int chooseCamera;
    private List<Dot> dotsToRender = new ArrayList<>();
    //private List<Line> lineToRender = new ArrayList<>();
    //private int width;
    //private int height;
    private Holst holst;
    private int renderLevel;
    //private static Render me;


    public Render(List <Model> forRender, List<Camera> cameras, int chooseCamera, Holst holst){
        this.cameras = cameras;
        this.forRender = forRender;
        this.chooseCamera = chooseCamera;
        //this.width = width;
        //this.height = height;
        this.holst = holst;
        this.renderLevel = 2;
        //me = this;
    }

    public void render(){
        dotsToRender.clear();
        Camera camera = cameras.get(chooseCamera);
        Matrix4x4 V = camera.getLookAtMatrix();
        Matrix4x4 P = camera.getProjectionMatrix();
        Matrix4x4 pre = P.multiply(V);
        for (int i = 0; i < this.forRender.size(); i++){
            Model model = this.forRender.get(i);
            Matrix4x4 M = model.getAffineTransformer().getModelMatrix();
            Matrix4x4 pro = pre.multiply(M);
            for (int polygonIndex = 0; polygonIndex < model.getPolygons().size(); polygonIndex++) {
                Polygon polygon = model.getPolygons().get(polygonIndex);
                ArrayList<Dot> dotsPolygon = new ArrayList<>();
                for (int indexVerticesInPolygon = 0; indexVerticesInPolygon < polygon.verticesIndexes.size(); indexVerticesInPolygon++) {
                    Vector4D vector4D = pro.multiplyByVector(model.getVertices().get(polygon.verticesIndexes.get(indexVerticesInPolygon)).toVector4D());
                    Vector3D vector3D = vector4D.normalizationToVector3D();
                    //System.out.println(vector4D);
                    //System.out.println(vector3D);
                    //float scale = (holst.getHeight() - 1) / 2.0f;  // общий масштаб для X и Y
                    //int x = (int)(scale * vector3D.getX() + (holst.getWidth() - 1) / 2.0f);
                    //int y = (int)(scale * (1 - vector3D.getY()) + (holst.getHeight() - 1) / 2.0f);
                    int x = (int) (((holst.getWidth() - 1) / 2f) * vector3D.getX() + ((holst.getWidth() - 1) / 2f));
                    int y = (int) (((1 - holst.getHeight()) / 2f) * vector3D.getY() + ((holst.getHeight() - 1) / 2f));
                    Dot result = new Dot(x, y, vector3D.getZ());
                    //System.out.println(result);
                    //System.out.println(dotsPolygon.size());
                    dotsPolygon.add(result);
                }
                //System.out.println(new Dot[]{dotsPolygon.getLast(), dotsPolygon.getFirst()});
                if (renderLevel > 1) {
                    dotsToRender.addAll(XiaolinWu.calculateAllLineDots(dotsPolygon.getLast(), dotsPolygon.getFirst()));
                    for (int dotsInd = 1; dotsInd < dotsPolygon.size(); dotsInd++) {
                        //System.out.println(new Dot[]{dotsPolygon.get(dotsInd), dotsPolygon.get(dotsInd - 1)});
                        dotsToRender.addAll(XiaolinWu.calculateAllLineDots(dotsPolygon.get(dotsInd), dotsPolygon.get(dotsInd - 1)));
                    }
                }
                System.out.println(dotsPolygon);

                dotsToRender.addAll(dotsPolygon);
                dotsPolygon.clear();
                //System.out.println(dotsToRender.size());
            }
        }
        //System.out.println(camera);
    }

    public int getChooseCamera() {
        return chooseCamera;
    }

    public List<Camera> getCameras() {
        return cameras;
    }



    public List<Model> getForRender() {
        return forRender;
    }

    public void setCameras(List<Camera> cameras) {
        this.cameras = cameras;
    }

    public void setChooseCamera(int chooseCamera) {
        this.chooseCamera = chooseCamera;
    }

    public void setForRender(List<Model> forRender) {
        this.forRender = forRender;
    }

    public List<Dot> getDotsToRender() {
        return dotsToRender;
    }

    public void setDotsToRender(List<Dot> dotsToRender) {
        this.dotsToRender = dotsToRender;
    }

    public int getWidth() {
        return holst.getWidth();
    }

    public int getHeight() {
        return holst.getHeight();
    }

    public Holst getHolst() {
        return holst;
    }

    public void setRenderLevel(int renderLevel) {
        this.renderLevel = renderLevel;
    }

    /*
    public void setHeight(int height) {
        this.height = height;
    }

    public void setWidth(int width) {
        this.width = width;
    }
     */
}

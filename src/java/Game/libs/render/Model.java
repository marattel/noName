package libs.render;

import libs.math.AffineTransformer;
import libs.math.LinearAlgebra.Vector2D;
import libs.math.LinearAlgebra.Vector3D;
import libs.utils.MyStringBuilder;

import java.util.List;

public class Model {
    List<Vector3D> vertices;
    List<Vector2D> textureVertices;
    List<Vector3D> normals;
    List<Polygon> polygons;
    private AffineTransformer affineTransformer;

    public Model(List<Vector3D> vertices, List<Vector2D> textureVertices, List<Vector3D> normals, List<Polygon> polygons){
        this.vertices = vertices;
        this.textureVertices = textureVertices;
        this.normals = normals;
        this.polygons = polygons;
        this.affineTransformer = new AffineTransformer();
    }

    public AffineTransformer getAffineTransformer() {
        return affineTransformer;
    }

    public List<Vector3D> getVertices() {
        return vertices;
    }

    public List<Vector2D> getTextureVertices() {
        return textureVertices;
    }

    public List<Polygon> getPolygons() {
        return polygons;
    }

    public List<Vector3D> getNormals() {
        return normals;
    }

    public String toString(){
        MyStringBuilder result = new MyStringBuilder();
        result.add("vertices: ");
        result.add(vertices.toString());
        result.add("\ntextureVertices: ");
        result.add(textureVertices.toString());
        result.add("\nnormals: ");
        result.add(normals.toString());
        result.add("\npolygons: {");
        for (int i = 0; i < polygons.size(); i++){
            result.add("\npolygon");
            result.add(i+1);
            result.add(":\n");
            result.add(polygons.get(i).toString());
        }
        result.add("}");
        return result.resultString();
    }

    @Override
    public boolean equals(Object object) {
        if (object == this){
            return true;
        }
        if (object.getClass() == this.getClass()){
            Model model = (Model) object;
            return vertices.equals(model.vertices) && textureVertices.equals(model.textureVertices) && normals.equals(model.normals) && polygons.equals(model.polygons);
        }
        return false;
    }
}

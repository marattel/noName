package libs.render;

import libs.utils.MyStringBuilder;

import java.util.List;

public class Polygon {
    List<Integer> verticesIndexes;
    List<Integer> textureVerticesIndexes;
    List<Integer> normalsIndexes;

    public Polygon(List<Integer> verticesIndexes, List<Integer> textureVerticesIndexes, List<Integer> normalsIndexes){
        this.verticesIndexes = verticesIndexes;
        this.textureVerticesIndexes = textureVerticesIndexes;
        this.normalsIndexes = normalsIndexes;
        /*
        for (int i = 0; i < verticesIndexes.size(); i++){
            System.out.println(verticesIndexes);
            if (verticesIndexes.get(i) > 0){
                verticesIndexes.set(i, verticesIndexes.get(i) - 1);
            } else {
                verticesIndexes.set(i, verticesIndexes.size() - (verticesIndexes.get(i) - 1));
            }
        }

         */
        for (int i = 0; i < textureVerticesIndexes.size(); i++){
            if (textureVerticesIndexes.get(i) > 0){
                textureVerticesIndexes.set(i, textureVerticesIndexes.get(i) - 1);
            } else {
                textureVerticesIndexes.set(i, textureVerticesIndexes.size() - (textureVerticesIndexes.get(i) - 1));
            }
        }
        for (int i = 0; i < normalsIndexes.size(); i++){
            if (normalsIndexes.get(i) > 0){
                normalsIndexes.set(i, normalsIndexes.get(i) - 1);
            } else {
                normalsIndexes.set(i, normalsIndexes.size() - (normalsIndexes.get(i) - 1));
            }
        }
    }

    public String toString(){
        MyStringBuilder result = new MyStringBuilder("vertices: ");
        result.add(verticesIndexes.toString());
        result.add("\ntextureVertices: ");
        result.add(textureVerticesIndexes.toString());
        result.add("\nnormals: ");
        result.add(normalsIndexes.toString());
        return result.resultString();
    }

    @Override
    public boolean equals(Object object) {
        if (object == this){
            return true;
        }
        if (object.getClass() == this.getClass()){
            Polygon polygon = (Polygon) object;
            return verticesIndexes.equals(polygon.verticesIndexes) && textureVerticesIndexes.equals(polygon.textureVerticesIndexes) && normalsIndexes.equals(polygon.normalsIndexes);
        }
        return false;
    }
}

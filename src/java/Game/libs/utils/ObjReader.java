package libs.utils;

import libs.render.Polygon;
import libs.math.LinearAlgebra.Vector2D;
import libs.math.LinearAlgebra.Vector3D;
import libs.render.Model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class ObjReader {
     public static Model read(String file){
        List<Vector3D> vertices = new ArrayList<>();
        List<Vector2D> textureVertices = new ArrayList<>();
        List<Vector3D> normals = new ArrayList<>();
        List<Polygon> polygons = new ArrayList<>();
        try {
            Scanner scanner = new Scanner(new File(file));
            scanner.useLocale(Locale.US);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.isEmpty()){
                    continue;
                }
                Scanner lineScanner = new Scanner(line.substring(2));
                lineScanner.useLocale(Locale.US);
                if (line.startsWith("vt")){
                    textureVertices.add(new Vector2D(lineScanner.nextFloat(), lineScanner.nextFloat()));
                    continue;
                }
                if (line.startsWith("vn")){
                    normals.add(new Vector3D(lineScanner.nextFloat(), lineScanner.nextFloat(), lineScanner.nextFloat()));
                    continue;
                }
                if (line.startsWith("v")){
                    vertices.add(new Vector3D(lineScanner.nextFloat(), lineScanner.nextFloat(), lineScanner.nextFloat()));
                    continue;
                }
                if (line.startsWith("f")){
                    List<Integer> verticesIndexes = new ArrayList<>();
                    List<Integer> textureVerticesIndexes = new ArrayList<>();
                    List<Integer> normalsIndexes = new ArrayList<>();
                    String[] lines = line.split("\\s+");
                    for (int i = 1; i < lines.length; i++){
                        String[] args = lines[i].split("/");
                        if (!(args[0].isEmpty())) {
                            int vertInd = Integer.parseInt(args[0]);
                            if (vertInd > 0) {
                                verticesIndexes.add(vertInd - 1);
                            }else {
                                verticesIndexes.add(verticesIndexes.size() + (vertInd + 1));

                            }
                        }
                        if (args.length > 1) {
                            if (!(args[1].isEmpty())) {
                                int textVertInd = Integer.parseInt(args[1]);
                                if (textVertInd > 0) {
                                    verticesIndexes.add(textVertInd - 1);
                                }else {
                                    verticesIndexes.add(verticesIndexes.size() + (textVertInd + 1));
                                }
                            }
                        }
                        if (args.length > 2) {
                            if (!(args[2].isEmpty())) {
                                int normInd = Integer.parseInt(args[2]);
                                if (normInd > 0) {
                                    verticesIndexes.add(normInd - 1);
                                }else {
                                    verticesIndexes.add(verticesIndexes.size() + (normInd + 1));
                                }
                            }
                        }
                    }
                    polygons.add(new Polygon(verticesIndexes, textureVerticesIndexes, normalsIndexes));
                }
            }
        } catch (FileNotFoundException e) {
            System.err.print("файла нет на месте");
        }
        return new Model(vertices, textureVertices, normals, polygons);
    }
}

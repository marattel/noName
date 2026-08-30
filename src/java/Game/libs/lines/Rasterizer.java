package libs.lines;

import libs.render.Dot;

import java.util.ArrayList;

public interface Rasterizer {
    abstract ArrayList<Dot> rasterization(SlopedRasterLine line);
}

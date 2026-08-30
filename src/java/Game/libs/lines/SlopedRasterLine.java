package libs.lines;

import libs.render.Dot;

public interface SlopedRasterLine {
    public Dot createDot(double mainAxisCoordinate, double secondaryAxisCoordinate);
}

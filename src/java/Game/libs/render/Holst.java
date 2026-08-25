package libs.render;

import java.awt.*;

public interface Holst {
    void clearScreen(MyColor color);
    void drawAllDots();
    void setPixel(Dot dot);
    int getWidth();
    int getHeight();
}

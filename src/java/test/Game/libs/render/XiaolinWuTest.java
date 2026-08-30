package Game.libs.render;


import libs.render.Dot;
import libs.render.MyColor;
import libs.render.XiaolinWu;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class XiaolinWuTest {
    private final MyColor color = new MyColor(0, 0, 0, 1);

    private Dot dot(int x, int y) {
        return new Dot(x, y, color, 1);
    }

    private Set<String> coordinates(ArrayList<Dot> dots) {
        Set<String> result = new HashSet<>();

        for (Dot dot : dots) {
            result.add(dot.getX() + "," + dot.getY());
        }

        return result;
    }

    @Test
    void horizontalLine() {
        ArrayList<Dot> dots =
                XiaolinWu.calculateAllLineDots(dot(10, 20), dot(15, 20));

        Set<String> expected = Set.of(
                "10,20",
                "11,20",
                "12,20",
                "13,20",
                "14,20",
                "15,20"
        );

        assertEquals(expected, coordinates(dots));
    }

    @Test
    void horizontalLineReversed() {
        ArrayList<Dot> dots =
                XiaolinWu.calculateAllLineDots(dot(15, 20), dot(10, 20));

        Set<String> expected = Set.of(
                "10,20",
                "11,20",
                "12,20",
                "13,20",
                "14,20",
                "15,20"
        );

        assertEquals(expected, coordinates(dots));
    }

    @Test
    void verticalLine() {
        ArrayList<Dot> dots =
                XiaolinWu.calculateAllLineDots(dot(10, 20), dot(10, 25));

        Set<String> expected = Set.of(
                "10,20",
                "10,21",
                "10,22",
                "10,23",
                "10,24",
                "10,25"
        );

        assertEquals(expected, coordinates(dots));
    }

    @Test
    void verticalLineReversed() {
        ArrayList<Dot> dots =
                XiaolinWu.calculateAllLineDots(dot(10, 25), dot(10, 20));

        Set<String> expected = Set.of(
                "10,20",
                "10,21",
                "10,22",
                "10,23",
                "10,24",
                "10,25"
        );

        assertEquals(expected, coordinates(dots));
    }

    @Test
    void xMajorLine() {
        ArrayList<Dot> dots =
                XiaolinWu.calculateAllLineDots(dot(10, 20), dot(20, 15));

        assertTrue(dots.size() > 2);

        Set<String> actual = coordinates(dots);

        assertTrue(actual.contains("10,20"));
        assertTrue(actual.contains("20,15"));

        // X должен быть главной осью.
        for (int x = 10; x <= 20; x++) {
            final int copyX = x;
            assertTrue(
                    actual.stream().anyMatch(p -> p.startsWith(copyX + ",")),
                    "Нет точки для x=" + x
            );
        }
    }

    @Test
    void yMajorLine() {
        ArrayList<Dot> dots =
                XiaolinWu.calculateAllLineDots(dot(10, 20), dot(15, 30));

        assertTrue(dots.size() > 2);

        Set<String> actual = coordinates(dots);

        assertTrue(actual.contains("10,20"));
        assertTrue(actual.contains("15,30"));

        // Y должен быть главной осью.
        for (int y = 20; y <= 30; y++) {
            final int copyY = y;
            assertTrue(
                    actual.stream().anyMatch(p -> p.endsWith("," + copyY)),
                    "Нет точки для y=" + y
            );
        }
    }

    @Test
    void problematicLineFromRenderer() {
        ArrayList<Dot> dots =
                XiaolinWu.calculateAllLineDots(dot(395, 304), dot(403, 302));

        Set<String> actual = coordinates(dots);

        assertTrue(actual.contains("395,304"));
        assertTrue(actual.contains("403,302"));

        // Для этой линии X — главная ось:
        // dx = 8
        // dy = -2
        //
        // Поэтому каждый X от 395 до 403
        // должен быть представлен.
        for (int x = 395; x <= 403; x++) {
            final int copyX = x;
            assertTrue(
                    actual.stream().anyMatch(p -> p.startsWith(copyX + ",")),
                    "Нет точки для x=" + x
            );
        }
    }

    @Test
    void singlePoint() {
        ArrayList<Dot> dots =
                XiaolinWu.calculateAllLineDots(dot(10, 10), dot(10, 10));

        assertEquals(1, dots.size());

        assertEquals(10, dots.getFirst().getX());
        assertEquals(10, dots.getFirst().getY());
    }
}

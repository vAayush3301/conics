package av.anim.conic.models;

import java.awt.*;

public class Point {
    private int x, y;
    private Color pColor;

    public Point(int x, int y, Color pColor) {
        this.x = x;
        this.y = y;
        this.pColor = pColor;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setX(int x) {
        this.x = x;
    }
}

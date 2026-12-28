package av.anim.conic.models;

import java.awt.*;

public class Point {
    private int x, y;
    private int pX, pY;
    private Color pColor;
    private float dirX, dirY;

    public Point(int x, int y, Color pColor) {
        this.x = x;
        this.y = y;
        this.pColor = pColor;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.pX = this.x;
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.pY = this.y;
        this.y = y;
    }

    public float getDirX() {
        return x - pX;
    }

    public float getDirY() {
        return y - pY;
    }

    public void setDirX(float dirX) {
        this.dirX = dirX;
    }

    public void setDirY(float dirY) {
        this.dirY = dirY;
    }
}

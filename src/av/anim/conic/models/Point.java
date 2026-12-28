package av.anim.conic.models;

import java.awt.*;
import java.util.concurrent.ThreadLocalRandom;

public class Point {
    private final Color color;
    private float x, y;
    private float dirX, dirY;

    public Point(float x, float y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;

        double angle = ThreadLocalRandom.current()
                .nextDouble(0, 2 * Math.PI);

        float speed = 3.0f;

        dirX = (float) (speed * Math.cos(angle));
        dirY = (float) (speed * Math.sin(angle));
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public float getDirX() {
        return dirX;
    }

    public void setDirX(float dirX) {
        this.dirX = dirX;
    }

    public float getDirY() {
        return dirY;
    }

    public void setDirY(float dirY) {
        this.dirY = dirY;
    }

    public Color getColor() {
        return color;
    }
}
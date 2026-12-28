package av.anim.conic.visuals;

import av.anim.conic.models.Point;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Ellipse extends JPanel {

    private final int major, minor;
    private final float invA2, invB2;
    private final float absFocus;

    private final ArrayList<Point> points = new ArrayList<>();

    public Ellipse(int major, int minor) {
        this.major = major;
        this.minor = minor;

        setBackground(Color.BLACK);

        float a = major / 2.0f;
        float b = minor / 2.0f;

        invA2 = 1.0f / (a * a);
        invB2 = 1.0f / (b * b);

        absFocus = (float) Math.sqrt(a * a - b * b);

        points.add(new Point(absFocus, 0, Color.GREEN));
    }

    public void update() {
        int count = points.size();

        for (int i = 0; i < count; i++) {
            Point p = points.get(i);

            movePoint(p);
            reflectPoint(p);
            pointOnFocus(p);
        }
    }

    private void movePoint(Point p) {
        p.setX(p.getX() + p.getDirX());
        p.setY(p.getY() + p.getDirY());
    }

    private void reflectPoint(Point p) {
        float x = p.getX();
        float y = p.getY();

        float eq = x * x * invA2 + y * y * invB2;

        if (eq < 1.0f) return;

        float nx = x * invA2;
        float ny = y * invB2;

        float dx = p.getDirX();
        float dy = p.getDirY();

        float dot = dx * nx + dy * ny;

        if (dot <= 0) return;

        float k = 2 * dot / (nx * nx + ny * ny);

        p.setDirX(dx - k * nx);
        p.setDirY(dy - k * ny);

        float correction = 1.0f / (float) Math.sqrt(eq);

        p.setX(x * correction);
        p.setY(y * correction);
    }

    private void pointOnFocus(Point p) {
        float x = p.getX();
        float y = p.getY();

        float dx = Math.abs(x) - absFocus;

        if (dx * dx + y * y <= 9.0f) {
            points.add(new Point(x, y, randomColor()));
        }
    }

    private Color randomColor() {
        return Color.getHSBColor(
                (float) Math.random(), 0.8f, 1.0f
        );
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(getWidth() / 2.0, getHeight() / 2.0);
        g2.scale(1, -1);

        drawEllipse(g2);

        for (int i = 0; i < points.size(); i++) {
            Point p = points.get(i);

            g2.setColor(p.getColor());

            g2.drawOval(
                    (int) (p.getX() - 5),
                    (int) (p.getY() - 5),
                    10, 10
            );
        }

        g2.dispose();
    }

    private void drawEllipse(Graphics2D g2) {
        g2.setColor(Color.WHITE);

        g2.drawOval(-major / 2, -minor / 2, major, minor);

        g2.fillOval((int) absFocus - 2, -2, 4, 4);
        g2.fillOval((int) -absFocus - 2, -2, 4, 4);
    }
}
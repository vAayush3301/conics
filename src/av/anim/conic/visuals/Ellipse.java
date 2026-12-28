package av.anim.conic.visuals;

import av.anim.conic.models.Point;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Ellipse extends JPanel {
    private final int major, minor;
    private final double abs_focus;
    private Point initPoint;
    private ArrayList<Point> points;

    public Ellipse(int major, int minor) {
        this.setLayout(null);
        this.setBackground(Color.BLACK);
        this.setForeground(Color.WHITE);

        this.major = major;
        this.minor = minor;

        this.abs_focus = Math.sqrt((major * major) - (minor * minor)) / 2;

        initPoint = new Point((int) abs_focus, 0, randomColor());
        points = new ArrayList<>();
        points.add(initPoint);
    }

    private static Color randomColor() {
        return Color.getHSBColor(
                (float) Math.random(),
                0.8f,
                1.0f
        );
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(getWidth() / 2.0, getHeight() / 2.0);
        g2.scale(1, -1);

        drawEllipse(g2);

        for (Point point : points) {
            g2.setColor(point.getpColor());

            g2.fillOval(
                    (int) (point.getX() - 2),
                    (int) (point.getY() - 2),
                    4, 4
            );
        }

        g2.dispose();
    }

    private void drawEllipse(Graphics2D g2) {
        g2.setColor(Color.WHITE);
        g2.drawOval(-major / 2, -minor / 2, major, minor);
        g2.drawOval((int) -abs_focus, 0, 2, 2);
        g2.drawOval((int) abs_focus, 0, 2, 2);
    }

    private void movePoint(Point point) {
        point.setX(point.getX() + point.getDirX());
        point.setY(point.getY() + point.getDirY());
    }

    private void reflectPoint(Point point) {
        float x = point.getX();
        float y = point.getY();

        float a = (float) (major / 2.0);
        float b = (float) (minor / 2.0);

        float eq = x * x / (a * a) + y * y / (b * b);

        if (eq < 1.0f) return;

        float dirX = point.getDirX();
        float dirY = point.getDirY();

        float nX = x / (a * a);
        float nY = y / (b * b);

        float dot = dirX * nX + dirY * nY;
        float n2 = nX * nX + nY * nY;

        if (dot <= 0) return;

        point.setDirX(dirX - 2 * dot * nX / n2);
        point.setDirY(dirY - 2 * dot * nY / n2);
    }

    private void pointOnFocus(Point point) {
        float x = point.getX();
        float y = point.getY();

        float tolerance = 3.0f;

        if (Math.abs(y) < tolerance &&
                (Math.abs(x - abs_focus) < tolerance ||
                        Math.abs(x + abs_focus) < tolerance)) {

            Point newPoint = new Point(x, y, randomColor());
            points.add(newPoint);
        }
    }
}

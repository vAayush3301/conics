package av.anim.conic.visuals;

import av.anim.conic.models.Point;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class Ellipse extends JPanel {
    private final int major, minor;
    private final double abs_focus;
    private float initDirX, initDirY;
    private Point initPoint;
    private Point[] points;

    public Ellipse(int major, int minor) {
        this.setLayout(null);
        this.setBackground(Color.BLACK);
        this.setForeground(Color.WHITE);

        this.major = major;
        this.minor = minor;

        this.abs_focus = Math.sqrt((major * major) - (minor * minor)) / 2;

        initDirX = new Random().nextFloat(-1, 1);
        initDirX = new Random().nextFloat(-1, 1);

        initPoint = new Point((int) abs_focus, 0, Color.GREEN);
        points = new Point[]{initPoint};
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.translate(getWidth() / 2.0, getHeight() / 2.0);
        g2.scale(1, -1);

        drawEllipse(g2);

        g2.drawOval((int) (initPoint.getX() + initDirX - 2.5), (int) (initPoint.getY() + initDirY - 2.5), 10, 10);
        movePoint(initPoint, (int) (initPoint.getX() + initDirX - 2.5), (int) (initPoint.getY() + initDirY - 2.5));
        reflectPoint(initPoint);
    }

    private void drawEllipse(Graphics2D g2) {
        g2.setColor(Color.WHITE);
        g2.drawOval(-major / 2, -minor / 2, major, minor);
        g2.drawOval((int) -abs_focus, 0, 2, 2);
        g2.drawOval((int) abs_focus, 0, 2, 2);
    }

    private void movePoint(Point point, int x, int y) {
        point.setX(x);
        point.setY(y);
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

        initDirX = dirX - 2 * dot * nX / n2;
        initDirY = dirY - 2 * dot * nY / n2;

        point.setDirX(initDirX);
        point.setDirY(initDirY);
    }
}

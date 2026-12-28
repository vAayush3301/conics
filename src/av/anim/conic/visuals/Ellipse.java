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
}

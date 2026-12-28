package av.anim.conic.visuals;

import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Frame extends JFrame implements KeyListener {
    private Timer timer;

    public Frame(JPanel panel) {
        this.setTitle("Conics");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setExtendedState(MAXIMIZED_BOTH);
        this.setUndecorated(true);
        this.addKeyListener(this);
        this.add(panel);

        timer = new Timer(16, e -> {
            if (panel instanceof Ellipse) {
                ((Ellipse) panel).update();
            }

            panel.repaint();
        });

        timer.setCoalesce(true);
    }

    public void visibility(boolean visibility) {
        this.setVisible(visibility);
        if (visibility) {
            timer.start();
        } else timer.stop();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        }
    }
}

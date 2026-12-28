package av.anim.conic;

import av.anim.conic.visuals.Ellipse;
import av.anim.conic.visuals.Frame;

public class Main {
    public static void main(String[] args) {
        Frame frame = new Frame(new Ellipse(800, 600));
        frame.visibility(true);
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

public class TestHeart extends JPanel {

    public TestHeart() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(500, 500));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        Heart h = new Heart(50, 50, 400, 400);

        Rectangle2D c = getBounds();
        g2.setColor(new Color(240, 240, 240));
        g2.fill(c);

        g2.setColor(Color.RED);
        g2.fill(h);

        g2.setColor(new Color(150, 0, 0));
        g2.setStroke(new BasicStroke(2f));
        g2.draw(h);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Week 10 – Custom Shape (Heart)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new TestHeart());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

/**
 * Custom Shape that wraps a GeneralPath (because GeneralPath is final).
 * Non-public so it can live in the same file as TestHeart.
 */
class Heart implements Shape {

    private final GeneralPath path;

    public Heart(float x, float y, float w, float h) {
        path = new GeneralPath();

        float x0 = x + 0.5f * w;
        float y0 = y + 0.3f * h;
        float x1 = x + 0.1f * w;
        float y1 = y + 0.0f * h;
        float x2 = x + 0.0f * w;
        float y2 = y + 0.6f * h;
        float x3 = x + 0.5f * w;
        float y3 = y + 0.9f * h;
        float x4 = x + 1.0f * w;
        float y4 = y + 0.6f * h;
        float x5 = x + 0.9f * w;
        float y5 = y + 0.0f * h;

        path.moveTo(x0, y0);
        path.curveTo(x1, y1, x2, y2, x3, y3);
        path.curveTo(x4, y4, x5, y5, x0, y0);
        path.closePath();
    }

    @Override public boolean contains(Rectangle2D rect)              { return path.contains(rect); }
    @Override public boolean contains(Point2D point)                 { return path.contains(point); }
    @Override public boolean contains(double x, double y)            { return path.contains(x, y); }
    @Override public boolean contains(double x, double y, double w, double h) { return path.contains(x, y, w, h); }
    @Override public Rectangle getBounds()                           { return path.getBounds(); }
    @Override public Rectangle2D getBounds2D()                       { return path.getBounds2D(); }
    @Override public PathIterator getPathIterator(AffineTransform at)                  { return path.getPathIterator(at); }
    @Override public PathIterator getPathIterator(AffineTransform at, double flatness) { return path.getPathIterator(at, flatness); }
    @Override public boolean intersects(Rectangle2D rect)            { return path.intersects(rect); }
    @Override public boolean intersects(double x, double y, double w, double h) { return path.intersects(x, y, w, h); }
}

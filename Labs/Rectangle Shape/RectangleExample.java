import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;

/**
 * Demonstrates Rectangle and RoundRectangle shapes using Java 2D.
 * Corresponds to the "Rectangle Shapes" lecture example.
 */
public class RectangleExample extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast to Graphics2D (required for Java 2D shapes)
        Graphics2D g2 = (Graphics2D) g;

        // Improve rendering quality
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        /*
         * Create rectangle shapes
         *
         * (x, y) -> upper-left corner
         * width  -> rectangle width
         * height -> rectangle height
         */
        Rectangle2D r1 = new Rectangle2D.Double(20, 30, 100, 80);
        Rectangle2D r2 = new Rectangle2D.Double(200, 30, 100, 80);
        Rectangle2D r3 = new Rectangle2D.Float(20f, 150f, 100f, 80f);

        /*
         * Create rounded rectangle
         * arcWidth & arcHeight control corner curvature
         */
        RoundRectangle2D rr =
                new RoundRectangle2D.Double(200, 150, 100, 80, 25, 25);

        // Draw and fill shapes
        g2.setColor(Color.BLACK);
        g2.draw(r1);

        g2.setColor(Color.RED);
        g2.draw(r2);

        g2.setColor(Color.BLUE);
        g2.fill(r3);

        g2.setColor(Color.GREEN);
        g2.fill(rr);
    }

    /**
     * Program entry point.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Rectangle Shapes Example");

            frame.setSize(400, 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // Center window
            frame.add(new RectangleExample());
            frame.setVisible(true);
        });
    }
}

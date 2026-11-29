import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

/**
 * Demonstrates scaling a rectangle using AffineTransform in Java 2D.
 */
public class ScaleRectangleExample extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast Graphics to Graphics2D
        Graphics2D g2 = (Graphics2D) g;

        // Enable smoother edges
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Create scaling transformation (scaleX = 2, scaleY = 5)
        AffineTransform tx = new AffineTransform();
        tx.setToScale(2, 5);

        // Original rectangle
        Rectangle2D rect = new Rectangle2D.Double(20, 20, 100, 100);

        // Draw original rectangle
        g2.draw(rect);

        // Create scaled version of the rectangle
        Shape scaledShape = tx.createTransformedShape(rect);

        // Draw scaled rectangle
        g2.draw(scaledShape);
    }

    /**
     * Application entry point.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Affine Transform - Scaling Example");

            frame.setSize(600, 500);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // Center window
            frame.add(new ScaleRectangleExample());
            frame.setVisible(true);
        });
    }
}

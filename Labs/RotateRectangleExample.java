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
 * Demonstrates rotating a rectangle using AffineTransform in Java 2D.
 */
public class RotateRectangleExample extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast to Graphics2D for Java 2D operations
        Graphics2D g2 = (Graphics2D) g;

        // Enable smoother rendering
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Create rotation transform (30 degrees = PI / 6 radians)
        AffineTransform tx = new AffineTransform();
        tx.setToRotation(Math.PI / 6);

        // Create original rectangle
        Rectangle2D rect = new Rectangle2D.Double(20, 20, 100, 100);

        // Move the coordinate system for better visibility
        g2.translate(50, 50);

        // Draw original rectangle
        g2.draw(rect);

        // Apply rotation to rectangle (creates a new Shape)
        Shape rotatedShape = tx.createTransformedShape(rect);

        // Draw rotated rectangle
        g2.draw(rotatedShape);
    }

    /**
     * Application entry point.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Affine Transform - Rotation Example");

            frame.setSize(350, 350);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // Center the window
            frame.add(new RotateRectangleExample());
            frame.setVisible(true);
        });
    }
}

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
 * Demonstrates shearing a rectangle using AffineTransform in Java 2D.
 */
public class ShearRectangleExample extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast Graphics to Graphics2D
        Graphics2D g2 = (Graphics2D) g;

        // Enable antialiasing for smoother edges
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Create shear transformation (shearX = 1, shearY = 0)
        AffineTransform tx = new AffineTransform();
        tx.setToShear(1, 0);

        // Original rectangle
        Rectangle2D rect = new Rectangle2D.Double(20, 20, 100, 100);

        // Draw original rectangle
        g2.draw(rect);

        // Apply shear transformation to rectangle
        Shape shearedShape = tx.createTransformedShape(rect);

        // Draw sheared rectangle
        g2.draw(shearedShape);
    }

    /**
     * Application entry point.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Affine Transform - Shearing Example");

            frame.setSize(500, 350);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // Center the window
            frame.add(new ShearRectangleExample());
            frame.setVisible(true);
        });
    }
}

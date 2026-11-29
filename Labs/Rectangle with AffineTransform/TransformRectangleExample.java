import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.Shape;

/**
 * Demonstrates applying an AffineTransform (translation)
 * to a Rectangle2D in Java 2D.
 */
public class TransformRectangleExample extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast Graphics to Graphics2D
        Graphics2D g2 = (Graphics2D) g;

        // Enable better rendering quality
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Create an affine transformation (translation)
        AffineTransform tx = new AffineTransform();
        tx.setToTranslation(120, 120);

        // Original rectangle
        Rectangle2D rect = new Rectangle2D.Double(20, 20, 100, 100);

        // Draw the original rectangle
        g2.draw(rect);

        // Create and draw the transformed shape
        Shape transformedShape = tx.createTransformedShape(rect);
        g2.draw(transformedShape);
    }

    /**
     * Application entry point.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Affine Transform - Translation Example");

            frame.setSize(350, 350);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // Center window
            frame.add(new TransformRectangleExample());
            frame.setVisible(true);
        });
    }
}

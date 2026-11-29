import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;

/**
 * Demonstrates multiple AffineTransform operations:
 * translation, rotation, and shape transformation.
 */
public class EllipseTransformExample extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast Graphics to Graphics2D
        Graphics2D g2 = (Graphics2D) g;

        // Improve rendering quality
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Move coordinate system origin
        g2.translate(100, 100);

        // Create ellipse
        Shape e = new Ellipse2D.Double(300, 200, 200, 100);

        // Draw original ellipse (dark gray)
        g2.setColor(new Color(160, 160, 160));
        g2.fill(e);

        // Translate ellipse back toward origin
        AffineTransform transform = new AffineTransform();
        transform.translate(-400, -250);
        e = transform.createTransformedShape(e);

        // Draw translated ellipse (light gray)
        g2.setColor(new Color(220, 220, 220));
        g2.fill(e);

        // Draw coordinate axes
        g2.setColor(Color.BLACK);
        g2.drawLine(0, 0, 150, 0); // X-axis
        g2.drawLine(0, 0, 0, 150); // Y-axis

        // Rotate ellipse by 30 degrees
        transform.setToRotation(Math.PI / 6.0);
        e = transform.createTransformedShape(e);

        // Draw rotated ellipse (medium gray)
        g2.setColor(new Color(100, 100, 100));
        g2.draw(e);

        // Translate ellipse back to original position
        transform.setToTranslation(400, 250);
        e = transform.createTransformedShape(e);

        // Draw final ellipse outline (black)
        g2.setColor(Color.BLACK);
        g2.draw(e);
    }

    /**
     * Application entry point.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Ellipse Affine Transform Example");

            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // Center window
            frame.add(new EllipseTransformExample());
            frame.setVisible(true);
        });
    }
}

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.QuadCurve2D;

/**
 * Demonstrates drawing a quadratic Bezier curve using Java 2D.
 * This implementation follows Swing painting best practices.
 */
public class QuadCurveExample extends JPanel {

    /**
     * Paints the quadratic curve on the panel.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast to Graphics2D to access Java 2D features
        Graphics2D g2 = (Graphics2D) g;

        // Enable antialiasing for smoother curves
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Create a quadratic curve:
        // (x1, y1) -> start point
        // (ctrlX, ctrlY) -> control point
        // (x2, y2) -> end point
        QuadCurve2D quad = new QuadCurve2D.Double(
                10, 10,      // start point
                300, 50,     // control point
                200, 200     // end point
        );

        // Draw the curve
        g2.draw(quad);
    }

    /**
     * Application entry point.
     */
    public static void main(String[] args) {
        // Always start Swing applications on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Quadratic Curve Example");

            frame.setSize(400, 350);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // center on screen
            frame.add(new QuadCurveExample());
            frame.setVisible(true);
        });
    }
}

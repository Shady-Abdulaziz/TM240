import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.CubicCurve2D;

/**
 * Demonstrates drawing a Cubic Bezier Curve using Java 2D.
 * This example corresponds directly to the "Cubic Curves" slide.
 */
public class CubicCurveExample extends JPanel {

    /**
     * Paints the cubic curve on the panel.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast Graphics to Graphics2D to enable Java 2D features
        Graphics2D g2 = (Graphics2D) g;

        // Improve visual quality
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        /*
         * Create a cubic Bezier curve
         *
         * (x1, y1)  -> start point
         * (cx1, cy1)-> first control point
         * (cx2, cy2)-> second control point
         * (x2, y2)  -> end point
         */
        CubicCurve2D cubicCurve = new CubicCurve2D.Double(
                50, 50,     // start point
                100, 300,   // first control point
                150, 50,    // second control point
                200, 200    // end point
        );

        // Draw the cubic curve
        g2.draw(cubicCurve);
    }

    /**
     * Program entry point.
     * Uses the Event Dispatch Thread as required by Swing.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Cubic Curve Example");

            frame.setSize(400, 350);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // Center window
            frame.add(new CubicCurveExample());
            frame.setVisible(true);
        });
    }
}

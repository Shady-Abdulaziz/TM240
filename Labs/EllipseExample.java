import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;

/**
 * Demonstrates Ellipse2D and Arc2D shapes using Java 2D.
 * Matches the "Ellipse Shapes" examples from the lecture.
 */
public class EllipseExample extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Convert Graphics to Graphics2D for Java 2D features
        Graphics2D g2 = (Graphics2D) g;

        // Enable anti-aliasing for smoother shapes
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        /*
         * Arc shapes
         * (x, y) -> upper-left of bounding rectangle
         * width, height -> size of bounding rectangle
         * startAngle -> starting angle (degrees)
         * arcAngle -> angular extent
         */
        Arc2D arcPie = new Arc2D.Double(
                50, 50, 100, 50,
                0, 90,
                Arc2D.PIE
        );

        Arc2D arcChord = new Arc2D.Double(
                200, 50, 100, 50,
                10, 160,
               Arc2D.CHORD
        );

        Arc2D arcOpen = new Arc2D.Double(
                50, 200, 100, 50,
                30, 300,
                Arc2D.OPEN
        );

        /*
         * Ellipse shape
         */
        Ellipse2D ellipse = new Ellipse2D.Double(
                200, 200,
                100, 80
        );

        // Draw shapes with different colors
        g2.setColor(Color.BLACK);
        g2.draw(arcPie);

        g2.setColor(Color.BLUE);
        g2.draw(arcChord);

        g2.setColor(Color.GREEN);
        g2.draw(arcOpen);

        g2.setColor(Color.RED);
        g2.draw(ellipse);
    }

    /**
     * Program entry point.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Ellipse & Arc Shapes Example");

            frame.setSize(400, 350);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // Center window
            frame.add(new EllipseExample());
            frame.setVisible(true);
        });
    }
}

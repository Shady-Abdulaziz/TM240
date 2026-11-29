import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Polygon;

/**
 * Demonstrates drawing a Polygon using Java 2D.
 * Corresponds to the "Polygon Shape" lecture example.
 */
public class PolygonExample extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast to Graphics2D for Java 2D features
        Graphics2D g2d = (Graphics2D) g;

        // Enable anti-aliasing for smoother edges
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        /*
         * Define polygon points
         * Each index represents a vertex (x[i], y[i])
         */
        int[] xPoints = {150, 250, 325, 375, 450, 275, 100};
        int[] yPoints = {150, 100, 125, 225, 250, 375, 300};

        // Create the polygon
        Polygon polygon = new Polygon(xPoints, yPoints, xPoints.length);

        // Set drawing color
        g2d.setColor(Color.RED);

        // Draw the polygon outline
        g2d.draw(polygon);
    }

    /**
     * Program entry point.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Polygon Shape Example");

            frame.setSize(500, 450);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null); // Center the window
            frame.add(new PolygonExample());
            frame.setVisible(true);
        });
    }
}

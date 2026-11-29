import javax.swing.*;
import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

public class ShapeUnionExample extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        // Enable anti-aliasing for smoother shapes
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Set a color for the union shape
        g2.setColor(new Color(70, 130, 180)); // Steel blue

        // Create two overlapping circles
        Shape s1 = new Ellipse2D.Double(0, 0, 100, 100);
        Shape s2 = new Ellipse2D.Double(60, 0, 100, 100);

        // Create Area objects for boolean operations
        Area a1 = new Area(s1);
        Area a2 = new Area(s2);

        // Perform union operation
        a1.add(a2);

        // Translate and draw the union
        g2.translate(20, 50);
        g2.fill(a1);

        // Draw the original circles in outline for reference
        g2.setColor(Color.RED);
        g2.setStroke(new BasicStroke(1.5f));
        g2.draw(new Ellipse2D.Double(20, 50, 100, 100));
        g2.draw(new Ellipse2D.Double(80, 50, 100, 100));

        // Add text label
        g2.setColor(Color.BLACK);
        g2.drawString("Union of Two Circles", 20, 180);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Shape Union Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);

            ShapeUnionExample panel = new ShapeUnionExample();
            panel.setBackground(Color.WHITE);

            frame.add(panel);
            frame.setVisible(true);
        });
    }
}

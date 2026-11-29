import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;

public class ClippingExample extends JPanel {

    public ClippingExample() {
        setPreferredSize(new Dimension(400, 300));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Set the clipping region to an ellipse
        g2.clip(new Ellipse2D.Double(0, 0, 200, 100));

        // Draw vertical lines across the entire panel
        // Only the lines inside the ellipse will be visible
        for (int i = 0; i < this.getBounds().getWidth(); i += 5) {
            g2.drawLine(i, 0, i, (int) this.getBounds().getHeight());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Shape Clipping Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new ClippingExample());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

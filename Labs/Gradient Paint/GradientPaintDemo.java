import javax.swing.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;

public class GradientPaintDemo extends JPanel {

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Example 1: Vertical gradient (cyclic)
        Shape s1 = new Rectangle2D.Double(10, 10, 200, 200);
        GradientPaint paint1 = new GradientPaint(
                200, 200, Color.red,
                200, 150, Color.green, true);
        g2.setPaint(paint1);
        g2.fill(s1);

        // Example 2: Horizontal gradient (cyclic)
        Shape s2 = new Rectangle2D.Double(250, 10, 200, 200);
        GradientPaint paint2 = new GradientPaint(
                260, 10, Color.red,
                300, 10, Color.green, true);
        g2.setPaint(paint2);
        g2.fill(s2);

        // Example 3: Diagonal gradient (cyclic)
        Shape s3 = new Rectangle2D.Double(490, 10, 200, 200);
        GradientPaint paint3 = new GradientPaint(
                490, 10, Color.red,
                530, 50, Color.green, true);
        g2.setPaint(paint3);
        g2.fill(s3);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("GradientPaint Examples");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(720, 260);
        frame.add(new GradientPaintDemo());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

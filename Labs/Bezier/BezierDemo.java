import javax.swing.*;
import java.awt.*;
import java.awt.geom.CubicCurve2D;
import java.awt.geom.QuadCurve2D;

public class BezierDemo extends JPanel {

    public BezierDemo() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(800, 400));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Quadratic Bézier (n = 2)
        QuadCurve2D quad = new QuadCurve2D.Float(50, 300, 200, 50, 350, 300);

        g2.setColor(Color.GRAY);
        g2.drawLine(50, 300, 200, 50);
        g2.drawLine(200, 50, 350, 300);
        g2.fillOval(50 - 4, 300 - 4, 8, 8);
        g2.fillOval(200 - 4, 50 - 4, 8, 8);
        g2.fillOval(350 - 4, 300 - 4, 8, 8);

        g2.setColor(new Color(0, 120, 220));
        g2.setStroke(new BasicStroke(2.5f));
        g2.draw(quad);
        g2.drawString("Quadratic Bézier (n=2)", 50, 340);

        // Cubic Bézier (n = 3)
        CubicCurve2D cubic = new CubicCurve2D.Float(450, 300, 500, 50, 650, 350, 750, 100);

        g2.setColor(Color.GRAY);
        g2.drawLine(450, 300, 500, 50);
        g2.drawLine(500, 50, 650, 350);
        g2.drawLine(650, 350, 750, 100);
        g2.fillOval(450 - 4, 300 - 4, 8, 8);
        g2.fillOval(500 - 4, 50 - 4, 8, 8);
        g2.fillOval(650 - 4, 350 - 4, 8, 8);
        g2.fillOval(750 - 4, 100 - 4, 8, 8);

        g2.setColor(new Color(200, 60, 60));
        g2.setStroke(new BasicStroke(2.5f));
        g2.draw(cubic);
        g2.drawString("Cubic Bézier (n=3)", 450, 340);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Week 10 – Bézier Curves Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new BezierDemo());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

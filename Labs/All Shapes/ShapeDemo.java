import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;
import java.awt.image.BufferedImage;

public class ShapeDemo extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Always cast to Graphics2D for Java 2D features
        Graphics2D g2 = (Graphics2D) g;

        // Enable better rendering quality
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        drawShapes(g2);
    }

    private void drawShapes(Graphics2D g2) {
        // Example 1: Gradient-filled ellipse
        GradientPaint gradient = new GradientPaint(50, 50, Color.BLUE,
                150, 150, Color.CYAN, true);
        g2.setPaint(gradient);
        g2.fill(new Ellipse2D.Double(50, 50, 100, 80));

        // Example 2: Complex star using GeneralPath
        GeneralPath star = new GeneralPath();
        star.moveTo(200, 60);
        for (int i = 1; i <= 10; i++) {
            double angle = 2 * Math.PI * i / 10;
            double radius = (i % 2 == 0) ? 40 : 20;
            double x = 200 + radius * Math.sin(angle);
            double y = 60 + radius * Math.cos(angle);
            if (i == 0) star.moveTo(x, y);
            else star.lineTo(x, y);
        }
        star.closePath();
        g2.setPaint(new Color(255, 200, 0));
        g2.fill(star);
        g2.setColor(Color.BLACK);
        g2.draw(star);

        // Example 3: Rounded rectangle with outline
        g2.setPaint(new Color(0, 150, 0));
        g2.fillRoundRect(300, 50, 120, 80, 25, 25);
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(300, 50, 120, 80, 25, 25);

        // Example 4: Cubic curve
        g2.setStroke(new BasicStroke(2));
        g2.setColor(Color.RED);
        CubicCurve2D curve = new CubicCurve2D.Double(
                50, 200,  // start point
                100, 150, // first control point
                150, 250, // second control point
                200, 200  // end point
        );
        g2.draw(curve);

        // Example 5: Arc with different types
        g2.setColor(Color.MAGENTA);
        g2.fillArc(250, 180, 80, 80, 45, 270);
        g2.setColor(Color.BLACK);
        g2.drawArc(250, 180, 80, 80, 45, 270);

        // Example 6: Quadratic curve
        g2.setColor(new Color(128, 0, 128));
        g2.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        QuadCurve2D quadCurve = new QuadCurve2D.Double(
                350, 200,  // start
                400, 150,  // control point
                450, 200   // end
        );
        g2.draw(quadCurve);

        // Example 7: Polygon (triangle)
        int[] xPoints = {400, 450, 350};
        int[] yPoints = {300, 350, 350};
        g2.setPaint(new Color(255, 150, 150));
        g2.fillPolygon(xPoints, yPoints, 3);
        g2.setColor(Color.BLACK);
        g2.drawPolygon(xPoints, yPoints, 3);

        // Example 8: Dashed line
        float[] dashPattern = {10, 5, 5, 5};
        g2.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_MITER, 10, dashPattern, 0));
        g2.setColor(Color.DARK_GRAY);
        g2.drawLine(50, 350, 200, 350);

        // Example 9: Textured rectangle
        TexturePaint texture = createTexturePaint();
        g2.setPaint(texture);
        g2.fill(new Rectangle2D.Double(250, 300, 100, 80));

        // Example 10: Complex composite shape
        g2.setStroke(new BasicStroke(1));
        g2.setColor(Color.BLACK);

        // Draw coordinate system
        g2.drawLine(400, 400, 500, 400); // X-axis
        g2.drawLine(450, 350, 450, 450); // Y-axis
        g2.drawString("X", 505, 395);
        g2.drawString("Y", 455, 345);

        // Draw small shapes
        g2.setColor(Color.RED);
        g2.fillOval(430, 430, 15, 15);
        g2.setColor(Color.BLUE);
        g2.fillRect(470, 370, 15, 15);
    }

    private TexturePaint createTexturePaint() {
        // Create a simple pattern
        BufferedImage pattern = new BufferedImage(20, 20, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = pattern.createGraphics();
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(0, 0, 20, 20);
        g2d.setColor(Color.GRAY);
        g2d.fillRect(0, 0, 10, 10);
        g2d.fillRect(10, 10, 10, 10);
        g2d.dispose();

        return new TexturePaint(pattern, new Rectangle(0, 0, 20, 20));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Complex Shapes Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 500);
            frame.add(new ShapeDemo());
            frame.setVisible(true);
        });
    }
}

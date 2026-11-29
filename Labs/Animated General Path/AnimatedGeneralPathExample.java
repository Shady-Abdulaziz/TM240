import javax.swing.*;
import java.awt.*;
import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;

public class AnimatedGeneralPathExample extends JPanel {
    private float t = 0.0f; // Animation parameter
    private Timer timer;

    public AnimatedGeneralPathExample() {
        // Create animation timer
        timer = new Timer(50, e -> {
            t += 0.02f;
            if (t > 1.0f) t = 0.0f;
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        // Create the main path (same as your example)
        GeneralPath path = new GeneralPath();
        path.moveTo(-50f, 0f);
        path.quadTo(0f, 50f, 50f, 0f);
        path.quadTo(0f, -50f, -50f, 0f);
        path.closePath();

        // Translate to center and draw the main path
        g2.translate(centerX, centerY);
        g2.setColor(new Color(70, 130, 180, 200));
        g2.fill(path);
        g2.setColor(Color.BLUE);
        g2.setStroke(new BasicStroke(3.0f));
        g2.draw(path);

        // Draw an animated point moving along the first quadratic curve
        drawAnimatedPoint(g2, t);

        // Draw the animation path showing how the quadratic curve is generated
        drawQuadraticCurveConstruction(g2, t);

        // Add explanatory text
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        g2.drawString("Quadratic Bézier Curve Animation", -150, -200);
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        g2.drawString("t = " + String.format("%.2f", t), -20, 150);

        // Reset translation
        g2.translate(-centerX, -centerY);
    }

    private void drawQuadraticCurveConstruction(Graphics2D g2, float t) {
        // Points for the first quadratic curve
        Point2D.Float p0 = new Point2D.Float(-50f, 0f);   // Start
        Point2D.Float p1 = new Point2D.Float(0f, 50f);    // Control
        Point2D.Float p2 = new Point2D.Float(50f, 0f);    // End

        // Draw control lines
        g2.setColor(Color.GRAY);
        g2.setStroke(new BasicStroke(1.0f));
        g2.drawLine((int)p0.x, (int)p0.y, (int)p1.x, (int)p1.y);
        g2.drawLine((int)p1.x, (int)p1.y, (int)p2.x, (int)p2.y);

        // Calculate intermediate points for the animation
        // Line between p0 and p1
        Point2D.Float q0 = interpolate(p0, p1, t);
        // Line between p1 and p2
        Point2D.Float q1 = interpolate(p1, p2, t);
        // Final point on the curve
        Point2D.Float b = interpolate(q0, q1, t);

        // Draw the intermediate lines
        g2.setColor(Color.GREEN);
        g2.setStroke(new BasicStroke(1.0f));
        g2.drawLine((int)q0.x, (int)q0.y, (int)q1.x, (int)q1.y);

        // Draw all points
        drawPoint(g2, p0, "P0", Color.RED);
        drawPoint(g2, p1, "P1 (Control)", Color.RED);
        drawPoint(g2, p2, "P2", Color.RED);
        drawPoint(g2, q0, "Q0", Color.ORANGE);
        drawPoint(g2, q1, "Q1", Color.ORANGE);
        drawPoint(g2, b, "B(t)", Color.MAGENTA);
    }

    private void drawAnimatedPoint(Graphics2D g2, float t) {
        // Calculate point on the first quadratic curve
        Point2D.Float p0 = new Point2D.Float(-50f, 0f);
        Point2D.Float p1 = new Point2D.Float(0f, 50f);
        Point2D.Float p2 = new Point2D.Float(50f, 0f);

        Point2D.Float pointOnCurve = quadraticBezier(p0, p1, p2, t);

        // Draw the moving point
        g2.setColor(Color.MAGENTA);
        g2.fillOval((int)pointOnCurve.x - 5, (int)pointOnCurve.y - 5, 10, 10);
    }

    private Point2D.Float quadraticBezier(Point2D.Float p0, Point2D.Float p1,
                                          Point2D.Float p2, float t) {
        float x = (1-t)*(1-t)*p0.x + 2*(1-t)*t*p1.x + t*t*p2.x;
        float y = (1-t)*(1-t)*p0.y + 2*(1-t)*t*p1.y + t*t*p2.y;
        return new Point2D.Float(x, y);
    }

    private Point2D.Float interpolate(Point2D.Float p0, Point2D.Float p1, float t) {
        float x = p0.x + t * (p1.x - p0.x);
        float y = p0.y + t * (p1.y - p0.y);
        return new Point2D.Float(x, y);
    }

    private void drawPoint(Graphics2D g2, Point2D.Float p, String label, Color color) {
        g2.setColor(color);
        g2.fillOval((int)p.x - 3, (int)p.y - 3, 6, 6);
        g2.setColor(Color.BLACK);
        g2.drawString(label, p.x + 5, p.y - 5);
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (!visible) {
            timer.stop();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Animated GeneralPath - Quadratic Curve");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 800);

            AnimatedGeneralPathExample panel = new AnimatedGeneralPathExample();
            panel.setBackground(Color.WHITE);

            frame.add(panel);
            frame.setVisible(true);
        });
    }
}

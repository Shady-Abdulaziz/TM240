package splines;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.GeneralPath;
import java.util.ArrayList;
import java.util.List;

public class BSplinePanel extends JPanel {

    private final List<Point> points = new ArrayList<>();

    public BSplinePanel() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(800, 600));

        // Sample control points (P0..P7) roughly matching the lecture figure
        points.add(new Point(80,  400));
        points.add(new Point(160, 200));
        points.add(new Point(260, 480));
        points.add(new Point(360, 120));
        points.add(new Point(480, 500));
        points.add(new Point(600, 160));
        points.add(new Point(700, 380));
        points.add(new Point(760, 100));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int n = points.size();
        if (n < 4) {
            g2.drawString("Need at least 4 control points", 20, 20);
            return;
        }

        // ---- 1. Draw the control polygon (skeleton) ----
        g2.setColor(new Color(150, 150, 150));
        for (int i = 0; i < n - 1; i++) {
            Point a = points.get(i);
            Point b = points.get(i + 1);
            g2.drawLine(a.x, a.y, b.x, b.y);
        }

        // ---- 2. Draw control points as small squares ----
        g2.setColor(Color.BLACK);
        for (Point p : points) {
            g2.fillRect(p.x - 3, p.y - 3, 6, 6);
        }

        // ---- 3. Build the B-spline as a chain of cubic Béziers ----
        GeneralPath spline = new GeneralPath();

        // ---------- FIRST SEGMENT ----------
        Point p1 = points.get(0);
        Point p2 = points.get(1);
        Point p3 = points.get(2);
        Point p4 = points.get(3);

        spline.moveTo(p1.x, p1.y);

        float x1, y1, x2, y2, x3, y3, x4, y4;

        x1 = p1.x;
        y1 = p1.y;
        x2 = (p1.x + p2.x) / 2.0f;
        y2 = (p1.y + p2.y) / 2.0f;
        x4 = (2.0f * p2.x + p3.x) / 3.0f;
        y4 = (2.0f * p2.y + p3.y) / 3.0f;
        x3 = (x2 + x4) / 2.0f;
        y3 = (y2 + y4) / 2.0f;
        spline.curveTo(x1, y1, x2, y2, x3, y3);

        // ---------- MIDDLE SEGMENTS ----------
        for (int i = 2; i < n - 2; i++) {   // fixed: was "i < n - 4"
            p1 = p2;
            p2 = p3;
            p3 = points.get(i + 2);

            x1 = x4;
            y1 = y4;
            x2 = (p1.x + 2.0f * p2.x) / 3.0f;
            y2 = (p1.y + 2.0f * p2.y) / 3.0f;
            x4 = (2.0f * p2.x + p3.x) / 3.0f;
            y4 = (2.0f * p2.y + p3.y) / 3.0f;
            x3 = (x2 + x4) / 2.0f;
            y3 = (y2 + y4) / 2.0f;
            spline.curveTo(x1, y1, x2, y2, x3, y3);
        }

        // ---------- LAST SEGMENT ----------
        p1 = p2;
        p2 = p3;
        p3 = points.get(n - 2);
        Point pEnd = points.get(n - 1);

        x1 = x4;
        y1 = y4;
        x2 = (p1.x + 2.0f * p2.x) / 3.0f;
        y2 = (p1.y + 2.0f * p2.y) / 3.0f;
        x4 = (p2.x + p3.x) / 2.0f;
        y4 = (p2.y + p3.y) / 2.0f;
        x3 = (x2 + x4) / 2.0f;
        y3 = (y2 + y4) / 2.0f;

        spline.curveTo(x1, y1, x2, y2, x3, y3);

        // Final short segment to actually reach the last control point
        spline.curveTo(p3.x, p3.y, p3.x, p3.y, pEnd.x, pEnd.y);

        // ---- 4. Draw the spline ----
        g2.setColor(new Color(0, 90, 200));
        g2.setStroke(new BasicStroke(2.5f));
        g2.draw(spline);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Week 10 – B-Spline (cubic, GeneralPath)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new BSplinePanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

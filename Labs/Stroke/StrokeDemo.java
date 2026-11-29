import javax.swing.*;
import java.awt.*;
import java.awt.geom.GeneralPath;

public class StrokeDemo extends JPanel {

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Create V-shaped path
        GeneralPath path = new GeneralPath(GeneralPath.WIND_EVEN_ODD);
        path.moveTo(0, 120);
        path.lineTo(80, 0);
        path.lineTo(160, 120);

        // Example 1: Butt cap + Bevel join
        Stroke stroke = new BasicStroke(20,
                BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL);
        g2.setStroke(stroke);
        g2.translate(50, 50);
        g2.draw(path);
        g2.drawString("JOIN_BEVEL", 100, 0);
        g2.drawString("CAP_BUTT", 40, 120);

        // Example 2: Round cap + Miter join
        stroke = new BasicStroke(20,
                BasicStroke.CAP_ROUND, BasicStroke.JOIN_MITER);
        g2.setStroke(stroke);
        g2.translate(200, 0);
        g2.draw(path);
        g2.drawString("JOIN_MITER", 100, 0);
        g2.drawString("CAP_ROUND", 40, 120);

        // Example 3: Square cap + Round join
        stroke = new BasicStroke(20,
                BasicStroke.CAP_SQUARE, BasicStroke.JOIN_ROUND);
        g2.setStroke(stroke);
        g2.translate(200, 0);
        g2.draw(path);
        g2.drawString("JOIN_ROUND", 100, 0);
        g2.drawString("CAP_SQUARE", 40, 120);

        // Example 4: Dash pattern - phase = 0
        float[] dashArray = {60, 20, 20, 40};
        float dashPhase = 0;
        stroke = new BasicStroke(10,
                BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL,
                0, dashArray, dashPhase);
        g2.setStroke(stroke);
        g2.translate(-400, 200);
        g2.drawLine(100, 50, 550, 50);
        g2.drawString("dash=60,20,20,40", 250, 10);
        g2.drawString("phase=0", 0, 50);

        // Example 5: Dash pattern - phase = 20
        dashPhase = 20;
        stroke = new BasicStroke(10,
                BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL,
                0, dashArray, dashPhase);
        g2.setStroke(stroke);
        g2.translate(0, 50);
        g2.drawLine(100, 50, 550, 50);
        g2.drawString("phase=20", 0, 50);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("BasicStroke Demo - Caps, Joins, Dashes");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.add(new StrokeDemo());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

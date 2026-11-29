import javax.swing.*;
import java.awt.*;
import java.awt.geom.GeneralPath;

public class StarWindingDemo extends JPanel {

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Enable anti-aliasing for smoother edges
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        GeneralPath path = new GeneralPath(GeneralPath.WIND_EVEN_ODD);

        float x0 = 100.0f;
        float y0 = 0.0f;
        float x1 = (float) Math.cos(2 * Math.PI / 5.0) * 100;
        float y1 = (float) Math.sin(2 * Math.PI / 5.0) * 100;
        float x2 = (float) Math.cos(4 * Math.PI / 5.0) * 100;
        float y2 = (float) Math.sin(4 * Math.PI / 5.0) * 100;
        float x3 = (float) Math.cos(6 * Math.PI / 5.0) * 100;
        float y3 = (float) Math.sin(6 * Math.PI / 5.0) * 100;
        float x4 = (float) Math.cos(8 * Math.PI / 5.0) * 100;
        float y4 = (float) Math.sin(8 * Math.PI / 5.0) * 100;

        path.moveTo(x2, y2);
        path.lineTo(x0, y0);
        path.lineTo(x3, y3);
        path.lineTo(x1, y1);
        path.lineTo(x4, y4);
        path.closePath();

        // First star - just drawn outline
        g2.translate(120, 120);
        g2.draw(path);

        // Second star - filled with EVEN_ODD rule
        g2.translate(200, 0);
        g2.fill(path);

        // Third star - filled with NON_ZERO rule
        path.setWindingRule(GeneralPath.WIND_NON_ZERO);
        g2.translate(200, 0);
        g2.fill(path);

        // Reset path for curves demo
        path.reset();
        path.moveTo(x0, y0);
        path.lineTo(x1, y1);
        path.lineTo(x2, y2);
        path.lineTo(x3, y3);
        path.lineTo(x4, y4);
        path.closePath();

        path.moveTo(x0, y0);
        path.quadTo(x4, y4, x1, y1);
        path.quadTo(x2, y2, x3, y3);
        path.closePath();

        path.moveTo(x4, y4);
        path.curveTo(x1, y1, x3, y3, x2, y2);
        path.curveTo(x1, y1, x3, y3, x4, y4);

        g2.translate(-400, 220);
        g2.draw(path);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Star Winding Rules Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.add(new StarWindingDemo());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

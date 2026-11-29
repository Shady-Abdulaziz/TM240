import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

public class CompositingDemo extends JPanel {

    private void drawExample(Graphics2D g2, String title,
                             int x, int y, int rule, float alpha) {
        // Save state
        Graphics2D g2d = (Graphics2D) g2.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.translate(x, y);

        // Draw destination (black rectangle)
        g2d.setColor(Color.black);
        g2d.fill(new Rectangle2D.Double(0, 50, 80, 80));

        // Apply compositing rule
        g2d.setComposite(AlphaComposite.getInstance(rule, alpha));

        // Draw source (yellow ellipse)
        g2d.setColor(Color.yellow);
        g2d.fill(new Ellipse2D.Double(40, 10, 100, 100));

        // Draw label
        g2d.setComposite(AlphaComposite.SrcOver);
        g2d.setColor(Color.black);
        g2d.drawString(title, 0, 160);

        g2d.dispose();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        drawExample(g2, "SrcOver (normal)", 50, 30,
                AlphaComposite.SRC_OVER, 1.0f);
        drawExample(g2, "DstOver", 220, 30,
                AlphaComposite.DST_OVER, 1.0f);
        drawExample(g2, "SrcIn", 390, 30,
                AlphaComposite.SRC_IN, 1.0f);
        drawExample(g2, "DstIn", 560, 30,
                AlphaComposite.DST_IN, 1.0f);
        drawExample(g2, "SrcOut", 50, 230,
                AlphaComposite.SRC_OUT, 1.0f);
        drawExample(g2, "DstOut", 220, 230,
                AlphaComposite.DST_OUT, 1.0f);
        drawExample(g2, "SrcAtop", 390, 230,
                AlphaComposite.SRC_ATOP, 1.0f);
        drawExample(g2, "Xor", 560, 230,
                AlphaComposite.XOR, 1.0f);
        drawExample(g2, "SrcOver @ 50% alpha", 50, 430,
                AlphaComposite.SRC_OVER, 0.5f);
        drawExample(g2, "SrcIn @ 50% alpha", 220, 430,
                AlphaComposite.SRC_IN, 0.5f);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Compositing Rules - Porter-Duff");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(760, 680);
        frame.add(new CompositingDemo());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

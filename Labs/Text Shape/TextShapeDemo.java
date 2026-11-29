import javax.swing.*;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.GeneralPath;

public class TextShapeDemo extends JPanel {

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        Font font = new Font("Serif", Font.BOLD, 144);
        FontRenderContext frc = g2.getFontRenderContext();
        GlyphVector gv = font.createGlyphVector(frc, "Java");
        Shape glyph = gv.getOutline(100, 200);

        // Fill with gradient
        g2.setPaint(new GradientPaint(
                0, 0, new Color(255, 0, 0),
                0, 30, new Color(0, 255, 0), true));
        g2.fill(glyph);

        // Draw dashed blue outline
        g2.setColor(Color.blue);
        float[] da = {5.0f, 5.0f};
        g2.setStroke(new BasicStroke(3,
                BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL,
                0, da, 0));
        g2.draw(glyph);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Text as Shape - Gradient + Dashed Outline");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 400);
        frame.add(new TextShapeDemo());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

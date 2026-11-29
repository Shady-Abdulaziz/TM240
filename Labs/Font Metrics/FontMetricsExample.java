import javax.swing.*;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.LineMetrics;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

public class FontMetricsExample extends JPanel {

    public FontMetricsExample() {
        setPreferredSize(new Dimension(600, 400));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // 1. Create a base font and derive a sheared version
        Font font = new Font("Serif", Font.BOLD, 36);
        AffineTransform tx = new AffineTransform();
        tx.shear(0.5, 0);
        g2.setFont(font.deriveFont(tx));
        g2.drawString("Derived font", 100, 100);

        // 2. Reset to normal font and get font render context
        g2.setFont(font);
        FontRenderContext frc = g2.getFontRenderContext();

        // 3. Get string bounds for a sample string
        String str = "String bounds";
        Rectangle2D bounds = font.getStringBounds(str, frc);
        g2.translate(100, 200);
        g2.draw(bounds);          // Draw the bounding rectangle
        g2.drawString(str, 0, 0); // Draw the string inside

        // 4. Demonstrate baseline, ascent, descent, leading
        str = "Baseline, ascent, descent, leading";
        g2.translate(0, 100);
        int w = (int) font.getStringBounds(str, frc).getWidth();
        LineMetrics lm = font.getLineMetrics(str, frc);

        g2.drawLine(0, 0, w, 0);                      // Baseline
        int y = -(int) lm.getAscent();
        g2.drawLine(0, y, w, y);                      // Ascent line
        y = (int) lm.getDescent();
        g2.drawLine(0, y, w, y);                      // Descent line
        y = (int) lm.getDescent() + (int) lm.getLeading();
        g2.drawLine(0, y, w, y);                      // Leading line
        g2.drawString(str, 0, 0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Font Metrics Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new FontMetricsExample());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

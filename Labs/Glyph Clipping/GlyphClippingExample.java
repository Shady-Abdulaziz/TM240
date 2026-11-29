import javax.swing.*;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.Ellipse2D;

public class GlyphClippingExample extends JPanel {

    public GlyphClippingExample() {
        setPreferredSize(new Dimension(500, 400));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Create font and get the outline of "Java"
        Font font = new Font("Serif", Font.BOLD, 144);
        FontRenderContext frc = g2.getFontRenderContext();
        GlyphVector gv = font.createGlyphVector(frc, "Java");
        Shape glyph = gv.getOutline(100, 200);

        // Set the glyph outline as the clipping region
        g2.setClip(glyph);
        g2.setColor(Color.RED);

        // Draw 2000 random ellipses - only visible inside the letters
        for (int i = 0; i < 2000; i++) {
            Shape shape = new Ellipse2D.Double(
                    Math.random() * 500,
                    Math.random() * 400,
                    30, 20
            );
            g2.draw(shape);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Glyph Clipping - Random Ellipses");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new GlyphClippingExample());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

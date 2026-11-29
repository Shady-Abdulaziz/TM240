import javax.swing.*;
import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;

public class GlyphStripedTextExample extends JPanel {

    public GlyphStripedTextExample() {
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

        // Draw vertical red lines every 5 pixels
        for (int i = 0; i < this.getBounds().getWidth(); i += 5) {
            g2.drawLine(i, 0, i, (int) this.getBounds().getHeight());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Glyph Clipping - Striped Text");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new GlyphStripedTextExample());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

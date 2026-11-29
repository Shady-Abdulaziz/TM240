import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class TurtleTextureDemo extends JPanel {

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        Ellipse2D rA = new Ellipse2D.Double(200, 150, 30, 100);
        Ellipse2D lA = new Ellipse2D.Double(260, 150, 30, 100);
        Ellipse2D rL = new Ellipse2D.Double(200, 350, 30, 100);
        Ellipse2D lL = new Ellipse2D.Double(260, 350, 30, 100);
        Ellipse2D body = new Ellipse2D.Double(200, 200, 100, 200);

        BufferedImage im2 = null;
        try {
            im2 = ImageIO.read(new File("images/tissue.jpg"));
        } catch (IOException ee) {
            System.out.println("Could not load tissue.jpg - using fallback color");
        }

        if (im2 != null) {
            g2.setPaint(new TexturePaint(im2,
                    new Rectangle2D.Double(200, 200, 25, 25)));
        } else {
            g2.setPaint(new Color(200, 150, 100));
        }
        g2.fill(lA);
        g2.fill(rA);
        g2.fill(lL);
        g2.fill(rL);

        BufferedImage im = null;
        try {
            im = ImageIO.read(new File("images/turtle.jpg"));
        } catch (IOException ee) {
            System.out.println("Could not load turtle.jpg - using fallback color");
        }

        if (im != null) {
            g2.setPaint(new TexturePaint(im,
                    new Rectangle2D.Double(200, 200, 100, 200)));
        } else {
            g2.setPaint(new Color(0, 150, 0));
        }

        // Apply transparency compositing (Page 31)
        g2.setComposite(AlphaComposite.getInstance(
                AlphaComposite.SRC_ATOP, 0.5f));
        g2.fill(body);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Turtle with Texture & Transparency");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.add(new TurtleTextureDemo());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

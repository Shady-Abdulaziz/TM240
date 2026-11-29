import javax.swing.*;
import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

public class VennDiagramDemo extends JPanel {

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int red = 255, green = 255, blue = 255;

        Shape rc = new Ellipse2D.Double(100, 113, 200, 200);
        Shape gc = new Ellipse2D.Double(50, 200, 200, 200);
        Shape bc = new Ellipse2D.Double(150, 200, 200, 200);

        Area ra = new Area(rc);
        Area ga = new Area(gc);
        Area ba = new Area(bc);

        Area rga = new Area(rc);
        rga.intersect(ga);

        Area gba = new Area(gc);
        gba.intersect(ba);

        Area bra = new Area(bc);
        bra.intersect(ra);

        Area rgba = new Area(ra);
        rgba.intersect(ba);

        // Subtract intersections from individual circles
        ra.subtract(rga);
        ra.subtract(bra);

        ga.subtract(rga);
        ga.subtract(gba);

        ba.subtract(bra);
        ba.subtract(gba);

        // Fill each region with appropriate color
        g2.setColor(new Color(red, 0, 0));
        g2.fill(ra);

        g2.setColor(new Color(0, green, 0));
        g2.fill(ga);

        g2.setColor(new Color(0, 0, blue));
        g2.fill(ba);

        g2.setColor(new Color(red, green, 0));
        g2.fill(rga);

        g2.setColor(new Color(0, green, blue));
        g2.fill(gba);

        g2.setColor(new Color(red, 0, blue));
        g2.fill(bra);

        g2.setColor(new Color(red, green, blue));
        g2.fill(rgba);

        // Draw the three circles outlines
        g2.setColor(Color.black);
        g2.draw(rc);
        g2.draw(gc);
        g2.draw(bc);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Venn Diagram - Overlapping Circles");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.add(new VennDiagramDemo());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

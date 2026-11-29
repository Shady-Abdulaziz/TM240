import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class Rain extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Rain frame = new Rain();
            frame.setTitle("Rain");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new RainPanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

class RainPanel extends JPanel implements Runnable {

    Point2D.Double[] pts = new Point2D.Double[1200];

    public RainPanel() {
        setPreferredSize(new Dimension(640, 480));
        setBackground(Color.gray);

        // تهيئة القطرات بمواقع عشوائية
        for (int i = 0; i < pts.length; i++) {
            pts[i] = new Point2D.Double(Math.random(), Math.random());
        }

        // بدء Thread الأنيميشن
        Thread thread = new Thread(this);
        thread.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.white);

        for (int i = 0; i < pts.length; i++) {
            int x = (int) (640 * pts[i].x);
            int y = (int) (480 * pts[i].y);
            int h = (int) (25 * Math.random());
            g.drawLine(x, y, x, y + h);
        }
    }

    @Override
    public void run() {
        while (true) {
            for (int i = 0; i < pts.length; i++) {
                double x = pts[i].getX();
                double y = pts[i].getY();

                // تأثير الجاذبية
                y += 0.1 * Math.random();

                // لو وصلت الأرض، ارجعها لفوق
                if (y > 1) {
                    y = 0.3 * Math.random();
                    x = Math.random();
                }
                pts[i].setLocation(x, y);
            }

            repaint();

            try {
                Thread.sleep(100);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }
}

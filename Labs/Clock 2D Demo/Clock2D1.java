import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.Calendar;
import javax.swing.*;

public class Clock2D1 extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Clock2D1 frame = new Clock2D1();
            frame.setTitle("Clock");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new ClockPanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

class ClockPanel extends JPanel implements ActionListener {

    // تحويلات الدوران للعقارب
    AffineTransform rotH = new AffineTransform();
    AffineTransform rotM = new AffineTransform();
    AffineTransform rotS = new AffineTransform();

    public ClockPanel() {
        setPreferredSize(new Dimension(640, 480));
        setBackground(Color.white);

        // Timer بيضرب كل 500 مللي ثانية
        Timer timer = new Timer(500, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // تحسين جودة الرسم
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // نقل نقطة الأصل لمركز الشاشة
        g2.translate(320, 240);

        // ===== رسم الخلفية =====
        Paint paint = new GradientPaint(-150, 150, Color.white,
                150, 150, Color.gray);
        g2.setPaint(paint);
        g2.fillOval(-190, -190, 380, 380);

        g2.setColor(Color.gray);
        g2.drawString("Java 2D", -20, 80);

        Stroke stroke = new BasicStroke(3);
        g2.setStroke(stroke);
        g2.drawOval(-190, -190, 380, 380);

        // رسم العلامات (12 علامة)
        for (int i = 0; i < 12; i++) {
            g2.rotate(2 * Math.PI / 12);
            g2.fill3DRect(-3, -180, 6, 30, true);
        }

        // ===== رسم العقارب =====
        Shape hour   = new Line2D.Double(0, 0, 0, -80);
        Shape minute = new Line2D.Double(0, 0, 0, -120);
        Shape second = new Line2D.Double(0, 0, 0, -120);

        hour   = rotH.createTransformedShape(hour);
        minute = rotM.createTransformedShape(minute);
        second = rotS.createTransformedShape(second);

        g2.setColor(Color.black);
        g2.setStroke(new BasicStroke(5, BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND));
        g2.draw(hour);
        g2.draw(minute);

        g2.setStroke(new BasicStroke(2));
        g2.draw(second);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int hour = Calendar.getInstance().get(Calendar.HOUR);
        int min  = Calendar.getInstance().get(Calendar.MINUTE);
        int sec  = Calendar.getInstance().get(Calendar.SECOND);

        // زاوية عقرب الساعات (مع مراعاة الدقائق لحركة أنعم)
        rotH.setToRotation(Math.PI * (hour + min / 60.0) / 6.0);

        // زاوية عقرب الدقائق
        rotM.setToRotation(Math.PI * min / 30.0);

        // زاوية عقرب الثواني
        rotS.setToRotation(Math.PI * sec / 30.0);

        repaint();
    }
}

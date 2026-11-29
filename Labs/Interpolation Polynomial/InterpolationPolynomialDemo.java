import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;

public class InterpolationPolynomialDemo extends JPanel {

    private static final double[] PX = {0, 1, 2, 3, 4, 5};
    private static final double[] PY = {0, 0, 0, 0, 1, 0};

    public InterpolationPolynomialDemo() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(700, 500));
    }

    private double lagrange(double t) {
        double sum = 0;
        int n = PX.length;
        for (int i = 0; i < n; i++) {
            double term = PY[i];
            for (int j = 0; j < n; j++) {
                if (j != i) {
                    term *= (t - PX[j]) / (PX[i] - PX[j]);
                }
            }
            sum += term;
        }
        return sum;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int padX = 60, padY = 50;
        int W = getWidth(), H = getHeight();

        g2.setColor(Color.GRAY);
        g2.drawLine(padX, H / 2, W - padX, H / 2);
        g2.drawLine(padX, padY, padX, H - padY);

        g2.setColor(Color.BLACK);
        for (int i = 0; i <= 5; i++) {
            int sx = (int) (padX + i * (W - 2 * padX) / 5.0);
            g2.drawLine(sx, H / 2 - 4, sx, H / 2 + 4);
            g2.drawString(String.valueOf(i), sx - 4, H / 2 + 18);
        }

        Path2D curve = new Path2D.Double();
        boolean first = true;
        for (double t = 0; t <= 5.0; t += 0.005) {
            double y = lagrange(t);
            int sx = (int) (padX + t * (W - 2 * padX) / 5.0);
            int sy = (int) (H / 2 - y * (H / 2 - padY) / 1.5);
            if (first) { curve.moveTo(sx, sy); first = false; }
            else       { curve.lineTo(sx, sy); }
        }
        g2.setColor(new Color(30, 30, 30));
        g2.setStroke(new BasicStroke(2f));
        g2.draw(curve);

        g2.setColor(Color.RED);
        g2.setStroke(new BasicStroke(1.5f));
        for (int i = 0; i < 5; i++) {
            int x1 = (int) (padX + PX[i] * (W - 2 * padX) / 5.0);
            int y1 = (int) (H / 2 - PY[i] * (H / 2 - padY) / 1.5);
            int x2 = (int) (padX + PX[i + 1] * (W - 2 * padX) / 5.0);
            int y2 = (int) (H / 2 - PY[i + 1] * (H / 2 - padY) / 1.5);
            g2.drawLine(x1, y1, x2, y2);
        }
        for (int i = 0; i < PX.length; i++) {
            int sx = (int) (padX + PX[i] * (W - 2 * padX) / 5.0);
            int sy = (int) (H / 2 - PY[i] * (H / 2 - padY) / 1.5);
            g2.fillOval(sx - 4, sy - 4, 8, 8);
        }

        g2.setColor(Color.BLACK);
        g2.drawString("Degree-5 interpolation polynomial (Runge phenomenon)", 60, 25);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Week 10 – Why Reject Interpolating Polynomials");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new InterpolationPolynomialDemo());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;

/**
 * Pages 10, 11, 20, 21 – Full Mandelbrot Fractal Renderer
 * Constructs a BufferedImage, uses WritableRaster.setPixel to write each pixel.
 */
public class MandelbrotFull extends JPanel {

    private static final int WIDTH  = 600;
    private static final int HEIGHT = 600;
    private static final int MAX_ITER = 512;

    private final BufferedImage image;

    public MandelbrotFull() {
        image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        WritableRaster raster = image.getRaster();

        int[] rgb = new int[3];
        double xmin = -2.0, ymin = -2.0;
        double xscale = 4.0 / WIDTH;
        double yscale = 4.0 / HEIGHT;

        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                double cx = xmin + x * xscale;
                double cy = ymin + y * yscale;

                int count = iterCount(cx, cy);

                // Spectral resolution: 9 bits → RGB (see Page 21)
                rgb[0] = (count & 0x07) << 5;
                rgb[1] = ((count >> 3) & 0x07) << 5;
                rgb[2] = ((count >> 6) & 0x07) << 5;

                raster.setPixel(x, y, rgb);    // Page 11
            }
        }
    }

    /** Standard Mandelbrot escape-time iterator. */
    private int iterCount(double Cr, double Ci) {
        double Zr = 0, Zi = 0;
        int i;
        for (i = 0; i < MAX_ITER; i++) {
            double temp = Zr * Zr - Zi * Zi + Cr;
            Zi = 2 * Zr * Zi + Ci;
            Zr = temp;
            if (Zr * Zr + Zi * Zi >= 4) break;
        }
        return i;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(image, 0, 0, this);       // Page 20
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(WIDTH, HEIGHT);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Mandelbrot set");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new MandelbrotFull());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

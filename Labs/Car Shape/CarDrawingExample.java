import javax.swing.*;
import java.awt.*;
import java.awt.geom.GeneralPath;

public class CarDrawingExample extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        // Enable anti-aliasing for smoother shapes
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Set a blue color for the car body
        g2.setColor(new Color(0, 100, 200));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.setColor(Color.WHITE);

        // Translate to position the car
        g2.translate(100, 150);

        // Draw the car
        drawCar(g2);

        // Draw details (windows, wheels, etc.)
        drawCarDetails(g2);

        // Draw a road under the car
        drawRoad(g2);

        // Add title
        g2.setColor(Color.YELLOW);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        g2.drawString("Java 2D Car Drawing using GeneralPath", -80, -100);
    }

    private void drawCar(Graphics2D g2) {
        // Create the car body using GeneralPath
        GeneralPath car = new GeneralPath();

        // Start at the bottom-left corner of the car
        car.moveTo(60, 120);
        car.lineTo(80, 120);

        // Front wheel arch (quadratic curve)
        car.quadTo(90, 140, 100, 120);

        // Bottom of the car
        car.lineTo(160, 120);

        // Rear wheel arch (quadratic curve)
        car.quadTo(170, 140, 180, 120);
        car.lineTo(200, 120);

        // Rear window and roof (cubic Bézier curve)
        car.curveTo(195, 100, 200, 80, 160, 80);

        // Windshield and front
        car.lineTo(110, 80);
        car.lineTo(90, 100);
        car.lineTo(60, 100);

        // Close the path to complete the shape
        car.closePath();

        // Fill the car with a color
        g2.setColor(new Color(220, 50, 50)); // Red color
        g2.fill(car);

        // Draw the outline
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2.0f));
        g2.draw(car);
    }

    private void drawCarDetails(Graphics2D g2) {
        // Draw wheels
        g2.setColor(Color.BLACK);
        g2.fillOval(85, 115, 30, 30);  // Front wheel
        g2.fillOval(155, 115, 30, 30); // Rear wheel

        g2.setColor(Color.LIGHT_GRAY);
        g2.fillOval(90, 120, 20, 20);  // Front wheel hub
        g2.fillOval(160, 120, 20, 20); // Rear wheel hub

        // Draw windows
        g2.setColor(new Color(100, 150, 255, 200)); // Semi-transparent blue
        Polygon frontWindow = new Polygon();
        frontWindow.addPoint(105, 85);
        frontWindow.addPoint(125, 85);
        frontWindow.addPoint(115, 100);
        g2.fillPolygon(frontWindow);

        Polygon rearWindow = new Polygon();
        rearWindow.addPoint(125, 85);
        rearWindow.addPoint(155, 85);
        rearWindow.addPoint(150, 100);
        g2.fillPolygon(rearWindow);

        // Draw window frames
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawPolygon(frontWindow);
        g2.drawPolygon(rearWindow);

        // Draw headlights
        g2.setColor(Color.YELLOW);
        g2.fillOval(65, 105, 10, 8);  // Left headlight
        g2.fillOval(195, 105, 10, 8); // Right headlight

        // Draw taillights
        g2.setColor(Color.RED);
        g2.fillOval(65, 110, 8, 6);   // Left taillight
        g2.fillOval(195, 110, 8, 6);  // Right taillight

        // Draw door line
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1.0f, BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_BEVEL, 0,
                new float[]{5, 5}, 0)); // Dashed line
        g2.drawLine(130, 120, 130, 100);

        // Draw door handle
        g2.setStroke(new BasicStroke(2.0f));
        g2.drawLine(135, 110, 140, 110);

        // Draw grille
        g2.setColor(Color.DARK_GRAY);
        for (int i = 0; i < 5; i++) {
            g2.drawLine(75 + i*4, 115, 75 + i*4, 110);
        }
    }

    private void drawRoad(Graphics2D g2) {
        // Reset transformation for road
        g2.translate(-100, -150);

        // Draw road surface
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(0, 300, getWidth(), 100);

        // Draw road markings (dashed line in center)
        g2.setColor(Color.YELLOW);
        g2.setStroke(new BasicStroke(4.0f));
        for (int i = 0; i < getWidth(); i += 40) {
            g2.drawLine(i, 350, i + 20, 350);
        }

        // Draw roadside
        g2.setColor(Color.GREEN);
        g2.fillRect(0, 270, getWidth(), 30);
        g2.fillRect(0, 400, getWidth(), getHeight() - 400);

        // Restore transformation
        g2.translate(100, 150);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Java 2D Car Drawing");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 500);

            CarDrawingExample panel = new CarDrawingExample();
            panel.setBackground(new Color(135, 206, 235)); // Sky blue

            frame.add(panel);
            frame.setVisible(true);
        });
    }
}

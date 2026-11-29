import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MovingCar extends JApplet {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Moving Car Animation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        MovingCar applet = new MovingCar();
        applet.init();
        frame.getContentPane().add(applet);

        frame.pack();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }

    @Override
    public void init() {
        CarPanel panel = new CarPanel();
        getContentPane().add(panel);
    }
}

class CarPanel extends JPanel implements ActionListener {
    private int carX = 0;
    private Timer timer;

    // Car dimensions
    private final int CAR_WIDTH = 100;
    private final int CAR_HEIGHT = 40;
    private final int WHEEL_SIZE = 20;
    private final int GROUND_Y = 130;

    public CarPanel() {
        setPreferredSize(new Dimension(800, 200));
        setBackground(Color.LIGHT_GRAY);

        // Create timer that fires every 50 milliseconds (20 fps)
        timer = new Timer(50, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the car body (rectangle)
        g.setColor(Color.BLUE);
        g.fillRect(carX, GROUND_Y, CAR_WIDTH, CAR_HEIGHT);

        // Draw car roof/windshield (optional)
        g.setColor(Color.CYAN);
        g.fillRect(carX + 30, GROUND_Y - 20, 40, 20);

        // Draw wheels
        g.setColor(Color.BLACK);
        g.fillOval(carX + 15, GROUND_Y + CAR_HEIGHT - 15, WHEEL_SIZE, WHEEL_SIZE);
        g.fillOval(carX + CAR_WIDTH - 35, GROUND_Y + CAR_HEIGHT - 15, WHEEL_SIZE, WHEEL_SIZE);

        // Draw wheel hubs (silver centers)
        g.setColor(Color.GRAY);
        g.fillOval(carX + 20, GROUND_Y + CAR_HEIGHT - 10, 10, 10);
        g.fillOval(carX + CAR_WIDTH - 30, GROUND_Y + CAR_HEIGHT - 10, 10, 10);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Move car to the right
        carX += 5;

        // When car completely leaves the right side, bring it back from the left
        if (carX > getWidth()) {
            carX = -CAR_WIDTH;
        }

        // Request redraw
        repaint();
    }
}
import javax.swing.*;
import java.awt.*;

// This class can run as both an Applet and a standalone application
public class BouncingBall extends JApplet {

    // Main method - entry point for standalone application
    public static void main(String[] args) {
        // Create a window (JFrame)
        JFrame frame = new JFrame("Bouncing Ball Animation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);  // Optional: prevent resizing

        // Create our applet and add it to the frame
        BouncingBall applet = new BouncingBall();
        applet.init();
        frame.getContentPane().add(applet);

        // Size the window and show it
        frame.pack();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);  // Center on screen
    }

    // Called when the applet is initialized
    @Override
    public void init() {
        BallPanel panel = new BallPanel();
        getContentPane().add(panel);
    }
}

// The panel that contains the animation
class BallPanel extends JPanel implements Runnable {
    // Ball properties
    private int x, y;           // Current position
    private int dx = 3, dy = 2; // Velocity (pixels per frame)
    private final int DIAMETER = 30;
    private Thread animationThread;
    private boolean running = true;

    public BallPanel() {
        setPreferredSize(new Dimension(600, 400));
        setBackground(Color.WHITE);

        // Start ball in the center
        x = (600 - DIAMETER) / 2;
        y = (400 - DIAMETER) / 2;

        // Create and start the animation thread
        animationThread = new Thread(this);
        animationThread.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);  // Always call this first!

        // Draw the ball
        g.setColor(Color.RED);
        g.fillOval(x, y, DIAMETER, DIAMETER);

        // Optional: draw a border around the ball
        g.setColor(Color.BLACK);
        g.drawOval(x, y, DIAMETER, DIAMETER);
    }

    @Override
    public void run() {
        while (running) {
            // Update position
            x += dx;
            y += dy;

            // Collision detection with walls
            // Left wall
            if (x <= 0) {
                x = 0;
                dx = -dx;
            }
            // Right wall
            if (x >= getWidth() - DIAMETER) {
                x = getWidth() - DIAMETER;
                dx = -dx;
            }
            // Top wall
            if (y <= 0) {
                y = 0;
                dy = -dy;
            }
            // Bottom wall
            if (y >= getHeight() - DIAMETER) {
                y = getHeight() - DIAMETER;
                dy = -dy;
            }

            // Request the panel to repaint
            repaint();

            // Sleep to control frame rate (~60 fps)
            try {
                Thread.sleep(16);  // 1000ms / 60fps ≈ 16.67ms
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Optional: method to stop the animation cleanly
    public void stopAnimation() {
        running = false;
        if (animationThread != null) {
            animationThread.interrupt();
        }
    }
}

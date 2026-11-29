import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;

public class DrawLine extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw a diagonal line
        g.drawLine(50, 50, 300, 300);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Draw Line Example");

        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new DrawLine());
        frame.setVisible(true);
    }
}

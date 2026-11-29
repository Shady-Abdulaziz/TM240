// PrintGraphics.java - Complete Printing Example
import java.awt.*;
import java.awt.event.*;
import java.awt.print.*;
import javax.swing.*;

public class PrintGraphics extends JFrame implements ActionListener {
    private PrinterJob printerJob;
    private PrintPanel painter;

    public static void main(String[] args) {
        JFrame frame = new PrintGraphics();
        frame.setTitle("Printing Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public PrintGraphics() {
        Container cp = this.getContentPane();
        cp.setLayout(new BorderLayout());

        JButton button = new JButton("Print");
        cp.add(button, BorderLayout.SOUTH);
        button.addActionListener(this);

        painter = new PrintPanel();
        cp.add(painter, BorderLayout.CENTER);

        printerJob = PrinterJob.getPrinterJob();
        printerJob.setPrintable(painter);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (printerJob.printDialog()) {
            try {
                printerJob.print();
            } catch (PrinterException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                        "Printing failed: " + ex.getMessage(),
                        "Print Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

class PrintPanel extends JPanel implements Printable {
    private static final int PANEL_WIDTH = 800;
    private static final int PANEL_HEIGHT = 400;

    public PrintPanel() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.BLUE);
        g2.setFont(new Font("Serif", Font.BOLD, 24));
        g2.drawString("Welcome to Java Printing!", 50, 80);

        g2.setColor(Color.RED);
        g2.drawRect(50, 120, 200, 150);

        g2.setColor(new Color(0, 150, 0));
        g2.fillOval(300, 120, 150, 150);

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(3));
        g2.drawLine(500, 120, 700, 270);

        g2.setFont(new Font("SansSerif", Font.PLAIN, 16));
        g2.drawString("This is a printable graphics example.", 50, 320);
        g2.drawString("Multi-page support is demonstrated below.", 50, 350);
    }

    @Override
    public int print(Graphics g, PageFormat pageFormat, int pageIndex) {
        Graphics2D g2 = (Graphics2D) g;
        g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());

        switch (pageIndex) {
            case 0:
                draw(g);
                break;
            case 1:
                g2.translate(-(int) pageFormat.getImageableWidth(), 0);
                draw(g);
                break;
            default:
                return NO_SUCH_PAGE;
        }
        return PAGE_EXISTS;
    }
}
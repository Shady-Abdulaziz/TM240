import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;

public class PrintGraphics extends JFrame implements ActionListener {

    private final PrinterJob pj;
    private final PrintPanel painter;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PrintGraphics frame = new PrintGraphics();
            frame.setTitle("Printing Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    public PrintGraphics() {
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());

        // Bottom "Print" button
        JButton button = new JButton("Print");
        button.addActionListener(this);
        cp.add(button, BorderLayout.SOUTH);

        // Central painter panel
        painter = new PrintPanel();
        cp.add(painter, BorderLayout.CENTER);

        // Prepare the PrinterJob
        pj = PrinterJob.getPrinterJob();
        pj.setPrintable(painter);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Show the standard print dialog
        if (pj.printDialog()) {
            try {
                pj.print();               // actually send to printer
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(this,
                        "Printing failed: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ============================================================
    // Printable panel: draws on screen AND prepares pages for print
    // ============================================================
    static class PrintPanel extends JPanel implements Printable {

        public PrintPanel() {
            setPreferredSize(new Dimension(800, 400));
            setBackground(Color.WHITE);
        }

        // ---- Printable interface ----
        @Override
        public int print(Graphics g, PageFormat pf, int pageIndex) {
            switch (pageIndex) {
                case 0:
                    draw(g);
                    break;
                case 1:
                    // shift graphics left by one page width to simulate page 2
                    g.translate(-(int) pf.getImageableWidth(), 0);
                    draw(g);
                    break;
                default:
                    return NO_SUCH_PAGE;
            }
            return PAGE_EXISTS;
        }

        // ---- On-screen drawing ----
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        // ---- Shared drawing routine (used by screen AND printer) ----
        private void draw(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setFont(new Font("Serif", Font.BOLD, 144));
            g2.setColor(Color.BLACK);
            g2.drawString("Welcome to TM240!", 200, 300);
        }
    }
}

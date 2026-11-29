import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Life extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Life frame = new Life();
            frame.setTitle("Game of Life");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new LifePanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    // ============================================================
    // Inner panel class that draws the grid and runs the animation
    // ============================================================
    static class LifePanel extends JPanel implements ActionListener {

        private final int n = 40;           // grid size: n x n cells
        private final int c = 16;           // cell size in pixels
        private boolean[][] cells1;         // current generation
        private boolean[][] cells2;         // next generation
        private final Timer timer;

        public LifePanel() {
            setPreferredSize(new Dimension(n * c, n * c));
            setBackground(Color.WHITE);

            cells1 = new boolean[n][n];
            cells2 = new boolean[n][n];

            // Random initial state: ~15% alive
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    cells1[i][j] = Math.random() < 0.15;
                    cells2[i][j] = false;
                }
            }

            timer = new Timer(200, this);  // 200 ms -> smooth animation
            timer.start();
        }

        // Called every 200 ms by the Timer -> triggers animation
        @Override
        public void actionPerformed(ActionEvent e) {
            updateCells();
            repaint();
        }

        // Apply the 3 Game-of-Life rules
        private void updateCells() {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    int nb = neighbors(cells1, i, j);

                    if (cells1[i][j]) {
                        // Survival: live cell stays alive with 2 or 3 neighbors
                        cells2[i][j] = (nb == 2 || nb == 3);
                    } else {
                        // Birth: dead cell becomes alive with exactly 3 neighbors
                        cells2[i][j] = (nb == 3);
                    }
                }
            }
            // Swap references (double-buffering)
            boolean[][] temp = cells1;
            cells1 = cells2;
            cells2 = temp;
        }

        // Count the 8 live neighbors (with boundary checks)
        private int neighbors(boolean[][] cells, int x, int y) {
            int x1 = Math.max(0, x - 1);
            int x2 = Math.min(n - 1, x + 1);
            int y1 = Math.max(0, y - 1);
            int y2 = Math.min(n - 1, y + 1);

            int count = 0;
            for (int i = x1; i <= x2; i++) {
                for (int j = y1; j <= y2; j++) {
                    if (cells[i][j]) count++;
                }
            }
            if (cells[x][y]) count--;  // don't count the cell itself
            return count;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // 1) Draw the background grid
            g2.setColor(Color.LIGHT_GRAY);
            int p = 0;
            int len = c * n;
            for (int i = 0; i <= n; i++) {
                g2.drawLine(0, p, len, p);   // horizontal
                g2.drawLine(p, 0, p, len);   // vertical
                p += c;
            }

            // 2) Draw live cells as black ovals
            g2.setColor(Color.BLACK);
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (cells1[i][j]) {
                        g2.fillOval(i * c, j * c, c, c);
                    }
                }
            }
        }
    }
}

// Life.java - Conway's Game of Life with Timer Animation
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Life extends JApplet {
    public static void main(String s[]) {
        JFrame frame = new JFrame("Conway's Game of Life");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Life applet = new Life();
        applet.init();
        frame.getContentPane().add(applet);
        frame.pack();
        frame.setVisible(true);
    }

    public void init() {
        JPanel panel = new LifePanel();
        getContentPane().add(panel);
    }
}

class LifePanel extends JPanel implements ActionListener {
    private static final int GRID_SIZE = 30;      // 30x30 grid
    private static final int CELL_SIZE = 16;      // pixels per cell
    private boolean[][] currentGeneration;
    private boolean[][] nextGeneration;
    private Timer timer;

    public LifePanel() {
        setPreferredSize(new Dimension(GRID_SIZE * CELL_SIZE, GRID_SIZE * CELL_SIZE));
        setBackground(Color.WHITE);

        currentGeneration = new boolean[GRID_SIZE][GRID_SIZE];
        nextGeneration = new boolean[GRID_SIZE][GRID_SIZE];

        // Random initialization: 10% of cells start alive
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                currentGeneration[i][j] = Math.random() < 0.1;
                nextGeneration[i][j] = false;
            }
        }

        // Timer fires every 500 milliseconds
        timer = new Timer(500, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Draw grid lines
        g2.setColor(Color.LIGHT_GRAY);
        int p = 0;
        int len = CELL_SIZE * GRID_SIZE;
        for (int i = 0; i <= GRID_SIZE; i++) {
            g2.drawLine(0, p, len, p);
            g2.drawLine(p, 0, p, len);
            p += CELL_SIZE;
        }

        // Draw live cells
        g2.setColor(Color.BLACK);
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                if (currentGeneration[i][j]) {
                    int x = i * CELL_SIZE;
                    int y = j * CELL_SIZE;
                    g2.fillOval(x, y, CELL_SIZE, CELL_SIZE);
                }
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Compute next generation
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                int neighbors = countNeighbors(currentGeneration, i, j);
                if (neighbors == 3) {
                    nextGeneration[i][j] = true;
                } else if (neighbors < 2 || neighbors > 3) {
                    nextGeneration[i][j] = false;
                } else {
                    nextGeneration[i][j] = currentGeneration[i][j];
                }
            }
        }

        // Swap generations
        boolean[][] temp = currentGeneration;
        currentGeneration = nextGeneration;
        nextGeneration = temp;

        repaint();
    }

    private int countNeighbors(boolean[][] cells, int x, int y) {
        int x1 = (x > 0) ? x - 1 : x;
        int x2 = (x < GRID_SIZE - 1) ? x + 1 : x;
        int y1 = (y > 0) ? y - 1 : y;
        int y2 = (y < GRID_SIZE - 1) ? y + 1 : y;

        int count = 0;
        for (int i = x1; i <= x2; i++) {
            for (int j = y1; j <= y2; j++) {
                if (cells[i][j]) count++;
            }
        }
        if (cells[x][y]) count--;
        return count;
    }
}

// ImprovedLife.java - Game of Life with Pause/Reset buttons
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ImprovedLife extends JFrame {
    public static void main(String[] args) {
        JFrame frame = new ImprovedLife();
        frame.setTitle("Game of Life - With Controls");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 550);
        frame.setVisible(true);
    }

    public ImprovedLife() {
        LifePanelWithControls panel = new LifePanelWithControls();
        add(panel);
        pack();
    }
}

class LifePanelWithControls extends JPanel {
    private static final int GRID_SIZE = 30;
    private static final int CELL_SIZE = 16;
    private boolean[][] currentGeneration;
    private boolean[][] nextGeneration;
    private Timer timer;
    private JButton toggleButton;
    private JPanel gridPanel;
    private boolean running = true;

    public LifePanelWithControls() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Drawing panel
        gridPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawGrid(g);
            }
        };
        gridPanel.setPreferredSize(new Dimension(GRID_SIZE * CELL_SIZE, GRID_SIZE * CELL_SIZE));
        add(gridPanel, BorderLayout.CENTER);

        // Control panel
        JPanel controlPanel = new JPanel();
        toggleButton = new JButton("Pause");
        toggleButton.addActionListener(e -> {
            if (running) {
                timer.stop();
                running = false;
                toggleButton.setText("Start");
            } else {
                timer.start();
                running = true;
                toggleButton.setText("Pause");
            }
        });

        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> {
            randomize();
            gridPanel.repaint();
        });

        controlPanel.add(toggleButton);
        controlPanel.add(resetButton);
        add(controlPanel, BorderLayout.SOUTH);

        // Initialize grid
        currentGeneration = new boolean[GRID_SIZE][GRID_SIZE];
        nextGeneration = new boolean[GRID_SIZE][GRID_SIZE];
        randomize();

        timer = new Timer(200, e -> {
            updateGeneration();
            gridPanel.repaint();
        });
        timer.start();
    }

    private void randomize() {
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                currentGeneration[i][j] = Math.random() < 0.15;
            }
        }
    }

    private void drawGrid(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.LIGHT_GRAY);
        int p = 0;
        int len = CELL_SIZE * GRID_SIZE;
        for (int i = 0; i <= GRID_SIZE; i++) {
            g2.drawLine(0, p, len, p);
            g2.drawLine(p, 0, p, len);
            p += CELL_SIZE;
        }

        g2.setColor(Color.BLACK);
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                if (currentGeneration[i][j]) {
                    g2.fillOval(i * CELL_SIZE, j * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                }
            }
        }
    }

    private void updateGeneration() {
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
        boolean[][] temp = currentGeneration;
        currentGeneration = nextGeneration;
        nextGeneration = temp;
    }

    private int countNeighbors(boolean[][] cells, int x, int y) {
        int x1 = Math.max(0, x - 1);
        int x2 = Math.min(GRID_SIZE - 1, x + 1);
        int y1 = Math.max(0, y - 1);
        int y2 = Math.min(GRID_SIZE - 1, y + 1);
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
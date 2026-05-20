
import java.awt.*;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class DrawPanel extends JPanel implements MouseListener {

    BrickLayout layout;
    Timer timer;


    public DrawPanel() {
        layout = new BrickLayout("src/bricks");

        timer = new Timer(75, e -> {
            layout.update();
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        int[][] grid = layout.getGrid();
        int fallingRow = layout.getCurrentRow();
        int fallingIndex = layout.currentBrickIndex;
        Brick falling = layout.getCurrentBrick();

        int x = 10;
        int y = 10;

        for (int r = 0; r < 30; r++) {
            for (int c = 0; c < 40; c++) {

                g2.setColor(Color.BLACK);
                g2.drawRect(x, y, 20, 20);

                if (grid[r][c] == 1) {
                    g2.setColor(Color.RED);
                    g2.fillRect(x, y, 20, 20);
                    g2.setColor(Color.BLACK);
                    g2.drawRect(x, y, 20, 20);
                }

                if (falling != null && r == fallingRow
                        && c >= falling.getStart() && c <= falling.getEnd()) {
                    g2.setColor(Color.RED);
                    g2.fillRect(x, y, 20, 20);
                    g2.setColor(Color.BLACK);
                    g2.drawRect(x, y, 20, 20);
                }

                x += 24;
            }
            x = 10;
            y += 24;
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
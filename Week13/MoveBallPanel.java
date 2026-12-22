package programminglaboratory1_week13;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MoveBallPanel extends JPanel implements ActionListener {

    private int ballX;
    private int ballY;
    private int targetX;
    private int targetY;
    private final int radius = 20;
    private final int step = 4;
    private boolean initialized = false;
    private final Timer timer;

    public MoveBallPanel() {
        setBackground(Color.WHITE);
        timer = new Timer(15, this);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                targetX = e.getX();
                targetY = e.getY();
                if (!timer.isRunning()) {
                    timer.start();
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!initialized && getWidth() > 0 && getHeight() > 0) {
            ballX = getWidth() / 2;
            ballY = getHeight() / 2;
            targetX = ballX;
            targetY = ballY;
            initialized = true;
        }

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(Color.BLACK);
        g2d.fillOval(ballX - radius, ballY - radius, radius * 2, radius * 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int dx = targetX - ballX;
        int dy = targetY - ballY;

        if (dx != 0) {
            if (Math.abs(dx) < step) {
                ballX = targetX;
            } else {
                ballX += (dx > 0) ? step : -step;
            }
        }

        if (dy != 0) {
            if (Math.abs(dy) < step) {
                ballY = targetY;
            } else {
                ballY += (dy > 0) ? step : -step;
            }
        }

        if (ballX == targetX && ballY == targetY) {
            timer.stop();
        }

        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Move a Ball to the Clicked Point");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 400);
            frame.add(new MoveBallPanel());
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
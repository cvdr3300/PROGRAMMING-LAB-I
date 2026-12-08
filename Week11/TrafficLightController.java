package programminglaboratory1_week11;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TrafficLightController extends JFrame {

    public TrafficLightController() {
        setTitle("Traffic Light Controller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel statusLabel = new JLabel("RED - 10 s", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        add(statusLabel, BorderLayout.NORTH);

        TrafficLightPanel lightPanel = new TrafficLightPanel(statusLabel);
        add(lightPanel, BorderLayout.CENTER);

        JButton restartButton = new JButton("Restart");
        restartButton.setFont(new Font("Arial", Font.BOLD, 14));
        restartButton.addActionListener(e -> lightPanel.restart());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        buttonPanel.add(restartButton);
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    static class TrafficLightPanel extends JPanel {

        private enum LightState {
            RED("RED", 10),
            YELLOW("YELLOW", 3),
            GREEN("GREEN", 7);

            final String name;
            final int duration;

            LightState(String name, int duration) {
                this.name = name;
                this.duration = duration;
            }
        }

        private LightState currentState;
        private int secondsElapsed;
        private final Timer timer;
        private final JLabel statusLabel;

        public TrafficLightPanel(JLabel statusLabel) {
            this.statusLabel = statusLabel;
            setPreferredSize(new Dimension(240, 340));
            setBackground(new Color(235, 235, 235));

            currentState = LightState.RED;
            secondsElapsed = 0;
            updateStatusText();

            timer = new Timer(1000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    secondsElapsed++;
                    updateLightState();
                    updateStatusText();
                }
            });
            timer.start();
        }

        private void updateLightState() {
            if (secondsElapsed >= currentState.duration) {
                secondsElapsed = 0;
                switch (currentState) {
                    case RED:
                        currentState = LightState.YELLOW;
                        break;
                    case YELLOW:
                        currentState = LightState.GREEN;
                        break;
                    case GREEN:
                        currentState = LightState.RED;
                        break;
                }
                repaint();
            }
        }

        private void updateStatusText() {
            int remaining = currentState.duration - secondsElapsed;
            statusLabel.setText(currentState.name + " - " + remaining + " s");
        }

        public void restart() {
            currentState = LightState.RED;
            secondsElapsed = 0;
            updateStatusText();
            timer.restart();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int boxWidth = 110;
            int boxHeight = 300;
            int boxX = (getWidth() - boxWidth) / 2;
            int boxY = (getHeight() - boxHeight) / 2;

            g2d.setColor(new Color(45, 45, 45));
            g2d.fillRoundRect(boxX, boxY, boxWidth, boxHeight, 25, 25);

            int diameter = 70;
            int circleX = boxX + (boxWidth - diameter) / 2;
            int spacing = 22;

            Color dimRed = new Color(90, 20, 20);
            Color dimYellow = new Color(90, 90, 20);
            Color dimGreen = new Color(20, 80, 20);

            g2d.setColor(currentState == LightState.RED ? Color.RED : dimRed);
            g2d.fillOval(circleX, boxY + spacing, diameter, diameter);

            g2d.setColor(currentState == LightState.YELLOW ? Color.YELLOW : dimYellow);
            g2d.fillOval(circleX, boxY + spacing * 2 + diameter, diameter, diameter);

            g2d.setColor(currentState == LightState.GREEN ? Color.GREEN : dimGreen);
            g2d.fillOval(circleX, boxY + spacing * 3 + diameter * 2, diameter, diameter);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrafficLightController());
    }
}

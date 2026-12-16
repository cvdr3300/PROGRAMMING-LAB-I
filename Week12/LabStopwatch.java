package programminglaboratory1_week12;

import javax.swing.*;
import java.awt.*;

public class LabStopwatch extends JFrame {

    private JLabel timeLabel;
    private JTextArea recordedArea;
    private JButton startButton, stopButton, recordButton, restartButton;
    private Timer timer;

    private int elapsedSeconds = 0;
    private int recordCount = 0;

    public LabStopwatch() {
        setTitle("Lab Stopwatch");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        timeLabel = new JLabel("00:00", SwingConstants.CENTER);
        timeLabel.setFont(new Font("SansSerif", Font.BOLD, 56));
        timeLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(timeLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));

        startButton = new JButton("Start");
        stopButton = new JButton("Stop");
        recordButton = new JButton("Record");
        restartButton = new JButton("Restart");

        Font btnFont = new Font("SansSerif", Font.PLAIN, 16);
        startButton.setFont(btnFont);
        stopButton.setFont(btnFont);
        recordButton.setFont(btnFont);
        restartButton.setFont(btnFont);

        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(recordButton);
        buttonPanel.add(restartButton);

        recordedArea = new JTextArea();
        recordedArea.setEditable(false);
        recordedArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(recordedArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Recorded times"));

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));
        centerPanel.add(buttonPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        timer = new Timer(1000, e -> {
            elapsedSeconds++;
            timeLabel.setText(formatTime(elapsedSeconds));
        });

        startButton.addActionListener(e -> {
            if (!timer.isRunning()) {
                timer.start();
            }
        });

        stopButton.addActionListener(e -> {
            if (timer.isRunning()) {
                timer.stop();
            }
        });

        recordButton.addActionListener(e -> {
            recordCount++;
            recordedArea.append(recordCount + "  " + formatTime(elapsedSeconds) + "\n");
        });

        restartButton.addActionListener(e -> {
            timer.stop();
            elapsedSeconds = 0;
            recordCount = 0;
            timeLabel.setText("00:00");
            recordedArea.setText("");
            timer.start();
        });
    }

    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LabStopwatch().setVisible(true);
        });
    }
}

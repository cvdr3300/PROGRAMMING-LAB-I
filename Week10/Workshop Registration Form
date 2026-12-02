package programminglaboratory1_week10;


import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class programmingLaboratory1_Week10 extends JFrame {

    private JTextField nameField;
    private JComboBox<String> workshopCombo;
    private JRadioButton morningRadio;
    private JRadioButton afternoonRadio;
    private ButtonGroup sessionGroup;
    private JCheckBox kitCheckBox;
    private JLabel totalFeeLabel;
    private JLabel warningLabel;
    private JTextArea summaryArea;
    private JButton confirmButton;
    private JButton clearButton;

    public programmingLaboratory1_Week10() {
        setTitle("Workshop Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(680, 340);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 10));
        mainPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel headerLabel = new JLabel("Workshop registration");
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        mainPanel.add(headerLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(1, 3, 20, 0));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel nameTitle = new JLabel("Participant name");
        nameTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        nameTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        nameField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel workshopTitle = new JLabel("Workshop");
        workshopTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        workshopTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        String[] workshops = {"", "Robotics", "Design", "Coding"};
        workshopCombo = new JComboBox<>(workshops);
        workshopCombo.setSelectedIndex(0);
        workshopCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        workshopCombo.setAlignmentX(Component.LEFT_ALIGNMENT);

        workshopCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (index >= 0 && value != null) {
                    String item = value.toString();
                    switch (item) {
                        case "Robotics":
                            setText("Robotics · 150 TL");
                            break;
                        case "Design":
                            setText("Design · 100 TL");
                            break;
                        case "Coding":
                            setText("Coding · 120 TL");
                            break;
                        default:
                            setText("Select a workshop...");
                            break;
                    }
                }
                return this;
            }
        });

        leftPanel.add(nameTitle);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(nameField);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(workshopTitle);
        leftPanel.add(Box.createVerticalStrut(5));
        leftPanel.add(workshopCombo);

        JPanel middlePanel = new JPanel();
        middlePanel.setLayout(new BoxLayout(middlePanel, BoxLayout.Y_AXIS));

        JLabel sessionTitle = new JLabel("Session");
        sessionTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        sessionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        radioPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        morningRadio = new JRadioButton("Morning");
        afternoonRadio = new JRadioButton("Afternoon");
        sessionGroup = new ButtonGroup();
        sessionGroup.add(morningRadio);
        sessionGroup.add(afternoonRadio);
        radioPanel.add(morningRadio);
        radioPanel.add(Box.createHorizontalStrut(10));
        radioPanel.add(afternoonRadio);

        JLabel materialsTitle = new JLabel("Optional materials");
        materialsTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        materialsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        kitCheckBox = new JCheckBox("Materials kit (+30 TL)");
        kitCheckBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel feePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        feePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel feeTextLabel = new JLabel("Total fee    ");
        feeTextLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        totalFeeLabel = new JLabel("0 TL");
        totalFeeLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        feePanel.add(feeTextLabel);
        feePanel.add(totalFeeLabel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        confirmButton = new JButton("Confirm");
        clearButton = new JButton("Clear");
        buttonPanel.add(confirmButton);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(clearButton);

        middlePanel.add(sessionTitle);
        middlePanel.add(Box.createVerticalStrut(5));
        middlePanel.add(radioPanel);
        middlePanel.add(Box.createVerticalStrut(12));
        middlePanel.add(materialsTitle);
        middlePanel.add(Box.createVerticalStrut(3));
        middlePanel.add(kitCheckBox);
        middlePanel.add(Box.createVerticalStrut(15));
        middlePanel.add(feePanel);
        middlePanel.add(Box.createVerticalStrut(15));
        middlePanel.add(buttonPanel);

        JPanel rightPanel = new JPanel(new BorderLayout(0, 5));
        JLabel summaryTitle = new JLabel("Registration summary");
        summaryTitle.setFont(new Font("SansSerif", Font.BOLD, 12));

        summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        summaryArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                new EmptyBorder(8, 8, 8, 8)
        ));

        rightPanel.add(summaryTitle, BorderLayout.NORTH);
        rightPanel.add(summaryArea, BorderLayout.CENTER);

        centerPanel.add(leftPanel);
        centerPanel.add(middlePanel);
        centerPanel.add(rightPanel);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        warningLabel = new JLabel(" ");
        warningLabel.setForeground(Color.RED);
        warningLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        mainPanel.add(warningLabel, BorderLayout.SOUTH);

        add(mainPanel);

        workshopCombo.addActionListener(e -> updateTotalFee());
        kitCheckBox.addActionListener(e -> updateTotalFee());

        confirmButton.addActionListener(e -> confirmRegistration());

        clearButton.addActionListener(e -> clearForm());
    }

    private int calculateFee() {
        String selectedWorkshop = (String) workshopCombo.getSelectedItem();
        if (selectedWorkshop == null || selectedWorkshop.isEmpty()) {
            return 0; 
        }

        int baseFee = 0;
        switch (selectedWorkshop) {
            case "Robotics":
                baseFee = 150;
                break;
            case "Design":
                baseFee = 100;
                break;
            case "Coding":
                baseFee = 120;
                break;
        }

        if (kitCheckBox.isSelected()) {
            baseFee += 30;
        }
        return baseFee;
    }

    private void updateTotalFee() {
        int fee = calculateFee();
        totalFeeLabel.setText(fee + " TL");
    }

    private void confirmRegistration() {
        String name = nameField.getText().trim();
        String selectedWorkshop = (String) workshopCombo.getSelectedItem();
        boolean isSessionSelected = morningRadio.isSelected() || afternoonRadio.isSelected();

        if (name.isEmpty()) {
            warningLabel.setText("Enter participant name.");
            return;
        }
        if (selectedWorkshop == null || selectedWorkshop.isEmpty()) {
            warningLabel.setText("Select a workshop.");
            return;
        }
        if (!isSessionSelected) {
            warningLabel.setText("Select a session.");
            return;
        }

        warningLabel.setText(" ");
        String session = morningRadio.isSelected() ? "Morning" : "Afternoon";
        String kitChoice = kitCheckBox.isSelected() ? "Yes" : "No";
        int totalFee = calculateFee();

        String summaryText = "Name: " + name + "\n"
                + "Workshop: " + selectedWorkshop + "\n"
                + "Session: " + session + "\n"
                + "Materials kit: " + kitChoice + "\n"
                + "Total fee: " + totalFee + " TL";

        summaryArea.setText(summaryText);
    }

    private void clearForm() {
        nameField.setText("");
        workshopCombo.setSelectedIndex(0);
        sessionGroup.clearSelection();
        kitCheckBox.setSelected(false);
        warningLabel.setText(" ");
        summaryArea.setText("");
        totalFeeLabel.setText("0 TL");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new programmingLaboratory1_Week10().setVisible(true);
        });
    }
}

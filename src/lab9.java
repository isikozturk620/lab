import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class lab9 extends JFrame {

    private JTextField nameField;
    private JComboBox<String> workshopCombo;
    private JRadioButton morningRadio;
    private JRadioButton afternoonRadio;
    private ButtonGroup sessionGroup;
    private JCheckBox kitCheckBox;
    private JLabel feeLabel;
    private JLabel warningLabel;
    private JTextArea summaryArea;
    private JButton confirmButton;
    private JButton clearButton;

    public lab9() {
        setTitle("Workshop Registration Form");
        setSize(680, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel mainPanel = new JPanel(new GridLayout(1, 3, 15, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel nameTitle = new JLabel("Participant name");
        nameTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

        JLabel workshopTitle = new JLabel("Workshop");
        workshopTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        String[] workshops = {"Select a workshop...", "Robotics - 150 TL", "Design - 100 TL", "Coding - 120 TL"};
        workshopCombo = new JComboBox<>(workshops);
        workshopCombo.setSelectedIndex(0);
        workshopCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

        leftPanel.add(nameTitle);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        leftPanel.add(nameField);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        leftPanel.add(workshopTitle);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        leftPanel.add(workshopCombo);
        leftPanel.add(Box.createVerticalGlue());

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        JLabel sessionTitle = new JLabel("Session");
        sessionTitle.setFont(new Font("SansSerif", Font.BOLD, 12));

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        radioPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        morningRadio = new JRadioButton("Morning");
        afternoonRadio = new JRadioButton("Afternoon");
        sessionGroup = new ButtonGroup();
        sessionGroup.add(morningRadio);
        sessionGroup.add(afternoonRadio);
        radioPanel.add(morningRadio);
        radioPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        radioPanel.add(afternoonRadio);

        JLabel materialsTitle = new JLabel("Optional materials");
        materialsTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        kitCheckBox = new JCheckBox("Materials kit (+30 TL)");

        JPanel feePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        feePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        JLabel feeText = new JLabel("Total fee    ");
        feeText.setFont(new Font("SansSerif", Font.BOLD, 12));
        feeLabel = new JLabel("0 TL");
        feeLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        feePanel.add(feeText);
        feePanel.add(feeLabel);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        confirmButton = new JButton("Confirm");
        clearButton = new JButton("Clear");
        buttonPanel.add(confirmButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        buttonPanel.add(clearButton);

        centerPanel.add(sessionTitle);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        centerPanel.add(radioPanel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(materialsTitle);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        centerPanel.add(kitCheckBox);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        centerPanel.add(feePanel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        centerPanel.add(buttonPanel);
        centerPanel.add(Box.createVerticalGlue());

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));

        JLabel summaryTitle = new JLabel("Registration summary");
        summaryTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        summaryArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        rightPanel.add(summaryTitle);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        rightPanel.add(new JScrollPane(summaryArea));

        mainPanel.add(leftPanel);
        mainPanel.add(centerPanel);
        mainPanel.add(rightPanel);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 10, 15));
        warningLabel = new JLabel(" ");
        warningLabel.setForeground(Color.RED);
        bottomPanel.add(warningLabel);

        add(mainPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        ActionListener feeListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateTotalFee();
            }
        };

        workshopCombo.addActionListener(feeListener);
        kitCheckBox.addActionListener(feeListener);

        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmRegistration();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
    }

    private int calculateFee() {
        int index = workshopCombo.getSelectedIndex();
        if (index <= 0) {
            return 0;
        }
        int baseFee = 0;
        if (index == 1) {
            baseFee = 150;
        } else if (index == 2) {
            baseFee = 100;
        } else if (index == 3) {
            baseFee = 120;
        }
        if (kitCheckBox.isSelected()) {
            baseFee += 30;
        }
        return baseFee;
    }

    private void updateTotalFee() {
        int total = calculateFee();
        feeLabel.setText(total + " TL");
    }

    private void confirmRegistration() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            warningLabel.setText("Enter participant name.");
            return;
        }
        if (workshopCombo.getSelectedIndex() <= 0) {
            warningLabel.setText("Select a workshop.");
            return;
        }
        if (!morningRadio.isSelected() && !afternoonRadio.isSelected()) {
            warningLabel.setText("Select a session.");
            return;
        }

        warningLabel.setText(" ");

        String workshopName = "";
        int index = workshopCombo.getSelectedIndex();
        if (index == 1) {
            workshopName = "Robotics";
        } else if (index == 2) {
            workshopName = "Design";
        } else if (index == 3) {
            workshopName = "Coding";
        }

        String session = morningRadio.isSelected() ? "Morning" : "Afternoon";
        String kitChoice = kitCheckBox.isSelected() ? "Yes" : "No";
        int totalFee = calculateFee();

        String summary = "Name: " + name + "\n"
                + "Workshop: " + workshopName + "\n"
                + "Session: " + session + "\n"
                + "Materials kit: " + kitChoice + "\n"
                + "Total fee: " + totalFee + " TL";

        summaryArea.setText(summary);
    }

    private void clearForm() {
        nameField.setText("");
        workshopCombo.setSelectedIndex(0);
        sessionGroup.clearSelection();
        kitCheckBox.setSelected(false);
        warningLabel.setText(" ");
        summaryArea.setText("");
        feeLabel.setText("0 TL");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new lab9().setVisible(true);
            }
        });
    }
}
```[cite: 1]
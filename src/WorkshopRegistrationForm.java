import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class WorkshopRegistrationForm extends JFrame {

    private final JTextField nameField;
    private final JComboBox<String> workshopCombo;
    private final JRadioButton morningRadio;
    private final JRadioButton afternoonRadio;
    private final ButtonGroup sessionGroup;
    private final JCheckBox materialsCheckBox;
    private final JLabel totalFeeLabel;
    private final JLabel warningLabel;
    private final JTextArea summaryArea;
    private final JButton confirmButton;
    private final JButton clearButton;

    public WorkshopRegistrationForm() {
        setTitle("Workshop Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 420);
        setLocationRelativeTo(null);

        nameField = new JTextField(16);
        workshopCombo = new JComboBox<>(new String[]{"Select a workshop", "Robotics", "Design", "Coding"});
        morningRadio = new JRadioButton("Morning");
        afternoonRadio = new JRadioButton("Afternoon");
        sessionGroup = new ButtonGroup();
        sessionGroup.add(morningRadio);
        sessionGroup.add(afternoonRadio);
        materialsCheckBox = new JCheckBox("Materials kit (+30 TL)");
        totalFeeLabel = new JLabel("0 TL");
        totalFeeLabel.setFont(totalFeeLabel.getFont().deriveFont(Font.BOLD));
        warningLabel = new JLabel(" ");
        warningLabel.setForeground(new Color(180, 0, 0));

        summaryArea = new JTextArea(8, 24);
        summaryArea.setEditable(false);
        summaryArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        confirmButton = new JButton("Confirm");
        clearButton = new JButton("Clear");

        initLayout();
        attachListeners();
        updateFee();
    }

    private void initLayout() {
        JPanel rootPanel = new JPanel(new BorderLayout(16, 12));
        rootPanel.setBorder(new EmptyBorder(16, 16, 16, 16));

        JPanel mainContentPanel = new JPanel(new GridLayout(1, 2, 20, 0));

        JPanel leftPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.35;
        leftPanel.add(new JLabel("Participant name"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.65;
        leftPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.35;
        leftPanel.add(new JLabel("Workshop"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.65;
        leftPanel.add(workshopCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.35;
        leftPanel.add(new JLabel("Session"), gbc);

        JPanel sessionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        sessionPanel.add(morningRadio);
        sessionPanel.add(afternoonRadio);
        gbc.gridx = 1;
        gbc.weightx = 0.65;
        leftPanel.add(sessionPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.35;
        leftPanel.add(new JLabel("Optional materials"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.65;
        leftPanel.add(materialsCheckBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.35;
        leftPanel.add(new JLabel("Total fee"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.65;
        leftPanel.add(totalFeeLabel, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonPanel.add(confirmButton);
        buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        leftPanel.add(buttonPanel, gbc);

        gbc.gridy = 6;
        leftPanel.add(warningLabel, gbc);

        JPanel rightPanel = new JPanel(new BorderLayout(6, 6));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Registration summary"));
        rightPanel.add(new JScrollPane(summaryArea), BorderLayout.CENTER);

        mainContentPanel.add(leftPanel);
        mainContentPanel.add(rightPanel);
        rootPanel.add(mainContentPanel, BorderLayout.CENTER);

        setContentPane(rootPanel);
    }

    private void attachListeners() {
        workshopCombo.addActionListener(e -> updateFee());
        materialsCheckBox.addActionListener(e -> updateFee());
        confirmButton.addActionListener(e -> handleConfirm());
        clearButton.addActionListener(e -> handleClear());
    }

    private int calculateFee() {
        String selectedWorkshop = (String) workshopCombo.getSelectedItem();
        int workshopFee = switch (selectedWorkshop) {
            case "Robotics" -> 150;
            case "Design" -> 100;
            case "Coding" -> 120;
            default -> 0;
        };

        if (workshopFee == 0) {
            return 0;
        }

        int kitFee = materialsCheckBox.isSelected() ? 30 : 0;
        return workshopFee + kitFee;
    }

    private void updateFee() {
        int fee = calculateFee();
        totalFeeLabel.setText(fee + " TL");
    }

    private void handleConfirm() {
        String name = nameField.getText().trim();
        String workshop = (String) workshopCombo.getSelectedItem();
        boolean isWorkshopSelected = workshop != null && !"Select a workshop".equals(workshop);
        String session = getSelectedSession();

        if (name.isEmpty()) {
            warningLabel.setText("Enter participant name.");
            return;
        }

        if (!isWorkshopSelected) {
            warningLabel.setText("Select a workshop.");
            return;
        }

        if (session == null) {
            warningLabel.setText("Select a session.");
            return;
        }

        warningLabel.setText(" ");
        int totalFee = calculateFee();
        String kitChoice = materialsCheckBox.isSelected() ? "Yes" : "No";

        String summary = String.format(
                "Name: %s%nWorkshop: %s%nSession: %s%nMaterials kit: %s%nTotal fee: %d TL",
                name, workshop, session, kitChoice, totalFee
        );
        summaryArea.setText(summary);
    }

    private String getSelectedSession() {
        if (morningRadio.isSelected()) {
            return "Morning";
        }
        if (afternoonRadio.isSelected()) {
            return "Afternoon";
        }
        return null;
    }

    private void handleClear() {
        nameField.setText("");
        workshopCombo.setSelectedIndex(0);
        sessionGroup.clearSelection();
        materialsCheckBox.setSelected(false);
        warningLabel.setText(" ");
        summaryArea.setText("");
        totalFeeLabel.setText("0 TL");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WorkshopRegistrationForm().setVisible(true));
    }
}
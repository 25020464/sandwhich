import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Sandwich extends JFrame implements ActionListener {

    // Fillings and prices
    private final String[] fillings = {"Chicken", "Beef", "Cheese"};
    private final double[] fillingPrices = {45.00, 55.00, 35.00};

    // Bread types and prices
    private final String[] breads = {"White Bread", "Brown Bread", "Rye Bread"};
    private final double[] breadPrices = {10.00, 12.00, 15.00};

    // GUI Components
    private JList<String> fillingList;
    private JList<String> breadList;
    private JLabel totalLabel;
    private JButton calculateButton;

    // Colors
    private final Color BACKGROUND_COLOR = new Color(245, 245, 245);
    private final Color PRIMARY_COLOR = new Color(34, 139, 34);
    private final Color BUTTON_COLOR = new Color(60, 179, 113);
    private final Color TEXT_COLOR = Color.DARK_GRAY;

    public Sandwich() {

        // Frame settings
        setTitle("Sublime Sandwich Shop");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(5, 1, 10, 10));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Heading
        JLabel heading = new JLabel("Sublime Sandwich Shop", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(PRIMARY_COLOR);

        // Filling list
        fillingList = new JList<>(fillings);
        listStyle(fillingList);

        // Bread list
        breadList = new JList<>(breads);
        listStyle(breadList);

        // Button
        calculateButton = new JButton("Calculate Price");
        calculateButton.setBackground(BUTTON_COLOR);
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setFocusPainted(false);
        calculateButton.setFont(new Font("Arial", Font.BOLD, 14));
        calculateButton.addActionListener(this);

        // Total label
        totalLabel = new JLabel("Total Price: R0.00", SwingConstants.CENTER);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 18));
        totalLabel.setForeground(TEXT_COLOR);

        // Panels
        JPanel fillingPanel = createSectionPanel(
                "Choose Sandwich Filling:", fillingList);

        JPanel breadPanel = createSectionPanel(
                "Choose Bread Type:", breadList);

        // Add components
        mainPanel.add(heading);
        mainPanel.add(fillingPanel);
        mainPanel.add(breadPanel);
        mainPanel.add(calculateButton);
        mainPanel.add(totalLabel);

        add(mainPanel);

        setVisible(true);
    }

    // Style for lists
    private void listStyle(JList<String> list) {

        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setFont(new Font("Arial", Font.PLAIN, 14));
        list.setBackground(Color.WHITE);
        list.setForeground(TEXT_COLOR);
    }

    // Create section panel
    private JPanel createSectionPanel(String title, JList<String> list) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);

        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(TEXT_COLOR);

        panel.add(label, BorderLayout.NORTH);
        panel.add(new JScrollPane(list), BorderLayout.CENTER);

        return panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        int fillingIndex = fillingList.getSelectedIndex();
        int breadIndex = breadList.getSelectedIndex();

        // Validation
        if (fillingIndex == -1 || breadIndex == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select both a filling and bread type.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE
            );

        } else {

            double totalPrice =
                    fillingPrices[fillingIndex] + breadPrices[breadIndex];

            totalLabel.setText(
                    String.format("Total Price: R%.2f", totalPrice)
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Sandwich());
    }
}
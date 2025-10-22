import java.awt.*;
import javax.swing.*;

public class TravelBudgetPlannerGUI extends JFrame {
    private JTextField travelField, foodField, stayField, miscField, peopleField;
    private JTextArea resultArea;

    public TravelBudgetPlannerGUI() {
        setTitle("Travel Budget Planner");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Title label
        JLabel title = new JLabel("✈️ Travel Budget Planner", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 8, 8));

        inputPanel.add(new JLabel("No. of Travelers:"));
        peopleField = new JTextField();
        inputPanel.add(peopleField);

        inputPanel.add(new JLabel("Travel Cost (₹):"));
        travelField = new JTextField();
        inputPanel.add(travelField);

        inputPanel.add(new JLabel("Food Cost (₹):"));
        foodField = new JTextField();
        inputPanel.add(foodField);

        inputPanel.add(new JLabel("Stay Cost (₹):"));
        stayField = new JTextField();
        inputPanel.add(stayField);

        inputPanel.add(new JLabel("Miscellaneous Cost (₹):"));
        miscField = new JTextField();
        inputPanel.add(miscField);

        JButton calcBtn = new JButton("Calculate Budget");
        JButton clearBtn = new JButton("Clear");

        inputPanel.add(calcBtn);
        inputPanel.add(clearBtn);

        add(inputPanel, BorderLayout.CENTER);

        // Output area
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        add(new JScrollPane(resultArea), BorderLayout.SOUTH);

        // Button actions
        calcBtn.addActionListener(e -> calculateBudget());
        clearBtn.addActionListener(e -> clearFields());
    }

    private void calculateBudget() {
        try {
            int people = Integer.parseInt(peopleField.getText());
            double travel = Double.parseDouble(travelField.getText());
            double food = Double.parseDouble(foodField.getText());
            double stay = Double.parseDouble(stayField.getText());
            double misc = Double.parseDouble(miscField.getText());

            double total = travel + food + stay + misc;
            double perPerson = total / people;

            resultArea.setText("=== Travel Summary ===\n");
            resultArea.append("Total Cost: ₹" + total + "\n");
            resultArea.append("Each Person Should Pay: ₹" + String.format("%.2f", perPerson) + "\n\n");
            resultArea.append("Breakdown:\n");
            resultArea.append("Travel: ₹" + travel + "\n");
            resultArea.append("Food: ₹" + food + "\n");
            resultArea.append("Stay: ₹" + stay + "\n");
            resultArea.append("Misc: ₹" + misc + "\n");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Please enter valid numbers!", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        travelField.setText("");
        foodField.setText("");
        stayField.setText("");
        miscField.setText("");
        peopleField.setText("");
        resultArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TravelBudgetPlannerGUI frame = new TravelBudgetPlannerGUI();
            frame.setVisible(true);
        });
    }
}

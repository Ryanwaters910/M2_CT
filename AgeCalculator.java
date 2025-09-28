import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.Period;

public class AgeCalculator extends JFrame {

    private JTextField yearField;
    private JTextField monthField;
    private JTextField dayField;
    private JLabel resultLabel;

    public AgeCalculator() {
        super("Age Calculator");

        // Main panel required by the assignment
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Inputs
        JLabel yearLabel = new JLabel("Birth Year:");
        JLabel monthLabel = new JLabel("Birth Month (1-12):");
        JLabel dayLabel = new JLabel("Birth Day (1-31):");

        yearField = new JTextField(10);
        monthField = new JTextField(10);
        dayField = new JTextField(10);

        // Button required by the assignment
        JButton calcButton = new JButton("Calculate Age");

        // Output label lives on the same JPanel
        resultLabel = new JLabel("Your age will appear here.");
        resultLabel.setFont(resultLabel.getFont().deriveFont(Font.BOLD));

        // Layout
        gbc.gridx = 0; gbc.gridy = 0; panel.add(yearLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0; panel.add(yearField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; panel.add(monthLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1; panel.add(monthField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(dayLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 2; panel.add(dayField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; panel.add(calcButton, gbc);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; panel.add(resultLabel, gbc);

        // ActionListener required by the assignment
        calcButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateAndDisplayAge();
            }
        });

        setContentPane(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void calculateAndDisplayAge() {
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            int month = Integer.parseInt(monthField.getText().trim());
            int day = Integer.parseInt(dayField.getText().trim());

            LocalDate birthDate = LocalDate.of(year, month, day);
            LocalDate today = LocalDate.now();

            if (birthDate.isAfter(today)) {
                resultLabel.setText("Birth date cannot be in the future.");
                return;
            }

            Period p = Period.between(birthDate, today);
            int years = p.getYears();
            int months = p.getMonths();
            int days = p.getDays();

            resultLabel.setText("Age: " + years + " years, " + months + " months, " + days + " days");
        } catch (Exception ex) {
            resultLabel.setText("Please enter valid numbers for year, month, and day.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AgeCalculator().setVisible(true));
    }
}
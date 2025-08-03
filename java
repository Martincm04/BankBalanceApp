import java.awt.*;
import javax.swing.*;

public class BankBalanceApp {
    private static double balance = 0.0;
    private static JLabel balanceLabel;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Bank Balance App");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        frame.add(panel);
        placeComponents(panel);

        frame.setVisible(true);
    }

    private static void placeComponents(JPanel panel) {
        panel.setLayout(new GridLayout(4, 2));

        JLabel balanceText = new JLabel("Current Balance:");
        balanceLabel = new JLabel("$" + balance);
        panel.add(balanceText);
        panel.add(balanceLabel);

        JTextField amountField = new JTextField();
        panel.add(new JLabel("Amount:"));
        panel.add(amountField);

        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        panel.add(depositButton);
        panel.add(withdrawButton);

        depositButton.addActionListener(e -> {
            double amount = Double.parseDouble(amountField.getText());
            balance += amount;
            balanceLabel.setText("$" + String.format("%.2f", balance));
        });

        withdrawButton.addActionListener(e -> {
            double amount = Double.parseDouble(amountField.getText());
            balance -= amount;
            balanceLabel.setText("$" + String.format("%.2f", balance));
        });
    }
}

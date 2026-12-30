import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.TitledBorder;

public class PaymentSummary extends JPanel {

    private final JTextArea txtSummary;
    private final JLabel lblGrandTotal;
    private final JButton btnCalculate;
    private final JButton btnReset;
    private Runnable onCalculate;
    private Runnable onReset;

    public PaymentSummary() {
        setLayout(new BorderLayout(8, 8));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Payment Summary",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 13)));

        txtSummary = new JTextArea(10, 30);
        txtSummary.setEditable(false);
        txtSummary.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtSummary.setText("Complete the customer and service selections,\nthen click Calculate.");
        add(new JScrollPane(txtSummary), BorderLayout.CENTER);

        lblGrandTotal = new JLabel("Grand Total: RM 0.00");
        lblGrandTotal.setFont(new Font("Arial", Font.BOLD, 15));
        lblGrandTotal.setForeground(new Color(30, 80, 130));

        btnCalculate = new JButton("Calculate");
        btnReset = new JButton("Reset");
        btnCalculate.addActionListener(e -> {
            if (onCalculate != null) {
                onCalculate.run();
            }
        });
        btnReset.addActionListener(e -> {
            resetSummary();
            if (onReset != null) {
                onReset.run();
            }
        });

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 6, 6));
        bottomPanel.setBackground(Color.WHITE);
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(btnCalculate);
        buttonPanel.add(btnReset);
        bottomPanel.add(lblGrandTotal);
        bottomPanel.add(buttonPanel);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void setOnCalculate(Runnable onCalculate) {
        this.onCalculate = onCalculate;
    }

    public void setOnReset(Runnable onReset) {
        this.onReset = onReset;
    }

    public void displaySummary(String customerName,
            String vehicleType,
            String packageName,
            double packagePrice,
            List<String> selectedServices,
            double servicesTotal) {
        String serviceLines = selectedServices == null || selectedServices.isEmpty()
                ? "None"
                : String.join("\n- ", selectedServices);
        double grandTotal = packagePrice + servicesTotal;

        txtSummary.setText(
                "PAYMENT SUMMARY\n"
                        + "------------------------------\n"
                        + "Customer: " + customerName + "\n"
                        + "Vehicle: " + vehicleType + "\n\n"
                        + "Wash Package: " + packageName + "\n"
                        + "Package Price: RM " + String.format("%.2f", packagePrice) + "\n\n"
                        + "Additional Services:\n- " + serviceLines + "\n"
                        + "Services Total: RM " + String.format("%.2f", servicesTotal) + "\n\n"
                        + "Grand Total: RM " + String.format("%.2f", grandTotal));
        lblGrandTotal.setText("Grand Total: RM " + String.format("%.2f", grandTotal));
        txtSummary.setCaretPosition(0);
    }

    public void resetSummary() {
        txtSummary.setText("Complete the customer and service selections,\nThen click Calculate.");
        lblGrandTotal.setText("Grand Total: RM 0.00");
    }
}
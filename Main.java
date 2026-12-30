import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame mainFrame = new JFrame("Car Wash Service Calculator - Preview");
            mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            mainFrame.setSize(960, 560);
            mainFrame.setLocationRelativeTo(null);

            JPanel rootPanel = new JPanel(new BorderLayout(12, 12));
            rootPanel.setBorder(new EmptyBorder(12, 12, 12, 12));
            rootPanel.setBackground(new Color(245, 247, 250));

            // Member 1: extract its content pane so it embeds cleanly inside mainFrame
            CustomerInterface customerFrame = new CustomerInterface();
            Component customerContent = customerFrame.getContentPane();
            customerFrame.dispose();

            // Member 2: Wash Package panel
            WashPackage washPackagePanel = new WashPackage();

            // Member 3: Additional Services panel
            AdditionalServices additionalServicesPanel = new AdditionalServices();
            
            // Member 4: Payment Summary panel
            PaymentSummary summaryPanel = new PaymentSummary();

            // Status bar showing live selected package & add-on price (hook for Member 4)
            JLabel lblStatus = new JLabel();
            lblStatus.setFont(new Font("Arial", Font.BOLD, 13));
            lblStatus.setBorder(new EmptyBorder(6, 10, 6, 10));

            Runnable updateStatus = () -> lblStatus.setText(
                    String.format("Active Package: %s (RM %.2f) | Add-ons: RM %.2f",
                            washPackagePanel.getSelectedPackageName(),
                            washPackagePanel.getPackagePrice(),
                            additionalServicesPanel.getAdditionalServicesTotal()));
            updateStatus.run();

            washPackagePanel.setOnPackageChanged(updateStatus);
            additionalServicesPanel.setOnServicesChanged(updateStatus);

            // Member 4: Payment Summary panel
            summaryPanel.setOnCalculate(() -> {
                if (!customerFrame.validateCustomerInput()) {
                    return;
                }
                customerFrame.displayCustomerInfo();

                String name = customerFrame.getCustomerName();
                String vehicle = customerFrame.getVehicleType();
                String pkgName = washPackagePanel.getSelectedPackageName();
                double pkgPrice = washPackagePanel.getPackagePrice();
                double servicesTotal = additionalServicesPanel.getAdditionalServicesTotal();

                summaryPanel.displaySummary(
                        name,
                        vehicle,
                        pkgName,
                        pkgPrice,
                        additionalServicesPanel.getSelectedServices(),
                        servicesTotal
                );
            });

            summaryPanel.setOnReset(() -> {
                washPackagePanel.resetPackage();
                additionalServicesPanel.resetServices();
                summaryPanel.resetSummary();
                updateStatus.run();
            });
            JPanel modulesPanel = new JPanel(new GridLayout(2, 1, 10, 10));
            modulesPanel.setOpaque(false);
            modulesPanel.add(washPackagePanel);
            modulesPanel.add(additionalServicesPanel);

            JPanel rightColumn = new JPanel(new BorderLayout(10, 10));
            rightColumn.setOpaque(false);
            rightColumn.add(modulesPanel, BorderLayout.NORTH);
            rightColumn.add(summaryPanel, BorderLayout.CENTER);
            rightColumn.add(lblStatus, BorderLayout.SOUTH);

            rootPanel.add(customerContent, BorderLayout.CENTER);
            rootPanel.add(rightColumn, BorderLayout.EAST);

            mainFrame.setContentPane(rootPanel);
            mainFrame.setVisible(true);
        });
    }
}
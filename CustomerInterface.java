import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class CustomerInterface extends JFrame {

    // Customer Information Components
    private JTextField txtCustomerName;

    private JRadioButton rbCar;
    private JRadioButton rbSUV;
    private JRadioButton rbMPV;

    private ButtonGroup vehicleGroup;

    private JTextArea txtCustomerInfo;

    private JButton btnConfirm;
    private JButton btnExit;

    public CustomerInterface() {

        setTitle("Car Wash Service Calculator");
        setSize(600, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setBorder(
                new EmptyBorder(20, 25, 20, 25));

        // Title
        JLabel lblTitle = new JLabel(
                "CAR WASH SERVICE CALCULATOR",
                JLabel.CENTER);

        lblTitle.setFont(
                new Font("Arial", Font.BOLD, 22));

        lblTitle.setForeground(new Color(30, 80, 130));

        mainPanel.add(lblTitle, BorderLayout.NORTH);

        // Customer Information Panel
        JPanel customerPanel = new JPanel();
        customerPanel.setLayout(new GridLayout(2, 1, 10, 15));
        customerPanel.setBackground(Color.WHITE);

        customerPanel.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(Color.GRAY),
                        "Customer Information"));

        // Customer Name
        JPanel namePanel = new JPanel(new BorderLayout(10, 5));
        namePanel.setBackground(Color.WHITE);

        JLabel lblName = new JLabel("Customer Name:");

        lblName.setFont(
                new Font("Arial", Font.BOLD, 14));

        txtCustomerName = new JTextField(20);
        txtCustomerName.setFont(
                new Font("Arial", Font.PLAIN, 14));

        namePanel.add(lblName, BorderLayout.NORTH);
        namePanel.add(txtCustomerName, BorderLayout.CENTER);

        // Vehicle Type
        JPanel vehiclePanel = new JPanel();
        vehiclePanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        vehiclePanel.setBackground(Color.WHITE);

        JLabel lblVehicle = new JLabel("Vehicle Type:");

        lblVehicle.setFont(
                new Font("Arial", Font.BOLD, 14));

        rbCar = new JRadioButton("Car");
        rbSUV = new JRadioButton("SUV");
        rbMPV = new JRadioButton("MPV");

        rbCar.setSelected(true);

        rbCar.setBackground(Color.WHITE);
        rbSUV.setBackground(Color.WHITE);
        rbMPV.setBackground(Color.WHITE);

        vehicleGroup = new ButtonGroup();

        vehicleGroup.add(rbCar);
        vehicleGroup.add(rbSUV);
        vehicleGroup.add(rbMPV);

        vehiclePanel.add(lblVehicle);
        vehiclePanel.add(rbCar);
        vehiclePanel.add(rbSUV);
        vehiclePanel.add(rbMPV);

        customerPanel.add(namePanel);
        customerPanel.add(vehiclePanel);

        // Customer Display Panel
        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.setBackground(Color.WHITE);

        displayPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Customer Details"));

        txtCustomerInfo = new JTextArea(5, 30);
        txtCustomerInfo.setEditable(false);
        txtCustomerInfo.setFont(
                new Font("Monospaced", Font.PLAIN, 14));

        txtCustomerInfo.setText(
                "Customer information will appear here.");

        displayPanel.add(
                new JScrollPane(txtCustomerInfo),
                BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel();

        btnConfirm = new JButton("Confirm");
        btnExit = new JButton("Exit");

        btnConfirm.setBackground(new Color(30, 110, 180));
        btnConfirm.setForeground(Color.WHITE);

        btnExit.setBackground(new Color(200, 60, 60));
        btnExit.setForeground(Color.WHITE);

        btnConfirm.setFocusPainted(false);
        btnExit.setFocusPainted(false);

        buttonPanel.add(btnConfirm);
        buttonPanel.add(btnExit);

        // Add Panels to Main Panel
        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setOpaque(false);

        centerPanel.add(customerPanel, BorderLayout.NORTH);
        centerPanel.add(displayPanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Button Actions
        btnConfirm.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                if (validateCustomerInput()) {

                    displayCustomerInfo();

                    JOptionPane.showMessageDialog(
                            CustomerInterface.this,
                            "Customer information saved successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        btnExit.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        CustomerInterface.this,
                        "Are you sure you want to exit?",
                        "Exit Confirmation",
                        JOptionPane.YES_NO_OPTION);

                if (choice == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }

    // Validate Customer Name
    public boolean validateCustomerInput() {

        String name = txtCustomerName.getText().trim();

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter customer name!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);

            txtCustomerName.requestFocus();
            return false;
        }

        return true;
    }

    // Get Customer Name
    public String getCustomerName() {

        return txtCustomerName.getText().trim();
    }

    // Get Vehicle Type
    public String getVehicleType() {

        if (rbCar.isSelected()) {
            return "Car";
        }

        else if (rbSUV.isSelected()) {
            return "SUV";
        }

        else {
            return "MPV";
        }
    }

    // Display Customer Information
    public void displayCustomerInfo() {

        txtCustomerInfo.setText(
                "CUSTOMER INFORMATION\n" +
                        "------------------------------\n" +
                        "Customer Name : " + getCustomerName() + "\n" +
                        "Vehicle Type  : " + getVehicleType());
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CustomerInterface frame = new CustomerInterface();
            frame.setVisible(true);

        });
    }
}
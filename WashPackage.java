import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.TitledBorder;

public class WashPackage extends JPanel {

    public static final String BASIC_WASH = "Basic Wash";
    public static final String PREMIUM_WASH = "Premium Wash";
    public static final String FULL_DETAILING = "Full Detailing";

    public static final double BASIC_PRICE = 10.0;
    public static final double PREMIUM_PRICE = 20.0;
    public static final double DETAILING_PRICE = 50.0;

    private final JRadioButton rbBasicWash;
    private final JRadioButton rbPremiumWash;
    private final JRadioButton rbFullDetailing;
    private final ButtonGroup packageGroup;
    private final JLabel lblSelectedPrice;

    // Optional callback to notify parent frame/calculator when package changes
    private Runnable onPackageChanged;

    public WashPackage() {
        setLayout(new BorderLayout(8, 8));
        setBackground(Color.WHITE);
        setBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Wash Package",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 13)
            )
        );

        // Radio buttons for mutually exclusive package selection
        rbBasicWash = new JRadioButton(String.format("%s (RM%.0f)", BASIC_WASH, BASIC_PRICE));
        rbPremiumWash = new JRadioButton(String.format("%s (RM%.0f)", PREMIUM_WASH, PREMIUM_PRICE));
        rbFullDetailing = new JRadioButton(String.format("%s (RM%.0f)", FULL_DETAILING, DETAILING_PRICE));

        Font optionFont = new Font("Arial", Font.PLAIN, 13);
        rbBasicWash.setFont(optionFont);
        rbPremiumWash.setFont(optionFont);
        rbFullDetailing.setFont(optionFont);

        rbBasicWash.setBackground(Color.WHITE);
        rbPremiumWash.setBackground(Color.WHITE);
        rbFullDetailing.setBackground(Color.WHITE);

        // Default selection so a valid package price is always set
        rbBasicWash.setSelected(true);

        packageGroup = new ButtonGroup();
        packageGroup.add(rbBasicWash);
        packageGroup.add(rbPremiumWash);
        packageGroup.add(rbFullDetailing);

        JPanel optionsPanel = new JPanel(new GridLayout(3, 1, 6, 6));
        optionsPanel.setBackground(Color.WHITE);
        optionsPanel.add(rbBasicWash);
        optionsPanel.add(rbPremiumWash);
        optionsPanel.add(rbFullDetailing);

        lblSelectedPrice = new JLabel(formatPriceLabel());
        lblSelectedPrice.setFont(new Font("Arial", Font.BOLD, 13));
        lblSelectedPrice.setForeground(new Color(30, 80, 130));
        lblSelectedPrice.setBorder(BorderFactory.createEmptyBorder(4, 2, 0, 0));

        add(optionsPanel, BorderLayout.CENTER);
        add(lblSelectedPrice, BorderLayout.SOUTH);

        // Update displayed price and notify listener on selection change
        ActionListener selectionListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblSelectedPrice.setText(formatPriceLabel());
                if (onPackageChanged != null) {
                    onPackageChanged.run();
                }
            }
        };

        rbBasicWash.addActionListener(selectionListener);
        rbPremiumWash.addActionListener(selectionListener);
        rbFullDetailing.addActionListener(selectionListener);
    }

    private String formatPriceLabel() {
        return String.format("Selected Package Price: RM %.2f", getPackagePrice());
    }

    // Returns the name of the currently selected package
    public String getSelectedPackageName() {
        if (rbPremiumWash.isSelected()) {
            return PREMIUM_WASH;
        }
        if (rbFullDetailing.isSelected()) {
            return FULL_DETAILING;
        }
        return BASIC_WASH;
    }

    // Returns the price corresponding to the selected package
    public double getPackagePrice() {
        if (rbPremiumWash.isSelected()) {
            return PREMIUM_PRICE;
        }
        if (rbFullDetailing.isSelected()) {
            return DETAILING_PRICE;
        }
        return BASIC_PRICE;
    }

    // Resets selection back to the default package (Basic Wash)
    public void resetPackage() {
        rbBasicWash.setSelected(true);
        lblSelectedPrice.setText(formatPriceLabel());
    }

    // Registers a callback for integration with Payment Calculator / Summary
    public void setOnPackageChanged(Runnable onPackageChanged) {
        this.onPackageChanged = onPackageChanged;
    }
}
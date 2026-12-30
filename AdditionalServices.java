import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.TitledBorder;

public class AdditionalServices extends JPanel {

    public static final String INTERIOR_VACUUM = "Interior Vacuum";
    public static final String TYRE_POLISH = "Tyre Polish";
    public static final String WAX_TREATMENT = "Wax Treatment";
    public static final String ENGINE_CLEANING = "Engine Cleaning";

    public static final double VACUUM_PRICE = 8.0;
    public static final double TYRE_POLISH_PRICE = 5.0;
    public static final double WAX_PRICE = 15.0;
    public static final double ENGINE_CLEANING_PRICE = 20.0;

    private final JCheckBox cbInteriorVacuum;
    private final JCheckBox cbTyrePolish;
    private final JCheckBox cbWaxTreatment;
    private final JCheckBox cbEngineCleaning;
    private final JLabel lblSubtotal;

    private Runnable onServicesChanged;

    public AdditionalServices() {
        setLayout(new BorderLayout(8, 8));
        setBackground(Color.WHITE);
        setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(Color.GRAY),
                        "Additional Services",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Arial", Font.BOLD, 13)));

        cbInteriorVacuum = new JCheckBox(String.format("%s (RM%.0f)", INTERIOR_VACUUM, VACUUM_PRICE));
        cbTyrePolish = new JCheckBox(String.format("%s (RM%.0f)", TYRE_POLISH, TYRE_POLISH_PRICE));
        cbWaxTreatment = new JCheckBox(String.format("%s (RM%.0f)", WAX_TREATMENT, WAX_PRICE));
        cbEngineCleaning = new JCheckBox(String.format("%s (RM%.0f)", ENGINE_CLEANING, ENGINE_CLEANING_PRICE));

        Font optionFont = new Font("Arial", Font.PLAIN, 13);
        JCheckBox[] boxes = { cbInteriorVacuum, cbTyrePolish, cbWaxTreatment, cbEngineCleaning };

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 6, 6));
        optionsPanel.setBackground(Color.WHITE);

        ActionListener changeListener = e -> {
            updateSubtotalLabel();
            if (onServicesChanged != null) {
                onServicesChanged.run();
            }
        };

        for (JCheckBox box : boxes) {
            box.setFont(optionFont);
            box.setBackground(Color.WHITE);
            box.setFocusPainted(false);
            box.addActionListener(changeListener);
            optionsPanel.add(box);
        }

        lblSubtotal = new JLabel();
        lblSubtotal.setFont(new Font("Arial", Font.BOLD, 13));
        lblSubtotal.setForeground(new Color(30, 80, 130));
        lblSubtotal.setBorder(BorderFactory.createEmptyBorder(4, 2, 0, 0));
        updateSubtotalLabel();

        add(optionsPanel, BorderLayout.CENTER);
        add(lblSubtotal, BorderLayout.SOUTH);
    }

    private void updateSubtotalLabel() {
        lblSubtotal.setText(String.format("Additional Services Subtotal: RM %.2f", getAdditionalServicesTotal()));
    }

    public double getAdditionalServicesTotal() {
        double total = 0.0;
        if (cbInteriorVacuum.isSelected()) {
            total += VACUUM_PRICE;
        }
        if (cbTyrePolish.isSelected()) {
            total += TYRE_POLISH_PRICE;
        }
        if (cbWaxTreatment.isSelected()) {
            total += WAX_PRICE;
        }
        if (cbEngineCleaning.isSelected()) {
            total += ENGINE_CLEANING_PRICE;
        }
        return total;
    }

    public List<String> getSelectedServices() {
        List<String> selected = new ArrayList<>();
        if (cbInteriorVacuum.isSelected()) {
            selected.add(String.format("%s (RM%.0f)", INTERIOR_VACUUM, VACUUM_PRICE));
        }
        if (cbTyrePolish.isSelected()) {
            selected.add(String.format("%s (RM%.0f)", TYRE_POLISH, TYRE_POLISH_PRICE));
        }
        if (cbWaxTreatment.isSelected()) {
            selected.add(String.format("%s (RM%.0f)", WAX_TREATMENT, WAX_PRICE));
        }
        if (cbEngineCleaning.isSelected()) {
            selected.add(String.format("%s (RM%.0f)", ENGINE_CLEANING, ENGINE_CLEANING_PRICE));
        }
        return selected;
    }

    public String getSelectedServicesSummary() {
        List<String> selected = getSelectedServices();
        return selected.isEmpty() ? "None" : String.join(", ", selected);
    }

    public void resetServices() {
        cbInteriorVacuum.setSelected(false);
        cbTyrePolish.setSelected(false);
        cbWaxTreatment.setSelected(false);
        cbEngineCleaning.setSelected(false);
        updateSubtotalLabel();
        if (onServicesChanged != null) {
            onServicesChanged.run();
        }
    }

    public void setOnServicesChanged(Runnable onServicesChanged) {
        this.onServicesChanged = onServicesChanged;
    }
}
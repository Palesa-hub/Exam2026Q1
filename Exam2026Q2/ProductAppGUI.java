package PACKAGE_NAME;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ProductAppGUI extends JFrame {

    private JTextField txtCustomerName;
    private JComboBox<String> cmbProduct;
    private JTextField txtProductPrice;
    private JButton btnProcess;

    public ProductAppGUI() {

        // Create the form
        setTitle("Mattress Product App");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create the menu bar
        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("Menu");

        JMenuItem processItem = new JMenuItem("Process");
        JMenuItem clearItem = new JMenuItem("Clear");

        menu.add(processItem);
        menu.add(clearItem);

        menuBar.add(menu);

        setJMenuBar(menuBar);

        // Create the form components
        JLabel lblCustomerName = new JLabel("Customer Name:");
        txtCustomerName = new JTextField(20);

        JLabel lblProduct = new JLabel("Select Product:");

        cmbProduct = new JComboBox<>(new String[]{
                "Cozy Nights Monarch",
                "Restonic Barbados",
                "Sealy Phuket"
        });

        JLabel lblProductPrice = new JLabel("Enter Price:");
        txtProductPrice = new JTextField(20);

        btnProcess = new JButton("PROCESS");

        // Create the layout
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.add(lblCustomerName);
        panel.add(txtCustomerName);

        panel.add(lblProduct);
        panel.add(cmbProduct);

        panel.add(lblProductPrice);
        panel.add(txtProductPrice);

        panel.add(new JLabel(""));
        panel.add(btnProcess);

        add(panel);

        // Process button functionality
        btnProcess.addActionListener(e -> processSale());

        // Menu Process functionality
        processItem.addActionListener(e -> processSale());

        // Menu Clear functionality
        clearItem.addActionListener(e -> clearForm());

    }

    // Process the sale
    private void processSale() {

        try {

            String customerName = txtCustomerName.getText();
            String productName = cmbProduct.getSelectedItem().toString();
            double productPrice = Double.parseDouble(txtProductPrice.getText());

            if (customerName.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter the customer name.");
                return;
            }

            if (productPrice <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid product price.");
                return;
            }

            // Create ProductCalculations object
            ProductCalculations calculations =
                    new ProductCalculations(productPrice);

            // Calculate the amounts
            double vat = calculations.GetVat();
            double commission = calculations.GetCommission();
            double total = calculations.GetTotal();

            // Display the results
            String message =
                    "Customer Name: " + customerName +
                            "\nProduct: " + productName +
                            "\nVAT: R " + vat +
                            "\nCOMMISSION: R " + commission +
                            "\nTOTAL: R " + total;

            JOptionPane.showMessageDialog(this,
                    message,
                    "Sale Information",
                    JOptionPane.INFORMATION_MESSAGE);

            // Save the information to data.txt
            saveData(customerName, productName, vat, commission, total);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid numeric product price.");

        }

    }

    // Save information to data.txt
    private void saveData(String customerName,
                          String productName,
                          double vat,
                          double commission,
                          double total) {

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter("data.txt", true))) {

            writer.println("DATA LOG");
            writer.println("*********************************");
            writer.println("Customer Name: " + customerName);
            writer.println("Product: " + productName);
            writer.println("VAT: R " + vat);
            writer.println("COMMISSION: R " + commission);
            writer.println("TOTAL: R " + total);
            writer.println("*********************************");
            writer.println();

            JOptionPane.showMessageDialog(this,
                    "Sale information successfully saved to data.txt");

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(this,
                    "Error saving data to file.");

        }

    }

    // Clear the form
    private void clearForm() {

        txtCustomerName.setText("");
        cmbProduct.setSelectedIndex(0);
        txtProductPrice.setText("");

    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ProductAppGUI app = new ProductAppGUI();
            app.setVisible(true);

        });

    }
}

package Zadanie;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.util.List;

public class MainForm {

    private JPanel mainPanel;
    private JTable table1;
    private JButton button1;
    private JLabel label1;
    private JTextField textField1;  // nazwa
    private JTextField textField2;  // ilość
    private JTextField textField3;  // cena
    private JLabel label2;
    private JLabel label3;
    private JLabel label4;


    private final ProductDAO dao = new ProductDAO();

    private final String[] COLUMNS = {"ID", "Nazwa", "Ilość", "Cena (zł)"};
    private DefaultTableModel tableModel;

    public MainForm() {
        initTable();
        button1.addActionListener(this::onDodajClicked);
    }

    private void initTable() {
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table1.setModel(tableModel);
    }

    private void onDodajClicked(ActionEvent e) {
        try {
            String name     = textField1.getText().trim();
            int    quantity = Integer.parseInt(textField2.getText().trim());
            double price    = Double.parseDouble(textField3.getText().trim());

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(mainPanel, "Podaj nazwę produktu.");
                return;
            }

            Product product = new Product(dao.getNextId(), name, quantity, price);
            dao.addProduct(product);

            refreshTable();
            refreshTotalLabel();
            clearFields();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainPanel,
                    "Ilość musi być liczbą całkowitą, a cena liczbą dziesiętną.");
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Product> products = dao.getProducts();
        for (Product p : products) {
            tableModel.addRow(new Object[]{
                    p.getId(),
                    p.getName(),
                    p.getQuantity(),
                    String.format("%.2f", p.getPrice())
            });
        }
    }

    private void refreshTotalLabel() {
        double total = dao.getTotalValue();
        label1.setText(String.format("Łączna wartość magazynu: %.2f zł", total));
    }

    private void clearFields() {
        textField1.setText("");
        textField2.setText("");
        textField3.setText("");
        textField1.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("System Zarządzania Magazynem");
            frame.setContentPane(new MainForm().mainPanel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
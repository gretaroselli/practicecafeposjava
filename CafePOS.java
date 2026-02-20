import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CafePOS extends JFrame implements ActionListener {

    JCheckBox cbCoffee, cbChoco, cbMilk;

    JTextField qtyCoffee, qtyChoco, qtyMilk;

    JComboBox<String> sizeCoffee, sizeChoco, sizeMilk;

    JTextField txtSubtotal;

    JButton btnCompute, btnClear;

    final double COFFEE_PRICE = 50;
    final double CHOCO_PRICE = 45;
    final double MILK_PRICE = 40;

    public CafePOS() {

        setTitle("Mini Cafe POS");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("Cafe POS System");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(180, 15, 300, 30);
        add(title);

        // Coffee
        cbCoffee = new JCheckBox("Coffee (P50)");
        cbCoffee.setBounds(20, 60, 120, 25);
        add(cbCoffee);

        qtyCoffee = new JTextField();
        qtyCoffee.setBounds(150, 60, 40, 25);
        add(qtyCoffee);

        sizeCoffee = new JComboBox<>(new String[]{"Small", "Medium", "Large"});
        sizeCoffee.setBounds(210, 60, 90, 25);
        add(sizeCoffee);

        // Choco
        cbChoco = new JCheckBox("Choco (P45)");
        cbChoco.setBounds(20, 100, 120, 25);
        add(cbChoco);

        qtyChoco = new JTextField();
        qtyChoco.setBounds(150, 100, 40, 25);
        add(qtyChoco);

        sizeChoco = new JComboBox<>(new String[]{"Small", "Medium", "Large"});
        sizeChoco.setBounds(210, 100, 90, 25);
        add(sizeChoco);

        // Milk
        cbMilk = new JCheckBox("Milk (P40)");
        cbMilk.setBounds(20, 140, 120, 25);
        add(cbMilk);

        qtyMilk = new JTextField();
        qtyMilk.setBounds(150, 140, 40, 25);
        add(qtyMilk);

        sizeMilk = new JComboBox<>(new String[]{"Small", "Medium", "Large"});
        sizeMilk.setBounds(210, 140, 90, 25);
        add(sizeMilk);

        // Subtotal
        JLabel lblSubtotal = new JLabel("Subtotal:");
        lblSubtotal.setBounds(20, 190, 80, 25);
        add(lblSubtotal);

        txtSubtotal = new JTextField();
        txtSubtotal.setBounds(100, 190, 120, 25);
        txtSubtotal.setEditable(false);
        add(txtSubtotal);

        // Buttons
        btnCompute = new JButton("Compute");
        btnCompute.setBounds(80, 240, 120, 30);
        btnCompute.addActionListener(this);
        add(btnCompute);

        btnClear = new JButton("Clear");
        btnClear.setBounds(220, 240, 120, 30);
        btnClear.addActionListener(this);
        add(btnClear);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCompute) {

            double total = 0;

            total += calculateItem(cbCoffee, qtyCoffee, sizeCoffee, COFFEE_PRICE);
            total += calculateItem(cbChoco, qtyChoco, sizeChoco, CHOCO_PRICE);
            total += calculateItem(cbMilk, qtyMilk, sizeMilk, MILK_PRICE);

            txtSubtotal.setText("P " + total);

        } else if (e.getSource() == btnClear) {

            cbCoffee.setSelected(false);
            cbChoco.setSelected(false);
            cbMilk.setSelected(false);

            qtyCoffee.setText("");
            qtyChoco.setText("");
            qtyMilk.setText("");

            sizeCoffee.setSelectedIndex(0);
            sizeChoco.setSelectedIndex(0);
            sizeMilk.setSelectedIndex(0);

            txtSubtotal.setText("");
        }
    }

    private double calculateItem(JCheckBox cb, JTextField qtyField,
                                 JComboBox<String> sizeBox, double price) {

        if (!cb.isSelected() || qtyField.getText().isEmpty()) {
            return 0;
        }

        int qty;
        try {
            qty = Integer.parseInt(qtyField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid quantity!");
            return 0;
        }

        double multiplier = 1.0;
        String size = sizeBox.getSelectedItem().toString();

        if (size.equals("Medium")) multiplier = 1.2;
        else if (size.equals("Large")) multiplier = 1.5;

        return price * multiplier * qty;
    }

    public static void main(String[] args) {
        new CafePOS();
    }
}

package com.bookstore.view;

import com.bookstore.model.Book;
import javax.swing.*;
import java.awt.*;

public class CheckoutForm extends JPanel {

    private MainWindow mainWindow;
    private JLabel totalLabel;
    private JTextField nameField, emailField, addressField, phoneField;

    public CheckoutForm(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel title = new JLabel("Checkout", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);
        add(Box.createVerticalStrut(20));

        totalLabel = new JLabel("Total: DA 0", JLabel.CENTER);
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(totalLabel);
        add(Box.createVerticalStrut(20));

        // User info fields with limited width
        nameField = createInputField("Full Name");
        emailField = createInputField("Email");
        addressField = createInputField("Address");
        phoneField = createInputField("Phone Number");

        // Submit button
        JButton submitBtn = new JButton("Place Order");
        submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        submitBtn.setBackground(new Color(154,206,223));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFocusPainted(false);
        submitBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        submitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        submitBtn.setMaximumSize(new Dimension(200, 40));

        submitBtn.addActionListener(e -> placeOrder());

        add(Box.createVerticalStrut(20));
        add(submitBtn);
        add(Box.createVerticalGlue());
    }

    private JTextField createInputField(String placeholder) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 0));
        panel.setMaximumSize(new Dimension(400, 40)); // limit width
        panel.setBackground(Color.WHITE);

        JLabel label = new JLabel(placeholder + ": ");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setPreferredSize(new Dimension(100, 30));

        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(300, 30));

        panel.add(label, BorderLayout.WEST);
        panel.add(field, BorderLayout.CENTER);
        add(panel);
        add(Box.createVerticalStrut(10));

        return field;
    }

    public void updateTotal() {
        double total = 0;
        for (Book book : mainWindow.getCart()) {
            total += book.getPrice();
        }
        totalLabel.setText("Total: DA " + total);
    }

    private void placeOrder() {
        String name = nameField.getText();
        String email = emailField.getText();
        String address = addressField.getText();
        String phone = phoneField.getText();

        if(name.isEmpty() || email.isEmpty() || address.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this, "Order placed successfully!\nTotal: " + totalLabel.getText(),
                "Success", JOptionPane.INFORMATION_MESSAGE);
        mainWindow.getCart().clear();
        mainWindow.switchPanel("home");
    }
}

package com.bookstore.view;

import com.bookstore.model.Book;
import javax.swing.*;
import java.awt.*;

public class CartPanel extends JPanel {

    private JPanel itemsPanel;
    private MainWindow mainWindow;
    private JLabel totalLabel; // total displayed in cart panel

    public CartPanel(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setBackground(Color.WHITE);
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        // Title
        JLabel title = new JLabel("Shopping Cart", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // Items panel
        itemsPanel = new JPanel();
        itemsPanel.setBackground(Color.WHITE);
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(itemsPanel);
        scrollPane.setBorder(null);
        scrollPane.setBackground(Color.WHITE);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel with total and checkout button
        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));

        totalLabel = new JLabel("Total: DA 0", JLabel.CENTER);
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton checkoutBtn = new JButton("Go to Checkout");
        checkoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        checkoutBtn.setBackground(new Color(154,206,223));
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setFocusPainted(false);
        checkoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        checkoutBtn.setPreferredSize(new Dimension(200, 40));
        checkoutBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        checkoutBtn.addActionListener(e -> {
            mainWindow.getCheckoutForm().updateTotal(); // update checkout form total
            mainWindow.switchPanel("checkout"); // go to checkout page
        });

        bottom.add(totalLabel);
        bottom.add(Box.createVerticalStrut(10));
        bottom.add(checkoutBtn);

        add(bottom, BorderLayout.SOUTH);

        refreshCart();
    }

    public void refreshCart() {
        itemsPanel.removeAll();
        double total = 0;

        for (Book book : mainWindow.getCart()) {
            addCartItem(book);
            total += book.getPrice(); // calculate total
        }

        totalLabel.setText("Total: DA " + total); // update cart total

        itemsPanel.revalidate();
        itemsPanel.repaint();
    }

    private void addCartItem(Book book) {
        JPanel item = new JPanel(new BorderLayout(10, 10));
        item.setBackground(Color.WHITE);
        item.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        // Book image
        JLabel pic = new JLabel();
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/com/bookstore/assets/" + book.getImageName()));
            Image scaled = icon.getImage().getScaledInstance(60, 80, Image.SCALE_SMOOTH);
            pic.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            pic.setText("No Image");
        }
        item.add(pic, BorderLayout.WEST);

        // Book info
        JPanel info = new JPanel();
        info.setBackground(Color.WHITE);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        JLabel nameLabel = new JLabel(book.getTitle());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JLabel priceLabel = new JLabel("DA " + book.getPrice());
        priceLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        info.add(nameLabel);
        info.add(priceLabel);

        item.add(info, BorderLayout.CENTER);

        // Remove button
        JButton removeBtn = new JButton("X");
        removeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        removeBtn.setForeground(Color.RED);
        removeBtn.setBackground(Color.WHITE);
        removeBtn.setFocusPainted(false);
        removeBtn.setBorder(null);
        removeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        removeBtn.setPreferredSize(new Dimension(40, 40));
        removeBtn.addActionListener(e -> {
            mainWindow.getCart().remove(book); // remove from cart
            refreshCart(); // refresh panel
        });

        item.add(removeBtn, BorderLayout.EAST);

        // Add to itemsPanel
        itemsPanel.add(item);
        itemsPanel.add(Box.createVerticalStrut(10));
        itemsPanel.add(new JSeparator(SwingConstants.HORIZONTAL));
        itemsPanel.add(Box.createVerticalStrut(10));
    }


}

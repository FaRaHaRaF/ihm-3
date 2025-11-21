package com.bookstore.view;

import com.bookstore.model.Book;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private JPanel mainPanel;
    private ArrayList<Book> cart = new ArrayList<>();
    private CheckoutForm checkoutForm; // single instance

    public ArrayList<Book> getCart() {
        return cart;
    }

    public CheckoutForm getCheckoutForm() {
        return checkoutForm;
    }

    public MainWindow() {
        setTitle("WordNest");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(950, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top navigation bar
        JPanel navBar = new JPanel(new BorderLayout());
        navBar.setBackground(new Color(245, 245, 245));
        navBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Logo
        JLabel logo = new JLabel("WordNest");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logo.setForeground(new Color(30, 30, 30));
        logo.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logo.setHorizontalAlignment(JLabel.LEFT);
        logo.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
        navBar.add(logo, BorderLayout.WEST);

        // Logo click -> home
        logo.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                switchPanel("home");
            }
        });

        // Navigation buttons
        JPanel navButtons = new JPanel();
        navButtons.setOpaque(false);
        navButtons.setLayout(new BoxLayout(navButtons, BoxLayout.X_AXIS));

        JButton booksBtn = createNavButton("Books");
        JButton cartBtn = createNavButton("Cart");
        JButton checkoutBtn = createNavButton("Checkout");

        navButtons.add(Box.createHorizontalGlue()); // push buttons to right
        navButtons.add(booksBtn);
        navButtons.add(Box.createHorizontalStrut(15));
        navButtons.add(cartBtn);
        navButtons.add(Box.createHorizontalStrut(15));
        navButtons.add(checkoutBtn);

        navBar.add(navButtons, BorderLayout.EAST);

        add(navBar, BorderLayout.NORTH);

        // Main content panel
        mainPanel = new JPanel(new CardLayout());
        mainPanel.setBackground(Color.WHITE);

        mainPanel.add(new HomePanel(this), "home");
        mainPanel.add(new BookListPanel(this), "books");
        mainPanel.add(new CartPanel(this), "cart");

        // Single CheckoutForm instance
        checkoutForm = new CheckoutForm(this);
        mainPanel.add(checkoutForm, "checkout");

        // Navigation actions
        booksBtn.addActionListener(e -> switchPanel("books"));

        cartBtn.addActionListener(e -> {
            ((CartPanel) mainPanel.getComponent(2)).refreshCart();
            switchPanel("cart");
        });

        checkoutBtn.addActionListener(e -> {
            checkoutForm.updateTotal();
            switchPanel("checkout");
        });

        add(mainPanel, BorderLayout.CENTER);
        switchPanel("home");
        setVisible(true);
    }

    private JButton createNavButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(null);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setForeground(new Color(50, 50, 50));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // subtle hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setForeground(new Color(20, 20, 20));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setForeground(new Color(50, 50, 50));
            }
        });

        return btn;
    }

    public void switchPanel(String name) {
        CardLayout cl = (CardLayout) mainPanel.getLayout();
        cl.show(mainPanel, name);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainWindow::new);
    }
}

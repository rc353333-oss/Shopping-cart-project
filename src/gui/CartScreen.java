package gui;

import model.Product;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CartScreen extends JFrame {

    public CartScreen(String customerName) {
        setTitle("🛒 My Cart");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Background color
        getContentPane().setBackground(new Color(240, 248, 255)); // light blue background

        // Check if cart is empty
        if (ProductListScreen.cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "🛍️ Your cart is empty!");
            new CustomerDashboard(customerName);
            dispose();
            return;
        }

        // Main panel for product list
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(240, 248, 255));

        double total = 0;
        for (Product p : ProductListScreen.cart) {
            JPanel itemPanel = new JPanel(new BorderLayout());
            itemPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            itemPanel.setBackground(Color.WHITE);
            itemPanel.setMaximumSize(new Dimension(450, 80));
            itemPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));

            JLabel nameLabel = new JLabel(p.getName());
            nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

            JLabel priceLabel = new JLabel("₹ " + p.getPrice());
            priceLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            priceLabel.setHorizontalAlignment(SwingConstants.RIGHT);

            itemPanel.add(nameLabel, BorderLayout.WEST);
            itemPanel.add(priceLabel, BorderLayout.EAST);

            mainPanel.add(itemPanel);
            total += p.getPrice();
        }

        // Scroll pane for items
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setBackground(new Color(240, 248, 255));

        // Total + Checkout section
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(220, 235, 250));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel totalLabel = new JLabel("Total: ₹ " + total);
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JButton checkoutBtn = new JButton("Proceed to Checkout");
        checkoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        checkoutBtn.setBackground(new Color(0, 153, 255));
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setFocusPainted(false);
        checkoutBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Hover effect
        checkoutBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                checkoutBtn.setBackground(new Color(0, 123, 255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                checkoutBtn.setBackground(new Color(0, 153, 255));
            }
        });

        double finalTotal = total;
        checkoutBtn.addActionListener(e -> {
            new CheckoutScreen(customerName, finalTotal);
            dispose();
        });

        bottomPanel.add(totalLabel, BorderLayout.WEST);
        bottomPanel.add(checkoutBtn, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}

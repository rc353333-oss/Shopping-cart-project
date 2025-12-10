package gui;

import javax.swing.*;
import java.awt.*;

public class CustomerDashboard extends JFrame {

    public CustomerDashboard(String customerName) {
        setTitle("Customer Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.LIGHT_GRAY);

        JLabel title = new JLabel("🛒 Welcome, " + customerName + "!", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(new Color(0, 51, 102));

        JButton startShoppingBtn = new JButton("Start Shopping");
        JButton viewCartBtn = new JButton("View Cart");

        startShoppingBtn.addActionListener(e -> {
            System.out.println("Start Shopping button clicked!");
            new ProductListScreen(customerName);
            dispose();
        });

        viewCartBtn.addActionListener(e -> {
            System.out.println("View Cart button clicked!");
            new CartScreen(customerName);
            dispose();
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startShoppingBtn);
        buttonPanel.add(viewCartBtn);
        buttonPanel.setOpaque(false);

        setLayout(new BorderLayout());
        add(title, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }
}

package gui;

import model.Product;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ProductListScreen extends JFrame {
    public static ArrayList<Product> cart = new ArrayList<>();

    public ProductListScreen(String customerName) {
        setTitle("Browse Products");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new LoginScreen.GradientPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Welcome, " + customerName + "!", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        mainPanel.add(title, BorderLayout.NORTH);

        Product[] products = {
            new Product("Laptop", 50000, 1, "Laptop.jpg", "Powerful i7 laptop for work and gaming"),
            new Product("iPhone", 12000, 1, "iphone-card-40-17-202509_FMT_WHH.jpeg", "Latest iPhone with A16 Bionic"),
            new Product("Smart Watch", 2000, 1, "653dca4638b3b6351c03b03e-smart-watch-for-android-and-iphone.jpg", "Track your health and stay connected"),
            new Product("Headphones", 3500, 1, "610ub5kytVL.jpg", "Noise-cancelling over-ear headphones")
        };

        JPanel listPanel = new JPanel(new GridLayout(0, 2, 15, 15));
        listPanel.setOpaque(false);

        for (Product p : products) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true));

            JLabel nameLabel = new JLabel(p.getName() + " – Rs " + p.getPrice(), SwingConstants.CENTER);
            nameLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

            java.net.URL imageURL = getClass().getClassLoader().getResource(p.getImagePath());
            JLabel imageLabel = (imageURL != null)
                    ? new JLabel(new ImageIcon(new ImageIcon(imageURL).getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH)))
                    : new JLabel("No Image", SwingConstants.CENTER);

            JButton detailsBtn = new JButton("View Details");
            JButton addBtn = new JButton("Add to Cart");
            styleButton(addBtn);
            styleButton(detailsBtn);

            detailsBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, p.getDescription(), p.getName(), JOptionPane.INFORMATION_MESSAGE));
            addBtn.addActionListener(e -> {
                cart.add(p);
                JOptionPane.showMessageDialog(this, p.getName() + " added to cart!");
                updateStatus();
            });

            JPanel btnPanel = new JPanel();
            btnPanel.add(detailsBtn);
            btnPanel.add(addBtn);

            card.add(nameLabel, BorderLayout.NORTH);
            card.add(imageLabel, BorderLayout.CENTER);
            card.add(btnPanel, BorderLayout.SOUTH);
            listPanel.add(card);
        }

        JButton goToCartBtn = new JButton("🛍️ Go to Cart");
        styleButton(goToCartBtn);
        goToCartBtn.addActionListener(e -> {
            new CartScreen(customerName);
            dispose();
        });

        JLabel status = new JLabel("🛒 Items in Cart: " + cart.size(), SwingConstants.RIGHT);
        status.setFont(new Font("SansSerif", Font.PLAIN, 14));
        status.setOpaque(true);
        status.setBackground(Color.DARK_GRAY);
        status.setForeground(Color.WHITE);
        status.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        mainPanel.add(new JScrollPane(listPanel), BorderLayout.CENTER);
        mainPanel.add(goToCartBtn, BorderLayout.SOUTH);
        add(mainPanel, BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(100, 181, 246));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(new Color(33, 150, 243));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(new Color(100, 181, 246));
            }
        });
    }

    private void updateStatus() {
        // You can refresh the cart count if you keep a status JLabel as a class variable
    }
}

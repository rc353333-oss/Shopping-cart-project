package gui;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class CheckoutScreen extends JFrame {

    public CheckoutScreen(String customerName, double total) {
        setTitle("Checkout - Secure Payment");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 🎨 Gradient background using a custom panel
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(224, 247, 250);
                Color color2 = new Color(179, 229, 252);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(new BoxLayout(backgroundPanel, BoxLayout.Y_AXIS));
        backgroundPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // 🧾 Title
        JLabel title = new JLabel("💳 Checkout", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(25, 118, 210));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Complete your payment securely", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitle.setForeground(new Color(70, 70, 70));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        backgroundPanel.add(title);
        backgroundPanel.add(Box.createVerticalStrut(5));
        backgroundPanel.add(subtitle);
        backgroundPanel.add(Box.createVerticalStrut(20));

        // 💰 Total
        JLabel totalLabel = new JLabel("Total Amount: ₹ " + total);
        totalLabel.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 20));
        totalLabel.setForeground(new Color(33, 33, 33));
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        backgroundPanel.add(totalLabel);
        backgroundPanel.add(Box.createVerticalStrut(20));

        // 💵 Payment options
        JLabel paymentLabel = new JLabel("Select Payment Method:");
        paymentLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        paymentLabel.setForeground(new Color(0, 102, 204));
        paymentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] methods = {
            "💵 Cash on Delivery",
            "💳 Credit / Debit Card",
            "📱 UPI (Google Pay / PhonePe)",
            "🏦 Net Banking"
        };
        JComboBox<String> paymentBox = new JComboBox<>(methods);
        paymentBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        paymentBox.setMaximumSize(new Dimension(250, 35));
        paymentBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        paymentBox.setBackground(Color.WHITE);

        backgroundPanel.add(paymentLabel);
        backgroundPanel.add(Box.createVerticalStrut(10));
        backgroundPanel.add(paymentBox);
        backgroundPanel.add(Box.createVerticalStrut(25));

        // 🟢 Confirm Button
        JButton payBtn = new JButton("Confirm & Pay");
        payBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        payBtn.setBackground(new Color(25, 118, 210));
        payBtn.setForeground(Color.WHITE);
        payBtn.setFocusPainted(false);
        payBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        payBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        payBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        payBtn.addActionListener(e -> {
            int orderId = new Random().nextInt(90000) + 10000;
            JOptionPane.showMessageDialog(this,
                "✅ Order Confirmed!\n\n"
                + "Order ID: ORD" + orderId
                + "\nAmount Paid: ₹" + total
                + "\nPayment Mode: " + paymentBox.getSelectedItem()
                + "\n\n🎉 Thank you for shopping with us, " + customerName + "!",
                "Order Successful", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        });

        backgroundPanel.add(payBtn);
        backgroundPanel.add(Box.createVerticalStrut(15));

        JLabel footer = new JLabel("🛍️ Safe • Fast • Secure", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        footer.setForeground(new Color(100, 100, 100));
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);
        backgroundPanel.add(footer);

        add(backgroundPanel);
        setVisible(true);
    }
}

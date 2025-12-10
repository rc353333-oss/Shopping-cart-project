package gui;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class OrderConfirmationScreen extends JFrame {

    public OrderConfirmationScreen(String customerName, double amount, String paymentMethod) {
        setTitle("Order Confirmation");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        // Random Order ID and estimated delivery
        int orderId = new Random().nextInt(999999);
        String deliveryDate = "Expected Delivery: " + (3 + new Random().nextInt(4)) + " days";

        JLabel thankYouLabel = new JLabel("🎉 Thank You for Your Purchase, " + customerName + "!", SwingConstants.CENTER);
        thankYouLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        thankYouLabel.setForeground(new Color(0, 102, 51));

        JTextArea details = new JTextArea(
            "\nOrder ID: ORD" + orderId +
            "\nAmount Paid: Rs " + amount +
            "\nPayment Method: " + paymentMethod +
            "\n" + deliveryDate +
            "\n\nYour items are being packed and will be shipped soon."
        );
        details.setEditable(false);
        details.setFont(new Font("SansSerif", Font.PLAIN, 14));
        details.setBackground(Color.WHITE);

        JButton trackOrderBtn = new JButton("Track My Order");
        JButton backToHomeBtn = new JButton("Back to Home");

        // Track Order → shows progress bar animation
        trackOrderBtn.addActionListener(e -> showTrackingDialog());

        // Back to Home → returns to dashboard
        backToHomeBtn.addActionListener(e -> {
            new CustomerDashboard(customerName);
            dispose();
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(trackOrderBtn);
        buttonPanel.add(backToHomeBtn);
        buttonPanel.setOpaque(false);

        setLayout(new BorderLayout());
        add(thankYouLabel, BorderLayout.NORTH);
        add(details, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void showTrackingDialog() {
        JDialog trackingDialog = new JDialog(this, "Order Tracking", true);
        trackingDialog.setSize(400, 200);
        trackingDialog.setLocationRelativeTo(this);
        trackingDialog.setLayout(new BorderLayout());

        JLabel status = new JLabel("Order in Transit...", SwingConstants.CENTER);
        status.setFont(new Font("SansSerif", Font.BOLD, 16));

        JProgressBar progress = new JProgressBar(0, 100);
        progress.setValue(0);
        progress.setStringPainted(true);

        trackingDialog.add(status, BorderLayout.NORTH);
        trackingDialog.add(progress, BorderLayout.CENTER);

        new Thread(() -> {
            for (int i = 0; i <= 100; i += 5) {
                progress.setValue(i);
                try {
                    Thread.sleep(150);
                } catch (InterruptedException ignored) {}
            }
            status.setText("✅ Delivered Successfully!");
        }).start();

        trackingDialog.setVisible(true);
    }
}

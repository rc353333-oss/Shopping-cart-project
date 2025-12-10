package gui;

import javax.swing.*;
import java.awt.*;

public class LoginScreen extends JFrame {

    public LoginScreen() {
        setTitle("Shopping Cart Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new GradientPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel title = new JLabel("Welcome to MyCart", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.DARK_GRAY);

        JTextField nameField = new JTextField();
        JButton startShoppingBtn = new JButton("Start Shopping 🛒");
        styleButton(startShoppingBtn);

        startShoppingBtn.addActionListener(e -> {
            new ProductListScreen(nameField.getText());
            dispose();
        });

        panel.add(title);
        panel.add(new JLabel("Enter your name:", SwingConstants.CENTER));
        panel.add(nameField);
        panel.add(startShoppingBtn);

        add(panel);
        setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(100, 181, 246));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 16));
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

    // 🎨 Gradient background panel
    static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            GradientPaint gp = new GradientPaint(0, 0, new Color(227, 242, 253),
                    0, getHeight(), new Color(187, 222, 251));
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}

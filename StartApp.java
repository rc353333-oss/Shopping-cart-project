import gui.LoginScreen;

public class StartApp {
public static void main(String[] args){
// Use the system look and feel for a more native appearance
try {
javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
} catch (Exception ignored) {}

javax.swing.SwingUtilities.invokeLater(() -> new LoginScreen());
}
}
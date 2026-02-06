import javax.swing.*;
import java.awt.*;

public class LoginApp {

    // Hardcoded credentials (you can change these)
    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "1234";

    public static void main(String[] args) {
        int attemptsLeft = 3;

        while (attemptsLeft > 0) {
            String username = promptUsername();

            // If user canceled
            if (username == null) {
                showMessage("Login cancelled.");
                return;
            }

            char[] passwordChars = promptPassword(); // masked as '*' while typing
            if (passwordChars == null) {
                showMessage("Login cancelled.");
                return;
            }

            String password = new String(passwordChars);

            // Validate
            if (VALID_USERNAME.equals(username) && VALID_PASSWORD.equals(password)) {
                showMessage("✅ Login successful!\nComment: Correct username and password.");
                return;
            } else {
                attemptsLeft--;

                if (attemptsLeft > 0) {
                    showMessage(
                            "❌ Login failed!\n" +
                                    "Comment: Incorrect username or password.\n" +
                                    "Attempts left: " + attemptsLeft);
                } else {
                    showMessage(
                            "🚫 Account locked!\n" +
                                    "Comment: You entered wrong credentials 3 times.\n" +
                                    "Please contact the administrator.");
                }
            }
        }
    }

    private static String promptUsername() {
        return JOptionPane.showInputDialog(
                null,
                "Enter Username:",
                "Login",
                JOptionPane.QUESTION_MESSAGE);
    }

    private static char[] promptPassword() {
        JPasswordField passwordField = new JPasswordField(15);
        passwordField.setEchoChar('*'); // IMPORTANT: shows * while typing

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.add(new JLabel("Enter Password:"), BorderLayout.NORTH);
        panel.add(passwordField, BorderLayout.CENTER);

        int result = JOptionPane.showConfirmDialog(
                null,
                panel,
                "Login",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            return passwordField.getPassword();
        }
        return null; // canceled
    }

    private static void showMessage(String message) {
        JOptionPane.showMessageDialog(
                null,
                message,
                "Login Result",
                JOptionPane.INFORMATION_MESSAGE);
    }
}

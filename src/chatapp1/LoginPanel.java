/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapp1;

/**
 *
 * @author RC_Student_lab
 */
import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {

    private JTextField loginUsernameField;
    private JPasswordField loginPasswordField;
    private JButton loginButton;
    private JButton switchToRegisterButton;

    private final Color SHOCKING_NAVY_BLUE = new Color(0, 38, 77);

    // Listener interface to notify MainApp about login attempts or switch request
    public interface LoginListener {
        void onLoginAttempt(String username, String password);
        void onSwitchToRegister();
    }

    private LoginListener listener;

    public LoginPanel(LoginListener listener) {
        this.listener = listener;
        initUI();
    }

    private void initUI() {
        setBackground(SHOCKING_NAVY_BLUE);
        setLayout(null);

        JLabel titleLabel = new JLabel("Login");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("New Times Roman", Font.BOLD, 24));
        titleLabel.setBounds(160, 30, 80, 30);
        add(titleLabel);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setBounds(50, 90, 100, 25);
        add(usernameLabel);

        loginUsernameField = new JTextField();
        loginUsernameField.setBounds(150, 90, 180, 25);
        add(loginUsernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setBounds(50, 130, 100, 25);
        add(passwordLabel);

        loginPasswordField = new JPasswordField();
        loginPasswordField.setBounds(150, 130, 180, 25);
        add(loginPasswordField);

        loginButton = new JButton("Login");
        loginButton.setBounds(150, 180, 100, 30);
        add(loginButton);

        switchToRegisterButton = new JButton("New User? Register");
        switchToRegisterButton.setBounds(120, 220, 160, 25);
        add(switchToRegisterButton);

        loginButton.addActionListener(e -> {
            if (listener != null) {
                String username = loginUsernameField.getText().trim();
                String password = new String(loginPasswordField.getPassword());
                listener.onLoginAttempt(username, password);
            }
        });

        switchToRegisterButton.addActionListener(e -> {
            if (listener != null) listener.onSwitchToRegister();
        });
    }

    public void clearFields() {
        loginUsernameField.setText("");
        loginPasswordField.setText("");
    }
}
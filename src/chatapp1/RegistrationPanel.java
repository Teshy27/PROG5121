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
import java.util.regex.*;

public class RegistrationPanel extends JPanel {

    private JTextField regUsernameField;
    private JPasswordField regPasswordField;
    private JTextField regCellphoneField;
    private JButton registerButton;
    private JButton switchToLoginButton;

    private final Color SHOCKING_NAVY_BLUE = new Color(0, 38, 77);

    // Listener interface to notify MainApp about registration success or switch request
    public interface RegistrationListener {
        void onRegistrationSuccess(UserCredentials user);
        void onSwitchToLogin();
    }

    private RegistrationListener listener;

    public RegistrationPanel(RegistrationListener listener) {
        this.listener = listener;
        initUI();
    }

    private void initUI() {
        setBackground(SHOCKING_NAVY_BLUE);
        setLayout(null);

        JLabel titleLabel = new JLabel("Register");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(140, 10, 120, 30);
        add(titleLabel);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setBounds(50, 60, 100, 25);
        add(usernameLabel);

        regUsernameField = new JTextField();
        regUsernameField.setBounds(150, 60, 180, 25);
        add(regUsernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setBounds(50, 100, 100, 25);
        add(passwordLabel);

        regPasswordField = new JPasswordField();
        regPasswordField.setBounds(150, 100, 180, 25);
        add(regPasswordField);

        JLabel cellphoneLabel = new JLabel("Cellphone:");
        cellphoneLabel.setForeground(Color.WHITE);
        cellphoneLabel.setBounds(50, 140, 100, 25);
        add(cellphoneLabel);

        regCellphoneField = new JTextField();
        regCellphoneField.setBounds(150, 140, 180, 25);
        add(regCellphoneField);

        registerButton = new JButton("Register");
        registerButton.setBounds(150, 190, 100, 30);
        add(registerButton);

        switchToLoginButton = new JButton("Already Registered? Login");
        switchToLoginButton.setBounds(100, 230, 200, 25);
        add(switchToLoginButton);

        registerButton.addActionListener(e -> handleRegistration());
        switchToLoginButton.addActionListener(e -> {
            if (listener != null) listener.onSwitchToLogin();
        });
    }

    private boolean validateUsername(String username) {
        if (username == null) return false;
        if (username.length() > 5) return false;
        return username.contains("_");
    }

    private boolean validatePassword(String password) {
        if (password == null || password.length() < 8) return false;

        Pattern upperCasePat = Pattern.compile("[A-Z]");
        Pattern digitPat = Pattern.compile("[0-9]");
        Pattern specialCharPat = Pattern.compile("[^a-zA-Z0-9]");

        return upperCasePat.matcher(password).find() &&
               digitPat.matcher(password).find() &&
               specialCharPat.matcher(password).find();
    }

    private boolean validateCellphone(String cellphone) {
        if (cellphone == null) return false;
        if (!cellphone.startsWith("+")) return false;

        String digitsOnly = cellphone.substring(1);
        if (!digitsOnly.matches("\\d+")) return false;

        return digitsOnly.length() <= 10;
    }

    private void handleRegistration() {
        String username = regUsernameField.getText().trim();
        String password = new String(regPasswordField.getPassword());
        String cellphone = regCellphoneField.getText().trim();

        if (!validateUsername(username)) {
            JOptionPane.showMessageDialog(this,
                    "Username must contain an underscore and be no more than 5 characters long.",
                    "Invalid Username",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!validatePassword(password)) {
            JOptionPane.showMessageDialog(this,
                    "Password must be at least 8 characters long, contain a capital letter, a number, and a special character.",
                    "Invalid Password",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!validateCellphone(cellphone)) {
            JOptionPane.showMessageDialog(this,
                    "Cellphone number must start with international country code (+) and contain no more than 10 digits after the code.",
                    "Invalid Cellphone Number",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        UserCredentials user = new UserCredentials(username, password, cellphone);

        JOptionPane.showMessageDialog(this,
                "Registration successful!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);

        clearFields();

        if (listener != null) {
            listener.onRegistrationSuccess(user);
        }
    }

    private void clearFields() {
        regUsernameField.setText("");
        regPasswordField.setText("");
        regCellphoneField.setText("");
    }
}
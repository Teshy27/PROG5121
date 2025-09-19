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

public class MainApp extends JFrame implements RegistrationPanel.RegistrationListener, LoginPanel.LoginListener {

    private UserCredentials registeredUser  = null;

    private RegistrationPanel registrationPanel;
    private LoginPanel loginPanel;

    public MainApp() {
        setTitle("Login and Registration");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        registrationPanel = new RegistrationPanel(this);
        loginPanel = new LoginPanel(this);

        setContentPane(registrationPanel);
    }

    @Override
    public void onRegistrationSuccess(UserCredentials user) {
        this.registeredUser  = user;
        switchToLogin();
    }

    @Override
    public void onSwitchToLogin() {
        switchToLogin();
    }

    @Override
    public void onLoginAttempt(String username, String password) {
        if (registeredUser  == null) {
            JOptionPane.showMessageDialog(this,
                    "No registered user found. Please register first.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (username.equals(registeredUser .getUsername()) && password.equals(registeredUser .getPassword())) {
            JOptionPane.showMessageDialog(this,
                    "Login successful!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            loginPanel.clearFields();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Incorrect username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void onSwitchToRegister() {
        switchToRegister();
    }

    private void switchToLogin() {
        setContentPane(loginPanel);
        revalidate();
        repaint();
    }

    private void switchToRegister() {
        setContentPane(registrationPanel);
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainApp app = new MainApp();
            app.setVisible(true);
        });
    }
}

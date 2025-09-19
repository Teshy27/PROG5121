/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */



/**
 *
 * @author RC_Student_lab
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginTest extends JFrame {
    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName = "Lithemba";
    private String lastName = "27";
    private boolean isRegistered = false;

    // UI Components
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField phoneField;
    private JTextArea outputArea;
    private JButton registerButton;
    private JButton loginButton;
    private JButton runTestsButton;

    public LoginTest() {
        createUI();
        setTitle("Login System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void createUI() {
        setLayout(new BorderLayout(10, 10));

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        inputPanel.add(usernameField);

        inputPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        inputPanel.add(passwordField);

        inputPanel.add(new JLabel("Phone Number:"));
        phoneField = new JTextField();
        inputPanel.add(phoneField);

        inputPanel.add(new JLabel(""));
        JPanel buttonPanel = new JPanel(new FlowLayout());
        registerButton = new JButton("Register");
        loginButton = new JButton("Login");
        runTestsButton = new JButton("Run Tests");
        buttonPanel.add(registerButton);
        buttonPanel.add(loginButton);
        buttonPanel.add(runTestsButton);
        inputPanel.add(buttonPanel);

        add(inputPanel, BorderLayout.NORTH);

        // Output area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.CENTER);

        // Add action listeners
        registerButton.addActionListener(e -> registerUser());
        loginButton.addActionListener(e -> loginUser());
        runTestsButton.addActionListener(e -> runTests());
    }

    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        if (password.length() < 8) return false;
        
        boolean hasCapital = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasCapital = true;
            if (Character.isDigit(c)) hasDigit = true;
            if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        
        return hasCapital && hasDigit && hasSpecial;
    }

    public boolean checkCellPhoneNumber(String cellPhoneNumber) {
        return cellPhoneNumber.startsWith("+27") && cellPhoneNumber.length() == 12;
    }

    public String registerUser(String username, String password, String cellPhoneNumber) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
        if (!checkCellPhoneNumber(cellPhoneNumber)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
        this.isRegistered = true;
        
        return "Username successfully captured.";
    }

    public boolean loginUser(String username, String password) {
        return isRegistered && this.username.equals(username) && this.password.equals(password);
    }

    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    private void registerUser() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String phone = phoneField.getText();
        
        String result = registerUser(username, password, phone);
        outputArea.append("REGISTRATION: " + result + "\n");
    }

    private void loginUser() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        
        String result = returnLoginStatus(username, password);
        outputArea.append("LOGIN: " + result + "\n");
    }

    private void runTests() {
        outputArea.append("\n--- RUNNING TESTS ---\n");
        
        // Test 1: Check valid username
        boolean test1 = checkUserName("kyl_1");
        outputArea.append("Test 1 - Valid username: " + (test1 ? "PASS" : "FAIL") + "\n");
        
        // Test 2: Check invalid username
        boolean test2 = !checkUserName("kyle!!!!!!!");
        outputArea.append("Test 2 - Invalid username: " + (test2 ? "PASS" : "FAIL") + "\n");
        
        // Test 3: Check valid password
        boolean test3 = checkPasswordComplexity("Ch&&sec@ke99!");
        outputArea.append("Test 3 - Valid password: " + (test3 ? "PASS" : "FAIL") + "\n");
        
        // Test 4: Check invalid password
        boolean test4 = !checkPasswordComplexity("password");
        outputArea.append("Test 4 - Invalid password: " + (test4 ? "PASS" : "FAIL") + "\n");
        
        // Test 5: Check valid phone number
        boolean test5 = checkCellPhoneNumber("+27683017319");
        outputArea.append("Test 5 - Valid phone: " + (test5 ? "PASS" : "FAIL") + "\n");
        
        // Test 6: Check invalid phone number
        boolean test6 = !checkCellPhoneNumber("0683017319");
        outputArea.append("Test 6 - Invalid phone: " + (test6 ? "PASS" : "FAIL") + "\n");
        
        // Test 7: Register with valid details
        String test7 = registerUser("tee_27", "Ch&&sec@ke99!", "+27683017319");
        boolean test7Pass = test7.equals("Username successfully captured.");
        outputArea.append("Test 7 - Valid registration: " + (test7Pass ? "PASS" : "FAIL") + "\n");
        
        // Test 8: Login with correct details
        boolean test8 = loginUser("tee_27", "Ch&&sec@ke99!");
        outputArea.append("Test 8 - Valid login: " + (test8 ? "PASS" : "FAIL") + "\n");
        
        // Test 9: Login with incorrect details
        boolean test9 = !loginUser("tee_27", "wrongpassword");
        outputArea.append("Test 9 - Invalid login: " + (test9 ? "PASS" : "FAIL") + "\n");
        
        outputArea.append("--- TESTS COMPLETED ---\n\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginTest().setVisible(true);
        });
    }
}
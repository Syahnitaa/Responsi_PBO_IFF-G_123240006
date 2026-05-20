package View;

import Controller.LoginController;
import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private LoginController controller;
    
    public LoginView() {
        controller = new LoginController(this);
        init();
    }
    
    private void init() {
        setTitle("Login - Transportasi");
        setSize(350, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 5, 5, 5);
        
        // ========== JUDUL LOGIN SISTEM ==========
        JLabel titleLabel = new JLabel("LOGIN SISTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        g.gridx = 0;
        g.gridy = 0;
        g.gridwidth = 2;
        panel.add(titleLabel, g);
        
        // Spacing
        g.gridy = 1;
        panel.add(Box.createVerticalStrut(10), g);
        
        // ========== USERNAME ==========
        g.gridwidth = 1;
        g.gridy = 2;
        g.gridx = 0;
        panel.add(new JLabel("Username:"), g);
        g.gridx = 1;
        txtUsername = new JTextField(15);
        panel.add(txtUsername, g);
        
        // ========== PASSWORD ==========
        g.gridy = 3;
        g.gridx = 0;
        panel.add(new JLabel("Password:"), g);
        g.gridx = 1;
        txtPassword = new JPasswordField(15);
        panel.add(txtPassword, g);
        
        // ========== BUTTON LOGIN ==========
        g.gridy = 4;
        g.gridx = 0;
        g.gridwidth = 2;
        btnLogin = new JButton("Login");
        panel.add(btnLogin, g);
        
        btnLogin.addActionListener(e -> controller.login());
        
        add(panel);
    }
    
    public String getUsername() { return txtUsername.getText(); }
    public String getPassword() { return new String(txtPassword.getPassword()); }
    public void showMessage(String msg) { JOptionPane.showMessageDialog(this, msg); }
    public void onLoginSuccess(String username) { 
        new MenuView(username).setVisible(true); 
        dispose(); 
    }
}
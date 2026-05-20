package View;

import javax.swing.*;
import java.awt.*;

public class MenuView extends JFrame {
    private String username;
    
    public MenuView(String username) {
        this.username = username;
        init();
    }
    
    private void init() {
        setTitle("Menu Utama");
        setSize(350, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 10, 10, 10);
        
        JLabel lblWelcome = new JLabel("Selamat Datang, " + username + "!");
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 14));
        g.gridx = 0; g.gridy = 0;
        panel.add(lblWelcome, g);
        
        JButton btnKendaraan = new JButton("Data Kendaraan");
        btnKendaraan.setPreferredSize(new Dimension(180, 35));
        g.gridy = 1;
        panel.add(btnKendaraan, g);
        
        JButton btnSopir = new JButton("Data Sopir");
        btnSopir.setPreferredSize(new Dimension(180, 35));
        g.gridy = 2;
        panel.add(btnSopir, g);
        
        JButton btnLogout = new JButton("Logout");
        btnLogout.setPreferredSize(new Dimension(180, 35));
        g.gridy = 3;
        panel.add(btnLogout, g);
        
        btnKendaraan.addActionListener(e -> new KendaraanView().setVisible(true));
        btnSopir.addActionListener(e -> new SopirView().setVisible(true));
        btnLogout.addActionListener(e -> {
            new LoginView().setVisible(true);
            dispose();
        });
        
        add(panel);
    }
}
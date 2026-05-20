package Controller;

import View.LoginView;
import DAO.UserDAO;

public class LoginController {
    private LoginView view;
    private UserDAO userDAO;
    
    public LoginController(LoginView view) {
        this.view = view;
        this.userDAO = new UserDAO();
    }
    
    public void login() {
        String username = view.getUsername();
        String password = view.getPassword();
        
        if (username.isEmpty() || password.isEmpty()) {
            view.showMessage("Username dan password tidak boleh kosong!");
            return;
        }
        
        if (userDAO.validateUser(username, password)) {
            view.onLoginSuccess(username);
        } else {
            view.showMessage("Username atau password salah!");
        }
    }
}
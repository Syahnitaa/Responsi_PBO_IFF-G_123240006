package Controller;

import View.SopirView;
import DAO.SopirDAO;
import Model.Sopir;
import java.util.List;

public class SopirController {
    private SopirDAO sopirDAO;
    private SopirView view;
    
    public SopirController(SopirView view) {
        this.view = view;
        this.sopirDAO = new SopirDAO();
    }
    
    public List<Sopir> getAllSopir() {
        return sopirDAO.getAllSopir();
    }
    
    public void addSopir(Sopir s) {
        sopirDAO.addSopir(s);
        view.loadData();
    }
    
    public void updateSopir(Sopir s) {
        sopirDAO.updateSopir(s);
        view.loadData();
    }
    
    public void deleteSopir(int id) {
        sopirDAO.deleteSopir(id);
        view.loadData();
    }
    
    public List<Sopir> searchSopir(String keyword) {
        if (keyword.isEmpty()) {
            return getAllSopir();
        }
        return sopirDAO.searchSopir(keyword);
    }
}
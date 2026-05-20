package Controller;

import View.KendaraanView;
import DAO.KendaraanDAO;
import Model.Kendaraan;
import java.util.List;

public class KendaraanController {
    private KendaraanDAO kendaraanDAO;
    private KendaraanView view;
    
    public KendaraanController(KendaraanView view) {
        this.view = view;
        this.kendaraanDAO = new KendaraanDAO();
    }
    
    public List<Kendaraan> getAllKendaraan() {
        return kendaraanDAO.getAllKendaraan();
    }
    
    public void addKendaraan(Kendaraan k) {
        kendaraanDAO.addKendaraan(k);
        view.loadData();
    }
    
    public void updateKendaraan(Kendaraan k) {
        kendaraanDAO.updateKendaraan(k);
        view.loadData();
    }
    
    public void deleteKendaraan(int id) {
        kendaraanDAO.deleteKendaraan(id);
        view.loadData();
    }
    
    public List<Kendaraan> searchKendaraan(String keyword) {
        if (keyword.isEmpty()) {
            return getAllKendaraan();
        }
        return kendaraanDAO.searchKendaraan(keyword);
    }
}
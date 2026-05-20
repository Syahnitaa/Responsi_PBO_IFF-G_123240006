package View;

import Controller.KendaraanController;
import Model.Kendaraan;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class KendaraanView extends JFrame {
    private JTable table;
    private DefaultTableModel tm;
    private JTextField txtCari;
    private KendaraanController controller;
    
    public KendaraanView() {
        controller = new KendaraanController(this);
        init();
        loadData();
    }
    
    private void init() {
        setTitle("Data Kendaraan");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        tm = new DefaultTableModel(new String[]{"ID", "Plat Nomor", "Jenis", "Merk"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tm);
        
        // Panel Atas (Search + Refresh)
        JPanel panelAtas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelAtas.add(new JLabel("Cari:"));
        txtCari = new JTextField(15);
        panelAtas.add(txtCari);
        JButton btnCari = new JButton("Cari");
        panelAtas.add(btnCari);
        JButton btnRefresh = new JButton("Refresh");
        panelAtas.add(btnRefresh);
        
        // Panel Bawah (Tambah, Edit, Hapus, Kembali)
        JPanel panelBawah = new JPanel();
        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");
        JButton btnKembali = new JButton("Kembali");
        
        panelBawah.add(btnTambah);
        panelBawah.add(btnEdit);
        panelBawah.add(btnHapus);
        panelBawah.add(btnKembali);
        
        setLayout(new BorderLayout());
        add(panelAtas, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);
        
        // Events
        btnTambah.addActionListener(e -> showTambahDialog());
        btnEdit.addActionListener(e -> showEditDialog());
        btnHapus.addActionListener(e -> hapus());
        btnRefresh.addActionListener(e -> loadData());
        btnCari.addActionListener(e -> cari());
        btnKembali.addActionListener(e -> dispose());
    }
    
    public void loadData() {
        List<Kendaraan> list = controller.getAllKendaraan();
        tm.setRowCount(0);
        for (Kendaraan k : list) {
            tm.addRow(new Object[]{k.getId(), k.getPlatNomor(), k.getJenis(), k.getMerk()});
        }
    }
    
    private void cari() {
        String keyword = txtCari.getText().trim();
        List<Kendaraan> list = controller.searchKendaraan(keyword);
        tm.setRowCount(0);
        for (Kendaraan k : list) {
            tm.addRow(new Object[]{k.getId(), k.getPlatNomor(), k.getJenis(), k.getMerk()});
        }
    }
    
    private int getIdSelected() {
        int row = table.getSelectedRow();
        return row >= 0 ? (int) tm.getValueAt(row, 0) : -1;
    }
    
    private void showTambahDialog() {
        JTextField plat = new JTextField();
        JTextField merk = new JTextField();
        String[] jenis = {"Truk", "Pick-up", "Van"};
        JComboBox<String> cbJenis = new JComboBox<>(jenis);
        
        Object[] form = {"Plat Nomor:", plat, "Jenis:", cbJenis, "Merk:", merk};
        int opt = JOptionPane.showConfirmDialog(this, form, "Tambah Kendaraan", JOptionPane.OK_CANCEL_OPTION);
        
        if (opt == JOptionPane.OK_OPTION) {
            if (plat.getText().trim().isEmpty() || merk.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field harus diisi!");
            } else {
                Kendaraan k = new Kendaraan(0, plat.getText(), (String) cbJenis.getSelectedItem(), merk.getText());
                controller.addKendaraan(k);
                JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan!");
            }
        }
    }
    
    private void showEditDialog() {
        int id = getIdSelected();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit!");
            return;
        }
        
        int row = table.getSelectedRow();
        String platLama = (String) tm.getValueAt(row, 1);
        String jenisLama = (String) tm.getValueAt(row, 2);
        String merkLama = (String) tm.getValueAt(row, 3);
        
        JTextField plat = new JTextField(platLama);
        JTextField merk = new JTextField(merkLama);
        String[] jenis = {"Truk", "Pick-up", "Van"};
        JComboBox<String> cbJenis = new JComboBox<>(jenis);
        cbJenis.setSelectedItem(jenisLama);
        
        Object[] form = {"Plat Nomor:", plat, "Jenis:", cbJenis, "Merk:", merk};
        int opt = JOptionPane.showConfirmDialog(this, form, "Edit Kendaraan", JOptionPane.OK_CANCEL_OPTION);
        
        if (opt == JOptionPane.OK_OPTION) {
            Kendaraan k = new Kendaraan(id, plat.getText(), (String) cbJenis.getSelectedItem(), merk.getText());
            controller.updateKendaraan(k);
            JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
        }
    }
    
    private void hapus() {
        int id = getIdSelected();
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            controller.deleteKendaraan(id);
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
        }
    }
}
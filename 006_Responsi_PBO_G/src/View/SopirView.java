package View;

import Controller.SopirController;
import Model.Sopir;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SopirView extends JFrame {
    private JTable table;
    private DefaultTableModel tm;
    private JTextField txtCari;
    private SopirController controller;
    
    public SopirView() {
        controller = new SopirController(this);
        init();
        loadData();
    }
    
    private void init() {
        setTitle("Data Sopir");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        tm = new DefaultTableModel(new String[]{"ID", "Nama Sopir", "No SIM", "No HP"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tm);
        
        JPanel panelAtas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelAtas.add(new JLabel("Cari:"));
        txtCari = new JTextField(15);
        panelAtas.add(txtCari);
        JButton btnCari = new JButton("Cari");
        panelAtas.add(btnCari);
        JButton btnRefresh = new JButton("Refresh");
        panelAtas.add(btnRefresh);
        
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
        
        btnTambah.addActionListener(e -> showTambahDialog());
        btnEdit.addActionListener(e -> showEditDialog());
        btnHapus.addActionListener(e -> hapus());
        btnRefresh.addActionListener(e -> loadData());
        btnCari.addActionListener(e -> cari());
        btnKembali.addActionListener(e -> dispose());
    }
    
    public void loadData() {
        List<Sopir> list = controller.getAllSopir();
        tm.setRowCount(0);
        for (Sopir s : list) {
            tm.addRow(new Object[]{s.getId(), s.getNama(), s.getNoSim(), s.getNoHp()});
        }
    }
    
    private void cari() {
        String keyword = txtCari.getText().trim();
        List<Sopir> list = controller.searchSopir(keyword);
        tm.setRowCount(0);
        for (Sopir s : list) {
            tm.addRow(new Object[]{s.getId(), s.getNama(), s.getNoSim(), s.getNoHp()});
        }
    }
    
    private int getIdSelected() {
        int row = table.getSelectedRow();
        return row >= 0 ? (int) tm.getValueAt(row, 0) : -1;
    }
    
    private void showTambahDialog() {
        JTextField nama = new JTextField();
        JTextField sim = new JTextField();
        JTextField hp = new JTextField();
        
        Object[] form = {"Nama Sopir:", nama, "No SIM:", sim, "No HP:", hp};
        int opt = JOptionPane.showConfirmDialog(this, form, "Tambah Sopir", JOptionPane.OK_CANCEL_OPTION);
        
        if (opt == JOptionPane.OK_OPTION) {
            if (nama.getText().trim().isEmpty() || sim.getText().trim().isEmpty() || hp.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field harus diisi!");
            } else {
                Sopir s = new Sopir(0, nama.getText(), sim.getText(), hp.getText());
                controller.addSopir(s);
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
        String namaLama = (String) tm.getValueAt(row, 1);
        String simLama = (String) tm.getValueAt(row, 2);
        String hpLama = (String) tm.getValueAt(row, 3);
        
        JTextField nama = new JTextField(namaLama);
        JTextField sim = new JTextField(simLama);
        JTextField hp = new JTextField(hpLama);
        
        Object[] form = {"Nama Sopir:", nama, "No SIM:", sim, "No HP:", hp};
        int opt = JOptionPane.showConfirmDialog(this, form, "Edit Sopir", JOptionPane.OK_CANCEL_OPTION);
        
        if (opt == JOptionPane.OK_OPTION) {
            Sopir s = new Sopir(id, nama.getText(), sim.getText(), hp.getText());
            controller.updateSopir(s);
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
            controller.deleteSopir(id);
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
        }
    }
}
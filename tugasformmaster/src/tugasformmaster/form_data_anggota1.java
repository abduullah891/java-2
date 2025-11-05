package tugasformmaster;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

    void setVisible(boolean b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

class FormDataAnggota1 extends JFrame {

    private JTextField txtNIS, txtNama;
    private JRadioButton rbLaki, rbPerempuan;
    private JComboBox<String> comboKelas, comboKompetensi;
    private JButton btnSimpan, btnBatal;
private void koneksi;{
conn = null;
        try{
            class.forName("com.mysql.cj.jdbc.Driver");
           conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_perpus_java","root","");
           
            }catch (exception){
                System.out.println("gagal koneksi database");
                
                }
            }
    public FormDataAnggota1() {
        
        connection.conn;
        setTitle("Form Data Anggota");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // hanya close form ini
        setLocationRelativeTo(null);

       try {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(173, 216, 230)); 
        add(panel);

        // Komponen NIS
        JLabel lblNIS = new JLabel("NIS");
        lblNIS.setBounds(20, 20, 80, 25);
        panel.add(lblNIS);

        txtNIS = new JTextField();
        txtNIS.setBounds(120, 20, 150, 25);
        panel.add(txtNIS);

        // Komponen Nama
        JLabel lblNama = new JLabel("NAMA SISWA");
        lblNama.setBounds(20, 60, 100, 25);
        panel.add(lblNama);

        txtNama = new JTextField();
        txtNama.setBounds(120, 60, 150, 25);
        panel.add(txtNama);

        // Komponen Jenis Kelamin
        JLabel lblJK = new JLabel("JENIS KELAMIN");
        lblJK.setBounds(20, 100, 100, 25);
        panel.add(lblJK);

        rbLaki = new JRadioButton("Laki-Laki");
        rbLaki.setBounds(120, 100, 100, 25);
        rbPerempuan = new JRadioButton("Perempuan");
        rbPerempuan.setBounds(220, 100, 120, 25);

        ButtonGroup groupJK = new ButtonGroup();
        groupJK.add(rbLaki);
        groupJK.add(rbPerempuan);

        panel.add(rbLaki);
        panel.add(rbPerempuan);

        // Komponen Kelas
        JLabel lblKelas = new JLabel("KELAS");
        lblKelas.setBounds(20, 140, 100, 25);
        panel.add(lblKelas);

        comboKelas = new JComboBox<>(new String[]{"Pilih kelas", "X", "XI", "XII"});
        comboKelas.setBounds(120, 140, 150, 25);
        panel.add(comboKelas);

        // Komponen Kompetensi
        JLabel lblKompetensi = new JLabel("KOMPETENSI");
        lblKompetensi.setBounds(20, 180, 100, 25);
        panel.add(lblKompetensi);

        comboKompetensi = new JComboBox<>(new String[]{"Pilih Kompetensi", "RPL", "TKJ", "DKV", "MM"});
        comboKompetensi.setBounds(120, 180, 150, 25);
        panel.add(comboKompetensi);

        // Tombol Simpan dan Batal
        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(120, 220, 100, 30);
        btnSimpan.setBackground(new Color(0, 255, 0));
        panel.add(btnSimpan);

        btnBatal = new JButton("Batal");
        btnBatal.setBounds(230, 220, 100, 30);
        btnBatal.setBackground(new Color(255, 0, 0));
        panel.add(btnBatal);

        // Event Listeners
        btnSimpan.addActionListener(e -> simpanData());
        btnBatal.addActionListener(e -> batalData());
    }

    private void simpanData() {
        }
        String nis = txtNIS.getText();
        String nama = txtNama.getText();
        String jk = rbLaki.isSelected() ? "Laki-Laki" : rbPerempuan.isSelected() ? "Perempuan" : "";
        String kelas = (String) comboKelas.getSelectedItem();
        String kompetensi = (String) comboKompetensi.getSelectedItem();

        // Validasi input
        if (nis.isEmpty() || nama.isEmpty() || jk.isEmpty() || 
            "Pilih kelas".equals(kelas) || "Pilih Kompetensi".equals(kompetensi)) {
            JOptionPane.showMessageDialog(this, 
                "Harap lengkapi semua data!", 
                "Peringatan", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Tampilkan konfirmasi
        JOptionPane.showMessageDialog(this,
                "Data Disimpan:\nNIS: " + nis +
                        "\nNama: " + nama +
                        "\nJenis Kelamin: " + jk +
                        "\nKelas: " + kelas +
                        "\nKompetensi: " + kompetensi);
        
        // TODO: Tambahkan kode untuk menyimpan ke database
        // simpanKeDatabase(nis, nama, jk, kelas, kompetensi);
    }

    private void batalData() {
        txtNIS.setText("");
        txtNama.setText("");
        rbLaki.setSelected(false);
        rbPerempuan.setSelected(false);
        comboKelas.setSelectedIndex(0);
        comboKompetensi.setSelectedIndex(0);
    }

    // Method untuk menyimpan ke database (contoh)
    private void simpanKeDatabase(String nis, String nama, String jk, String kelas, String kompetensi) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/perpustakaan", "username", "password");
            String sql = "INSERT INTO anggota (nis, nama, jenis_kelamin, kelas, kompetensi) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nis);
            pstmt.setString(2, nama);
            pstmt.setString(3, jk);
            pstmt.setString(4, kelas);
            pstmt.setString(5, kompetensi);
            pstmt.executeUpdate();
            pstmt.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error menyimpan ke database: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // Main method untuk testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FormDataAnggota1().setVisible(true);
        });
    }}
}
 koneksi();
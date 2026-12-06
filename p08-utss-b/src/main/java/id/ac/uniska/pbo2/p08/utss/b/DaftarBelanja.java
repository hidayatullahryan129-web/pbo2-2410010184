/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package id.ac.uniska.pbo2.p08.utss.b;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author User
 */
public class DaftarBelanja extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DaftarBelanja.class.getName());
    private JTextField BarangField;
    private JComboBox<String> kategoriCombo;
    private JTextField HargaField;
    private JSpinner JumlahSpinner;

    private JTable barangTable;
    private JLabel subtotalLabel;
    private JLabel diskonLabel;
    private JLabel totalLabel;

    private BarangTableModel model;

    public DaftarBelanja() {

        setTitle("Aplikasi Daftar Belanja");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 550);
        setLocationRelativeTo(null);

        model = new BarangTableModel();

        JPanel utama = new JPanel(new BorderLayout(10, 10));
        utama.setBorder(new EmptyBorder(15, 15, 15, 15));

        // JUDUL
        JLabel judul = new JLabel(
                "APLIKASI DAFTAR BELANJA",
                SwingConstants.CENTER
        );

        judul.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));

        utama.add(judul, BorderLayout.NORTH);

        // FORM INPUT
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField namaField = new JTextField();
        JTextField HargaField = new JTextField();

        JSpinner jumlahSpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 1000, 1)
        );

        kategoriCombo = new JComboBox<>(new String[]{
            "Makanan",
            "Minuman",
            "Elektronik",
            "Perlengkapan",
            "Lainnya"
        });

        form.add(new JLabel("Nama Barang"));
        form.add(namaField);

        form.add(new JLabel("Kategori"));
        form.add(kategoriCombo);

        form.add(new JLabel("Harga"));
        form.add(HargaField);

        form.add(new JLabel("Jumlah"));
        form.add(jumlahSpinner);

        // TABEL
        barangTable = new JTable(model);
        barangTable.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(barangTable);

        JPanel tengah = new JPanel(new BorderLayout(10, 10));
        tengah.add(form, BorderLayout.NORTH);
        tengah.add(scroll, BorderLayout.CENTER);

        // TOMBOL
        JButton tambahButton = new JButton("Tambah Barang");
        JButton hapusButton = new JButton("Hapus Barang");
        JButton kosongButton = new JButton("Kosongkan");
        JButton hitungButton = new JButton("Hitung Total");

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));

        tombol.add(tambahButton);
        tombol.add(hapusButton);
        tombol.add(kosongButton);
        tombol.add(hitungButton);

        // PANEL TOTAL
        JPanel panelTotal = new JPanel(new GridLayout(3, 2, 10, 5));

        subtotalLabel = new JLabel("Rp0");
        diskonLabel = new JLabel("Rp0");
        totalLabel = new JLabel("Rp0");

        panelTotal.add(new JLabel("Subtotal"));
        panelTotal.add(subtotalLabel);

        panelTotal.add(new JLabel("Diskon"));
        panelTotal.add(diskonLabel);

        panelTotal.add(new JLabel("Total Belanja"));
        panelTotal.add(totalLabel);

        totalLabel.setFont(
                new java.awt.Font("Arial", java.awt.Font.BOLD, 18)
        );

        JPanel bawah = new JPanel(new BorderLayout());

        bawah.add(tombol, BorderLayout.NORTH);
        bawah.add(panelTotal, BorderLayout.SOUTH);

        tengah.add(bawah, BorderLayout.SOUTH);

        utama.add(tengah, BorderLayout.CENTER);

        add(utama);

        // EVENT TOMBOL TAMBAH
        tambahButton.addActionListener(e -> tambahBarang());

        // EVENT TOMBOL HAPUS
        hapusButton.addActionListener(e -> hapusBarang());

        // EVENT KOSONGKAN
        kosongButton.addActionListener(e -> kosongkan());

        // EVENT HITUNG
        hitungButton.addActionListener(e -> hitungTotal());
    }

    private void tambahBarang() {

        try {

            String nama = BarangField.getText().trim();
            String kategori = (String) kategoriCombo.getSelectedItem();

            if (nama.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Nama barang harus diisi!"
                );
                return;
            }

            String hargaText = HargaField.getText().trim();

            if (!hargaText.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(
                        this,
                        "Harga harus berupa angka positif!"
                );
                return;
            }

            long harga = Long.parseLong(hargaText);
            int jumlah = (int) JumlahSpinner.getValue();

            if (harga <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Harga harus lebih dari nol!"
                );
                return;
            }

            if (harga > Long.MAX_VALUE / jumlah) {
                JOptionPane.showMessageDialog(
                        this,
                        "Total harga terlalu besar!"
                );
                return;
            }
            String Barang = null;

            Barang barang = new Barang(
                    Barang,
                    kategori,
                    harga,
                    jumlah
            );

            model.tambahBarang(barang);

            hitungTotal();
            bersihkanInput();

            JOptionPane.showMessageDialog(
                    this,
                    "Barang berhasil ditambahkan!"
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Harga tidak valid!"
            );
        }
    }

    private void hapusBarang() {

        int baris = barangTable.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pilih barang yang ingin dihapus!"
            );
            return;
        }

        model.hapusBarang(
                barangTable.convertRowIndexToModel(baris)
        );

        hitungTotal();
    }

    private void kosongkan() {

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus semua barang?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            model.hapusSemua();
            bersihkanInput();
            hitungTotal();
        }
    }

    private void bersihkanInput() {

        BarangField.setText("");
        KategoriCombo.setSelectedIndex(0);
        JumlahSpinner.setValue(1);
        kategoriCombo.setSelectedIndex(0);

        BarangField.requestFocus();
    }

    private void hitungTotal() {

        long subtotal = model.hitungSubtotal();
        long diskon = model.hitungDiskon();
        long total = model.hitungTotal();

        subtotalLabel.setText(
                BarangTableModel.formatRupiah(subtotal)
        );

        diskonLabel.setText(
                BarangTableModel.formatRupiah(diskon)
        );

        totalLabel.setText(
                BarangTableModel.formatRupiah(total)
        );
    }
    /**
     * Creates new form DaftarBelanja
     */
    public DaftarBelanja() {
        initComponents();
        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel1 = new javax.swing.JPanel();
        DaftarBelanjaLabel = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        BarangLabel = new javax.swing.JLabel();
        KategoriLabel = new javax.swing.JLabel();
        HargaLabel = new javax.swing.JLabel();
        JumlahLabel = new javax.swing.JLabel();
        BarangField = new javax.swing.JTextField();
        HargaField = new javax.swing.JTextField();
        KategoriCombo = new javax.swing.JComboBox<>();
        JumlahSpinner = new javax.swing.JSpinner();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        RingkasanLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        DaftarBelanjaLabel.setText("Daftar Belanja");
        jPanel1.add(DaftarBelanjaLabel);

        getContentPane().add(jPanel1, java.awt.BorderLayout.WEST);

        jPanel2.setLayout(new java.awt.GridBagLayout());

        BarangLabel.setText("Nama Barang");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 6, 0);
        jPanel2.add(BarangLabel, gridBagConstraints);

        KategoriLabel.setText("Kategori");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 6, 0);
        jPanel2.add(KategoriLabel, gridBagConstraints);

        HargaLabel.setText("Harga (Rp)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        jPanel2.add(HargaLabel, gridBagConstraints);

        JumlahLabel.setText("Jumlah");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 2;
        jPanel2.add(JumlahLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 6;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        jPanel2.add(BarangField, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        jPanel2.add(HargaField, gridBagConstraints);

        KategoriCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Alat Tulis", "Lainnya", " " }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        jPanel2.add(KategoriCombo, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        jPanel2.add(JumlahSpinner, gridBagConstraints);

        jButton1.setText("Tambah");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 6;
        jPanel2.add(jButton1, gridBagConstraints);

        jButton2.setText("Bersihkan");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 6;
        jPanel2.add(jButton2, gridBagConstraints);

        getContentPane().add(jPanel2, java.awt.BorderLayout.WEST);

        jPanel3.setLayout(new java.awt.BorderLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Nama Barang", "Kategori", "Harga", "Jumlah", "Subtotal"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jPanel3.add(jScrollPane1, java.awt.BorderLayout.CENTER);
        jPanel3.add(RingkasanLabel, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(jPanel3, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new DaftarBelanja().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField BarangField;
    private javax.swing.JLabel BarangLabel;
    private javax.swing.JLabel DaftarBelanjaLabel;
    private javax.swing.JTextField HargaField;
    private javax.swing.JLabel HargaLabel;
    private javax.swing.JLabel JumlahLabel;
    private javax.swing.JSpinner JumlahSpinner;
    private javax.swing.JComboBox<String> KategoriCombo;
    private javax.swing.JLabel KategoriLabel;
    private javax.swing.JLabel RingkasanLabel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}

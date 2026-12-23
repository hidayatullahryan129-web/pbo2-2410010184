package id.ac.uniska.pbo2.p10.mvc.siperpus.view;

import id.ac.uniska.pbo2.p10.mvc.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.StatusPeminjaman;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.print.PrinterException;
import java.io.File;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.TableModel;

/** Halaman laporan daftar peminjaman dan rekap per buku. */
public class PanelLaporan extends JPanel {

    private final BarisLaporanTableModel peminjamanModel = new BarisLaporanTableModel();
    private final RekapBukuTableModel rekapModel = new RekapBukuTableModel();

    private final JTextField dariField = new JTextField(10);
    private final JTextField sampaiField = new JTextField(10);
    private final JComboBox<StatusPeminjaman> statusCombo =
            new JComboBox<>(new DefaultComboBoxModel<>(StatusPeminjaman.values()));
    private final JButton tampilkanButton = new JButton("Tampilkan");

    private final JTabbedPane jenisLaporanTab = new JTabbedPane();
    private final JTable peminjamanTable = new JTable(peminjamanModel);
    private final JTable rekapTable = new JTable(rekapModel);

    private final JLabel ringkasanLabel = new JLabel(" ");
    private final JButton eksporButton = new JButton("Ekspor CSV");
    private final JButton cetakButton = new JButton("Cetak");

    public PanelLaporan() {
        setLayout(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Panel penyaring (North)
        JPanel penyaringPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        penyaringPanel.add(new JLabel("Tanggal pinjam dari"));
        penyaringPanel.add(dariField);
        penyaringPanel.add(new JLabel("sampai"));
        penyaringPanel.add(sampaiField);
        penyaringPanel.add(new JLabel("Status"));
        penyaringPanel.add(statusCombo);
        penyaringPanel.add(tampilkanButton);
        add(penyaringPanel, BorderLayout.NORTH);

        dariField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        sampaiField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");

        // Tab tabel laporan (Center)
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        rekapTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        jenisLaporanTab.addTab("Daftar Peminjaman", new JScrollPane(peminjamanTable));
        jenisLaporanTab.addTab("Rekap per Buku", new JScrollPane(rekapTable));
        add(jenisLaporanTab, BorderLayout.CENTER);

        // Panel bawah (South)
        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        tombolPanel.add(eksporButton);
        tombolPanel.add(cetakButton);

        JPanel bawahPanel = new JPanel(new BorderLayout());
        bawahPanel.add(ringkasanLabel, BorderLayout.WEST);
        bawahPanel.add(tombolPanel, BorderLayout.EAST);
        add(bawahPanel, BorderLayout.SOUTH);
    }

    public void setRentang(String dari, String sampai) {
        dariField.setText(dari);
        sampaiField.setText(sampai);
    }

    public String getDari() {
        return dariField.getText();
    }

    public String getSampai() {
        return sampaiField.getText();
    }

    public StatusPeminjaman getStatus() {
        return (StatusPeminjaman) statusCombo.getSelectedItem();
    }

    public JButton getTampilkanButton() {
        return tampilkanButton;
    }

    public JButton getEksporButton() {
        return eksporButton;
    }

    public JButton getCetakButton() {
        return cetakButton;
    }

    public void tampilkanLaporan(List<BarisLaporan> peminjaman, List<RekapBuku> rekap, LocalDate acuan) {
        peminjamanModel.setData(peminjaman, acuan);
        rekapModel.setData(rekap);
    }

    public void tampilkanRingkasan(String teks) {
        ringkasanLabel.setText(teks);
    }

    public String getJudulLaporanAktif() {
        return jenisLaporanTab.getSelectedIndex() == 1 ? "Rekap per Buku" : "Daftar Peminjaman";
    }

    public TableModel getModelAktif() {
        return jenisLaporanTab.getSelectedIndex() == 1 ? rekapModel : peminjamanModel;
    }

    public Path pilihFileCsv(String namaAwal) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Simpan Laporan CSV");
        chooser.setFileFilter(new FileNameExtensionFilter("File CSV (*.csv)", "csv"));
        chooser.setSelectedFile(new File(namaAwal));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        Path file = chooser.getSelectedFile().toPath();
        if (!file.toString().toLowerCase().endsWith(".csv")) {
            file = file.resolveSibling(file.getFileName() + ".csv");
        }
        return file;
    }

    public boolean cetakTabelAktif(String judul) throws PrinterException {
        JTable tabel = jenisLaporanTab.getSelectedIndex() == 1 ? rekapTable : peminjamanTable;
        MessageFormat header = new MessageFormat(judul);
        MessageFormat footer = new MessageFormat("Halaman {0}");
        return tabel.print(JTable.PrintMode.FIT_WIDTH, header, footer);
    }

    public void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }
}
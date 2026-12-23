package id.ac.uniska.pbo2.p10.mvc.siperpus.model;

/** Pilihan penyaring status pada laporan peminjaman dan status transaksi. */
public enum StatusPeminjaman {
    SEMUA("Semua status"),
    BELUM_KEMBALI("Belum kembali"),
    TERLAMBAT("Terlambat"),
    SUDAH_KEMBALI("Sudah kembali"),
    DIPINJAM("Dipinjam"),
    KEMBALI("Kembali");

    private final String label;

    StatusPeminjaman(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
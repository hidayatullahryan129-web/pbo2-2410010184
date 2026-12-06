package id.ac.uniska.pbo2.p08.utss.b;

public class Barang {

    private String nama;
    private String kategori;
    private long harga;
    private int jumlah;

    public Barang(String nama, String kategori, long harga, int jumlah) {
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public long getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public long getSubtotal() {
        return harga * jumlah;
    }
}
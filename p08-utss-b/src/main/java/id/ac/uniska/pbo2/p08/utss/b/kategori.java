package id.ac.uniska.pbo2.p08.utss.b;

public class Kategori {

    private String namaKategori;

    public Kategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    @Override
    public String toString() {
        return namaKategori;
    }
}
package id.ac.uniska.pbo2.p10.mvc.siperpus.service;

/** Exception untuk pelanggaran aturan bisnis peminjaman. */
public class AturanPeminjamanException extends Exception {

    public AturanPeminjamanException(String pesan) {
        super(pesan);
    }
}
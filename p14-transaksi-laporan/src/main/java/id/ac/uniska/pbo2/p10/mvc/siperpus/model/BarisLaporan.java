package id.ac.uniska.pbo2.p10.mvc.siperpus.model; 
  
import java.time.LocalDate; 
  
/** Satu baris laporan peminjaman hasil JOIN tabel peminjaman, anggota, dan buku. */ 
public record BarisLaporan(int idPeminjaman, String npm, String namaAnggota, String kodeBuku, 
        String judulBuku, LocalDate tanggalPinjam, LocalDate jatuhTempo, 
        LocalDate tanggalKembali, long denda) { 
  
    /** Status dibandingkan dengan tanggal acuan, biasanya hari ini. */ 
    public String status(LocalDate acuan) { 
        if (tanggalKembali != null) { 
            return "Kembali"; 
        } 
        return jatuhTempo.isBefore(acuan) ? "Terlambat" : "Dipinjam"; 
    } 
} 
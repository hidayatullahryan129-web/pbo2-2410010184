package id.ac.uniska.pbo2.p10.mvc.siperpus.dao.memori;

import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Peminjaman;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.StatusPeminjaman;
import java.util.ArrayList;
import java.util.List;

public class PeminjamanDaoMemori implements PeminjamanDao {

    private final List<Peminjaman> data = new ArrayList<>();
    private int idBerikutnya = 1;

    @Override
    public List<Peminjaman> semua() {
        return new ArrayList<>(data);
    }

    @Override
    public Peminjaman cariId(int id) {
        for (Peminjaman p : data) {
            if (p.id() == id) {
                return p;
            }
        }
        return null;
    }

    @Override
    public int hitungAktifByAnggota(int idAnggota) {
        int jumlah = 0;
        for (Peminjaman p : data) {
            if (p.idAnggota() == idAnggota && p.status() == StatusPeminjaman.DIPINJAM) {
                jumlah++;
            }
        }
        return jumlah;
    }

    @Override
    public Peminjaman tambah(Peminjaman p) {
        Peminjaman baru = p.denganId(idBerikutnya++);
        data.add(baru);
        return baru;
    }

    @Override
    public void ubah(Peminjaman p) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).id() == p.id()) {
                data.set(i, p);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        data.removeIf(p -> p.id() == id);
    }
}
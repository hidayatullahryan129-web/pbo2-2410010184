package id.ac.uniska.pbo2.p10.mvc.siperpus.dao.memori;

import id.ac.uniska.pbo2.p10.mvc.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.p10.mvc.siperpus.model.Anggota;
import java.util.ArrayList;
import java.util.List;

/** Implementasi AnggotaDao di memori untuk keperluan pengujian (unit test). */
public class AnggotaDaoMemori implements AnggotaDao {

    private final List<Anggota> data = new ArrayList<>();
    private int idBerikutnya = 1;

    @Override
    public List<Anggota> semua() {
        return new ArrayList<>(data);
    }

    @Override
    public List<Anggota> cari(String kataKunci) {
        String k = kataKunci == null ? "" : kataKunci.trim().toLowerCase();
        List<Anggota> hasil = new ArrayList<>();
        for (Anggota a : data) {
            if (a.npm().toLowerCase().contains(k) || a.nama().toLowerCase().contains(k)) {
                hasil.add(a);
            }
        }
        return hasil;
    }

    @Override
    public Anggota cariId(int id) {
        for (Anggota a : data) {
            if (a.id() == id) {
                return a;
            }
        }
        return null;
    }

    @Override
    public Anggota cariNpm(String npm) {
        if (npm == null) {
            return null;
        }
        for (Anggota a : data) {
            if (a.npm().equalsIgnoreCase(npm.trim())) {
                return a;
            }
        }
        return null;
    }

    @Override
    public Anggota tambah(Anggota anggota) {
        Anggota baru = anggota.denganId(idBerikutnya++);
        data.add(baru);
        return baru;
    }

    @Override
    public void ubah(Anggota anggota) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).id() == anggota.id()) {
                data.set(i, anggota);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        data.removeIf(a -> a.id() == id);
    }
}
[Eksperimen praktikum 3 Konveksi suhu.txt](https://github.com/user-attachments/files/33905140/Eksperimen.praktikum.3.Konveksi.suhu.txt)#P04 Layout Manager

[Deklarasi pengguna ai.txt](https://github.com/user-attachments/files/33606575/Deklarasi.pengguna.ai.txt)
[p04_pbo2.txt](https://github.com/user-attachments/files/33602483/p04_pbo2.txt)Foto Sketsa:
<img width="1600" height="1201" alt="Sketsa_pbo2" src="https://github.com/user-attachments/assets/75929a93-7794-4167-9538-488d1267bcbe" />
Tabel Rancangan:
<img width="453" height="236" alt="image" src="https://github.com/user-attachments/assets/4536228b-a4ef-4682-9969-58e609791719" />
Ukuran Awal :
<img width="347" height="415" alt="image" src="https://github.com/user-attachments/assets/3d62d3ae-1ad5-442d-8afc-5b693d4e68c2" />
Ukuran Lebar :
<img width="581" height="405" alt="image" src="https://github.com/user-attachments/assets/98e3fb69-4a7c-431f-aa09-e61f37547dd8" />
Navigator :
<img width="289" height="387" alt="image" src="https://github.com/user-attachments/assets/2bf13576-623c-400c-bf67-b630de49f6a2" />
<img width="263" height="95" alt="image" src="https://github.com/user-attachments/assets/07dee20c-45ba-4ff3-8ffa-2bc6863a0aff" />
<img width="419" height="316" alt="image" src="https://github.com/user-attachments/assets/b7d68b1f-3e86-4bdd-9563-7518148abc61" />
### Deklarasi Penggunaan AI

Saya menggunakan ChatGPT untuk membantu memahami materi Layout Manager, mencari solusi ketika mengalami kesulitan saat membuat program di NetBeans, serta mempelajari cara memasukkan tugas ke GitHub. Dari bantuan tersebut, saya bisa lebih memahami langkah-langkah pengerjaan tugas. Saya tetap memeriksa dan mencoba kembali program yang dibuat agar sesuai dengan tugas yang diberikan dosen.


[Ekperimen_p04 dan P02.md](https://github.com/user-attachments/files/33602305/Ekperimen_p04.dan.P02.md)
[p04_pbo2.txt](https://github.com/user-attachments/files/33602550/p04_pbo2.txt)
1. Mengapa Null Layout dan Absolute Layout sebaiknya dihindari?

Karena di layout ini kita harus mengatur sendiri letak dan ukuran setiap komponen dalam piksel, tanpa bantuan layout manager. Tampilannya cuma rapi di satu ukuran jendela. Begitu jendela dibesarkan atau dikecilkan, komponennya diam di tempat, jadi bisa terpotong atau menyisakan ruang kosong. Di komputer lain tampilannya juga bisa berantakan karena ukuran layar dan font-nya beda. Kalau mau menambah atau menggeser satu komponen, kita harus menghitung ulang posisi komponen lainnya, jadi repot kalau mau diubah.

2. Perbedaan FlowLayout dan GridLayout saat jendela dilebarkan

Di FlowLayout, ukuran komponen tidak berubah. Kalau jendela dilebarkan, komponennya cuma bergeser posisi, dan kalau tempatnya sempit, komponen pindah ke baris bawah. Di GridLayout, area dibagi jadi kotak-kotak yang ukurannya sama, dan tiap komponen mengisi penuh kotaknya. Jadi kalau jendela dilebarkan, semua komponen ikut melebar bersama, sedangkan jumlah baris dan kolomnya tetap.

3. Fungsi Weight X dan Fill pada GridBagLayout

Weight X mengatur siapa yang dapat jatah tambahan ruang saat jendela dilebarkan. Kolom dengan nilai Weight X lebih besar dapat jatah lebih banyak, dan kalau nilainya 0, kolom itu tidak ikut melebar. Fill mengatur apakah komponen memenuhi seluruh selnya atau tidak. Pilihannya None (ukuran tetap), Horizontal (penuh ke samping), Vertical (penuh ke bawah), dan Both (penuh ke samping dan bawah). Keduanya dipakai bersama. Di form ini, kolom isian diberi Weight X dan Fill Horizontal, jadi kotak isiannya ikut melebar saat jendela dilebarkan, sedangkan kolom labelnya tetap.

4. Mengapa FormPanel dibungkus IsiPanel dan diletakkan di North?
FormPanel itu panel yang berisi semua label dan isian, dan layout-nya GridBagLayout. Panel ini dimasukkan ke IsiPanel yang memakai BorderLayout, lalu ditaruh di North. Alasannya, bagian Center di BorderLayout selalu mengambil semua sisa ruang. Kalau FormPanel langsung ditaruh di Center, isinya ikut tertarik atau terpusat dan jaraknya jadi renggang waktu jendela ditinggikan. Dengan ditaruh di North, FormPanel menempel di atas dan tingginya secukupnya saja, sedangkan sisa ruang kosong ada di bawah. Jadi form tetap rapat dan rapi walaupun ukuran jendelanya berubah.
5.  Dua prinsip desain di Form Anggota Perpustakaan dan buktinya

Pengelompokan. Isian yang berkaitan dikumpulkan di bawah satu judul bagian, yaitu Data Anggota, Kontak, dan Persetujuan. Jadi pengguna langsung paham mana isian yang satu kelompok. Buktinya ada di screenshot tab Design dan Navigator (DataAnggotaLabel dan PersetujuanLabel), juga di screenshot form saat dijalankan.
Konsisten dan mudah dibaca. Semua label ada di kolom kiri dan sejajar, semua kotak isian ada di kolom kanan dengan lebar yang sama, dan jarak antar baris seragam. Buktinya ada di screenshot form saat dijalankan, baik ukuran awal maupun saat dilebarkan, karena kotak isiannya tetap sejajar.



**Nama :M.Ryan Hidayatullah** 

**Npm : 2410010184**



**Ekperimen P02**

1\. Koleksi x = new Koleksi("X01", "Uji", 2026);

dikerena :Koleksi dideklarasikan public abstract class, dan di dalamnya ada method abstrak keterangan(). Koleksi juga belum mengisi batasHariPinjam() dan hitungDenda() dari interface BisaDipinjam. Kelas abstrak hanya berfungsi sebagai kerangka, jadi objeknya tidak boleh dibuat langsung. Yang boleh dibuat adalah turunan yang sudah melengkapi semua method, yaitu Buku, Majalah, atau Skripsi.



2\. Pada kelas Buku, ubah nama method hitungDenda menjadi hitungdenda. Apa yang terjadi jika anotasi

@Override ada, dan jika dihapus?

Dikarenakan : Java membedakan huruf besar dan kecil, jadi hitungdenda dianggap method baru, bukan pengganti hitungDenda. hitungDenda adalah kewajiban dari interface BisaDipinjam, dan Buku kelas biasa (bukan abstrak), jadi Buku wajib mengisinya. Kalau namanya salah, kewajiban itu belum terpenuhi dan program tidak bisa dikompilasi.



@Override hanya mengubah pesannya. Dengan @Override, kompiler menunjuk langsung ke penyebabnya, yaitu method itu tidak mengganti apa pun di kelas induk. Tanpa @Override, kamu hanya diberi tahu bahwa ada method yang belum diisi, tanpa petunjuk bahwa penyebabnya salah ketik. Jadi @Override membantu menemukan salah ketik nama method lebih cepat.



3\. Tambahkan new Buku("B009", "", 2020, "Anonim"). Apa yang terjadi saat program dijalankan?

Dikarenakan : konstruktor Koleksi memeriksa judul.isBlank() dan melempar IllegalArgumentException dengan pesan “Judul tidak boleh kosong”. Karena tidak ada try-catch, program langsung berhenti di baris itu. Dalam percobaan ini daftar koleksi bahkan belum tercetak, karena barisnya berada sebelum tampilkanDaftar. Objek Buku B009 tidak pernah jadi, sehingga data tidak valid tidak bisa masuk ke perpustakaan. Nomor baris di stack trace-mu bisa berbeda, tergantung posisi baris di main.



4\. Ubah private StatusKoleksi status menjadi public, lalu ubah status B002 langsung dari main

menjadi TERSEDIA saat masih dipinjam. Aturan apa yang dilanggar?

Atribut seharusnya private dan hanya berubah lewat method milik kelas (pinjam() dan kembalikan()). Method itu menjaga aturan “koleksi yang sedang dipinjam tidak bisa dipinjam lagi” dan memastikan status koleksi selalu sejalan dengan catatan peminjam di Perpustakaan. Kalau status diubah langsung dari main, pemeriksaan itu terlewati. Perpustakaan.kembalikan() melihat status TERSEDIA, mengira buku itu tidak sedang dipinjam, lalu langsung mengembalikan 0 tanpa menghitung denda dan tanpa menghapus Siti dari catatan peminjam. Dari kodenya, Budi juga akan bisa meminjam B002 karena pinjam() sekarang menganggapnya tersedia, dan catatan Siti akan tertimpa. Bagian terakhir ini saya simpulkan dari kode dan belum saya jalankan.



**Ekperimen p04**

1.Ubah Weight X pada namaField menjadi 0.0, lalu lebarkan jendela. Apa yang terjadi pada isian?

di Navigator, klik node FlowLayout di bawah FlowLayOut, lalu ubah Alignment dari Left ke Center. Jalankan dengan Shift+F6, buka tab FlowLayOut, dan kecilkan jendela.



Yang berubah: tombol-tombol yang tadinya rata kiri sekarang berkumpul di tengah. Saat jendela dikecilkan, tombol yang tidak muat pindah ke baris bawah, dan setiap barisnya tetap berada di tengah, bukan menempel ke kiri. Ukuran tombolnya sendiri tidak berubah.



2.Ubah Direction formPanel di dalam isiPanel dari North menjadi Center, lalu tinggikan jendela. Apa

perbedaannya?

klik node GridLayout di bawah GridLayOut, lalu ubah Rows jadi 0 dan Columns jadi 2.



Hasilnya: 5 baris. Kalau Rows diisi 0, GridLayout menghitung jumlah baris sendiri dari jumlah komponen dan kolom. Ada 9 tombol dan 2 kolom, jadi 9 ÷ 2 = 4,5, dibulatkan ke atas menjadi 5 baris. Empat baris pertama berisi dua tombol, sedangkan baris kelima hanya berisi tombol 9 di kolom kiri, dan sel kanannya kosong.



Barisnya berubah dari new java.awt.GridLayout(3, 3, 8, 8) menjadi new java.awt.GridLayout(0, 2, 8, 8).



3\. Hapus baris setMinimumSize(getSize()) di konstruktor, lalu kecilkan jendela sekecil mungkin. Bagian

mana yang rusak lebih dulu?

klik satu tombol di BoxLayOut (DashboardButton), lalu di Properties isi maximumSize dengan lebar 32767 dan tinggi sesuai tinggi tombol. Lihat tingginya dari properti preferredSize tombol itu. Ulangi untuk DataMahasiswaButton, DataMataKuliahButton, dan LaporanButton.



Lebar tombol: sebelumnya lebar tiap tombol hanya sebesar teksnya, jadi lebarnya beda-beda dan semuanya rata kiri. Setelah maximumSize lebar diisi 32767, BoxLayout boleh merentangkan tombol sampai selebar panel. Hasilnya keempat tombol sama lebar, memenuhi lebar panel, dan ikut melebar saat jendela dilebarkan. Tingginya tetap karena tinggi maximumSize disamakan dengan tinggi tombol.

[Upl1. Mengapa Null Layout dan Absolute Layout sebaiknya dihindari?

Karena di layout ini kita harus mengatur sendiri letak dan ukuran setiap komponen dalam piksel, tanpa bantuan layout manager. Tampilannya cuma rapi di satu ukuran jendela. Begitu jendela dibesarkan atau dikecilkan, komponennya diam di tempat, jadi bisa terpotong atau menyisakan ruang kosong. Di komputer lain tampilannya juga bisa berantakan karena ukuran layar dan font-nya beda. Kalau mau menambah atau menggeser satu komponen, kita harus menghitung ulang posisi komponen lainnya, jadi repot kalau mau diubah.
2. Perbedaan FlowLayout dan GridLayout saat jendela dilebarkan

Di FlowLayout, ukuran komponen tidak berubah. Kalau jendela dilebarkan, komponennya cuma bergeser posisi, dan kalau tempatnya sempit, komponen pindah ke baris bawah. Di GridLayout, area dibagi jadi kotak-kotak yang ukurannya sama, dan tiap komponen mengisi penuh kotaknya. Jadi kalau jendela dilebarkan, semua komponen ikut melebar bersama, sedangkan jumlah baris dan kolomnya tetap.
3. Fungsi Weight X dan Fill pada GridBagLayout

Weight X mengatur siapa yang dapat jatah tambahan ruang saat jendela dilebarkan. Kolom dengan nilai Weight X lebih besar dapat jatah lebih banyak, dan kalau nilainya 0, kolom itu tidak ikut melebar. Fill mengatur apakah komponen memenuhi seluruh selnya atau tidak. Pilihannya None (ukuran tetap), Horizontal (penuh ke samping), Vertical (penuh ke bawah), dan Both (penuh ke samping dan bawah). Keduanya dipakai bersama. Di form ini, kolom isian diberi Weight X dan Fill Horizontal, jadi kotak isiannya ikut melebar saat jendela dilebarkan, sedangkan kolom labelnya tetap.
4. Mengapa FormPanel dibungkus IsiPanel dan diletakkan di North?

FormPanel itu panel yang berisi semua label dan isian, dan layout-nya GridBagLayout. Panel ini dimasukkan ke IsiPanel yang memakai BorderLayout, lalu ditaruh di North. Alasannya, bagian Center di BorderLayout selalu mengambil semua sisa ruang. Kalau FormPanel langsung ditaruh di Center, isinya ikut tertarik atau terpusat dan jaraknya jadi renggang waktu jendela ditinggikan. Dengan ditaruh di North, FormPanel menempel di atas dan tingginya secukupnya saja, sedangkan sisa ruang kosong ada di bawah. Jadi form tetap rapat dan rapi walaupun ukuran jendelanya berubah.
5. Dua prinsip desain di Form Anggota Perpustakaan dan buktinya

Pengelompokan. Isian yang berkaitan dikumpulkan di bawah satu judul bagian, yaitu Data Anggota, Kontak, dan Persetujuan. Jadi pengguna langsung paham mana isian yang satu kelompok. Buktinya ada di screenshot tab Design dan Navigator (DataAnggotaLabel dan PersetujuanLabel), juga di screenshot form saat dijalankan.
Konsisten dan mudah dibaca. Semua label ada di kolom kiri dan sejajar, semua kotak isian ada di kolom kanan dengan lebar yang sama, dan jarak antar baris seragam. Buktinya ada di screenshot form saat dijalankan, baik ukuran awal maupun saat dilebarkan, karena kotak isiannya tetap sejajar.





Vertical Strut: dari Palette, buka kategori Swing Fillers, seret Vertical Strut ke antara dua tombol di BoxLayOut (lewat Navigator lebih mudah), lalu atur tingginya (misalnya 8). Strut ini adalah jarak tetap yang tidak ikut berubah saat jendela diubah ukurannya, jadi tombol tidak lagi menempel satu sama lain.

#P05 Event Handling
Arahkan kursor ke tombol, lalu jauhkan:
<img width="313" height="228" alt="image" src="https://github.com/user-attachments/assets/68adbf2e-2e79-4d74-b8a8-14ea49c64866" />
<img width="497" height="218" alt="image" src="https://github.com/user-attachments/assets/da8572a6-1e01-4295-ac54-c526e1a50c55" />
Klik tombol Klik saya:
<img width="485" height="212" alt="image" src="https://github.com/user-attachments/assets/b883a91f-1f78-42e5-a482-e974bc6b37a8" />
Centang lalu hapus centang Aktifkan fitur:
<img width="481" height="209" alt="image" src="https://github.com/user-attachments/assets/3b5da454-a69f-4ab1-ba83-3de0689a3ca0" />
<img width="469" height="212" alt="image" src="https://github.com/user-attachments/assets/135b556b-45b3-48e9-a025-a8cd5a330ca9" />
Ganti pilihan dari Pagi menjadi Malam:
<img width="473" height="212" alt="image" src="https://github.com/user-attachments/assets/5bb29b40-ae86-42f9-a4c6-df04d2f8b057" />
klik isian, lalu ketik “abc”:
<img width="485" height="212" alt="image" src="https://github.com/user-attachments/assets/e2154cdc-ed5c-4c9c-aad7-88882792e8ad" />
Tabel Pengamatan:
<img width="440" height="329" alt="image" src="https://github.com/user-attachments/assets/4430663f-6b4d-435f-9f0f-ebfb6e3c6cb5" />

Jawaban eksperimen Praktikum 3 dan Praktikum 4:
Praktikum 3
[Eksperimen 1: Menghapus pemeriksaan ItemEvent.SELECTED

Pemeriksaan if (evt.getStateChange() == ItemEvent.SELECTED) dihapus, lalu ditambahkan System.out.println(“item berubah”); di dalam event handler satuanComboItemStateChanged. Setelah aplikasi dijalankan dan pilihan combo box diganti, pesan “item berubah” tercetak 2 kali setiap pilihan diganti.

Penjelasan: event itemStateChanged pada Combo Box dipanggil dua kali setiap pilihan diganti, yaitu sekali untuk pilihan lama (DESELECTED) dan sekali untuk pilihan baru (SELECTED). Karena itu pemeriksaan ItemEvent.SELECTED diperlukan agar aksi hanya dijalankan satu kali.

Eksperimen 2: Mengganti keyReleased dengan keyPressed

Event keyReleased pada celsiusField dikosongkan, lalu dibuat event keyPressed yang memanggil konversi(). Hasil yang tampil terlambat satu karakter. Contohnya, saat pengguna mengetik 36, yang dikonversi baru angka 3.

Penjelasan: event keyPressed dipicu saat tombol keyboard ditekan, yaitu sebelum karakter masuk ke dalam text field. Akibatnya, getText() di dalam method konversi() masih membaca teks lama. Sebaliknya, keyReleased dipicu saat tombol dilepas, ketika karakter sudah masuk ke text field, sehingga teks yang dibaca sudah yang terbaru.

Eksperimen 3: Menghapus blok try dan catch

Blok try dan catch pada method konversi() dihapus, lalu pada isian diketik huruf (misalnya “abc”). Di jendela Output muncul pesan error berupa stack trace berwarna merah, yaitu java.lang.NumberFormatException: For input string: “a”. Aplikasi tidak tertutup, tetapi label hasil tidak diperbarui.

Penjelasan: method Double.parseDouble() melempar NumberFormatException ketika teks yang dimasukkan bukan angka. Tanpa try dan catch, pengecualian tersebut tidak ditangani sehingga hanya tercetak sebagai error di Output. Dengan try dan catch, pengguna mendapat pesan yang jelas, yaitu “Masukkan angka yang valid”. Hal ini menunjukkan pentingnya validasi input.Uploading Eksperimen praktikum 3 Konveksi suhu.txt…]()

Praktikum 4
[Praktikum 4 kalkulator sederhana.txt](https://github.com/user-attachments/files/33905202/Praktikum.4.kalkulator.sederhana.txt)

1. Pesan “kali” tercetak 2 kali setiap tombol x diklik. Penyebabnya, kaliButton punya dua listener: satu dari event GUI Builder dan satu dari lambda di konstruktor, sehingga keduanya dijalankan. Satu tombol sebaiknya memakai satu cara saja agar aksi tidak berjalan ganda dan kode mudah dilacak.

2. Di tab Design: tambah tombol baru bernama modulusButton dengan text %, lalu ubah Columns pada Grid Layout operatorPanel dari 4 menjadi 5. Di tab Source: isi handler tombol dengan hitung(‘%’), tambahkan case ‘%’ -> a % b; pada switch di method hitung, dan sertakan operator % pada pemeriksaan pembagi nol.

3. Kursor langsung berada di isian pertama karena method hapus() diakhiri dengan angka1Field.requestFocusInWindow(), yang memindahkan fokus keyboard ke angka1Field.

#Peta event pada README, tangkapan layar jendela Properties bagian Events untuk tombol Daftar, serta
tangkapan layar dialog ringkasan dan dialog konfirmasi keluar.
<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/4b2d9c22-a833-4b66-9093-6810dec7c798" />
<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/e555d76c-fcfa-4a53-a637-44e7713369ad" />
<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/4bd3b1e6-895d-46e0-b15f-6f65cd9565de" />

#Deklarasi penggunaan AI: alat yang dipakai dan untuk keperluan apa, atau pernyataan tidak memakai AI.
<img width="476" height="150" alt="image" src="https://github.com/user-attachments/assets/555d0ed5-4fee-4af1-a24d-c3def9812fda" />


*EKSPERIMEN PERTEMUAN 10*
Eksperimen 1: BukuDaoMemori.denganContoh() diganti new BukuDaoMemori()
Yang tampil: Jendela terbuka dengan tabel kosong dan status "Menampilkan 0 buku", karena DAO tidak berisi data contoh. Tombol Ubah dan Hapus nonaktif.
Kelas yang diubah: Hanya AplikasiBuku. PanelBuku, BukuController, dan BukuDao tidak perlu diubah. Controller hanya mengenal interface BukuDao, sehingga tidak peduli DAO-nya berisi data atau kosong.

Eksperimen 2: Menambah buku berkode PBO-001
Yang terjadi: Setelah Simpan, muncul pesan kesalahan "Kode PBO-001 sudah dipakai buku lain." Setelah pesan ditutup, dialog Tambah Buku terbuka lagi dengan isian sebelumnya (kode, judul, penulis, tahun, dan stok masih terisi), sehingga pengguna tidak perlu mengetik ulang.
Alasan: Di BukuController.tambah(), perulangan while (true) mengirim hasil isian sebelumnya sebagai parameter awal ke view.tampilkanDialog(...). Perulangan berhenti jika kode belum dipakai (dao.cariKode(...) == null) atau pengguna membatalkan (hasil null)

Eksperimen 3: Memindahkan dao.hapus ke dalam PanelBuku
Yang harus diimpor: PanelBuku harus mengimpor id.ac.uniska.pbo2.p10.mvc.siperpus.dao.BukuDao dan memiliki objek DAO (misalnya dari konstruktor atau atribut).
Mengapa melanggar MVC:

Aturan praktisnya: view tidak memanggil DAO secara langsung. Tugas view hanya menyusun komponen dan menampilkan data.
View jadi terikat pada cara data disimpan. Jika penyimpanan diganti (misalnya ke MySQL), tampilan ikut terdampak.
Logika data tersebar di dua tempat (view dan controller), sehingga sulit dibaca, diuji, dan dikerjakan bersama.
Controller dilewati, padahal controller yang seharusnya menghubungkan view dengan DAO.

Eksperimen 4: Menambah List<Buku> stokHabis(); pada BukuDao
Kelas yang langsung gagal dikompilasi: BukuDaoMemori, dengan pesan kira-kira "BukuDaoMemori is not abstract and does not override abstract method stokHabis() in BukuDao".

Alasan: BukuDaoMemori mengimplementasikan (implements) BukuDao, sehingga wajib mengimplementasikan semua method di interface. Kelas lain seperti BukuController, PanelBuku, dan AplikasiBuku tetap bisa dikompilasi karena hanya memakai method yang sudah ada. Ini menunjukkan interface adalah kontrak, dan setiap kelas yang merealisasikannya harus memenuhinya.
Setelah mengamati, hapus method itu dari interface (atau implementasikan di BukuDaoMemori).

Eksperimen 5: Menambah tombol Cetak di tombolPanel tanpa event

Kelas yang diubah: BukuController, dengan memasang addActionListener pada tombol Cetak, seperti pada tombol Tambah, Ubah, dan Hapus. Agar controller bisa mengaksesnya, PanelBuku hanya perlu ditambah satu getter (getCetakButton()), tanpa logika apa pun.
Mengapa bukan PanelBuku: View hanya bertugas menyusun komponen dan menampilkan data. Menanggapi aksi pengguna, memanggil model, lalu memperbarui view adalah tanggung jawab controller. Jika logika cetak ditulis di PanelBuku, view menjadi tercampur dengan logika aplikasi.

Deklarasi Penggunaan AI

Alat yang digunakan: Claude (Anthropic).

Keperluan: Saya menggunakan Claude untuk memahami tahap-tahap pengerjaan Praktikum Pertemuan 10, yaitu urutan pembuatan PanelBuku, BukuController, JendelaBuku, dan AplikasiBuku di NetBeans, serta untuk membantu memahami penyebab error yang muncul selama pengerjaan. Kode dan hasil akhir saya jalankan, uji, dan periksa sendiri.


*P12*
EKPERIMEN 
Eksperimen 1: Menambah satu buku, menutup aplikasi, lalu menjalankannya lagi

Setelah saya menambahkan buku baru, menutup aplikasi, lalu menjalankannya kembali, buku tersebut masih tampil di tabel. Hal ini terjadi karena data disimpan di tabel buku pada database MySQL melalui BukuDaoJdbc, sehingga tidak hilang ketika aplikasi ditutup. Pada Pertemuan 10, aplikasi memakai BukuDaoMemori yang menyimpan data di List dalam memori, sehingga buku yang ditambahkan hilang saat aplikasi ditutup dan tabel kembali berisi data contoh.

Eksperimen 2: Menghapus buku PBO-001
Versi jika penghapusan ditolak: Penghapusan buku PBO-001 ditolak dan muncul pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." Penyebabnya adalah foreign key pada tabel peminjaman yang masih merujuk ke buku tersebut, sehingga MySQL melempar SQLIntegrityConstraintViolationException. Pesan tersebut berasal dari method hapus() di BukuDaoJdbc, yang menangkap exception itu lalu membungkusnya menjadi DataAksesException. Exception ini ditangkap oleh method jalankan() di BukuController dan ditampilkan kepada pengguna melalui view.tampilkanKesalahan().

Versi jika penghapusan berhasil: Buku PBO-001 berhasil dihapus karena belum memiliki riwayat peminjaman di tabel peminjaman, sehingga tidak ada foreign key yang menolak. Jika buku memiliki riwayat peminjaman, MySQL akan melempar SQLIntegrityConstraintViolationException yang oleh BukuDaoJdbc.hapus() dibungkus menjadi DataAksesException dengan pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman", lalu ditampilkan oleh BukuController melalui jalankan(). Setelah percobaan, saya menambahkan kembali buku PBO-001.

Eksperimen 3: Menghentikan MySQL di Laragon lalu menekan tombol Cari
Muncul kotak pesan "Tidak Dapat Diproses" yang berisi "Data buku gagal dibaca." beserta detail penyebab berupa Communications link failure. Aplikasi tidak berhenti. Alurnya: Database.buka() gagal membuka koneksi dan melempar SQLException, lalu BukuDaoJdbc.query() membungkusnya menjadi DataAksesException. Exception tersebut ditangkap di BukuController.jalankan() dan diubah menjadi pesan yang dapat dipahami pengguna. Setelah itu MySQL saya jalankan kembali.

Eksperimen 4: Mengubah data lewat HeidiSQL lalu menekan Cari
Setelah saya menjalankan UPDATE judul buku GIT-001 menjadi "Pro Git Edisi 2" di HeidiSQL dan menekan Cari di aplikasi, tabel langsung menampilkan judul yang baru. Hal ini terjadi karena setiap penekanan Cari memanggil muatData(), yang meminta DAO menjalankan SELECT baru ke database. Aplikasi tidak menyimpan salinan data sendiri, sehingga selalu menampilkan kondisi terbaru di MySQL. Judul kemudian saya kembalikan seperti semula.

Eksperimen 5: Mengganti kembali new BukuDaoJdbc() menjadi BukuDaoMemori.denganContoh()
Aplikasi tetap berjalan walaupun MySQL dimatikan dan menampilkan 5 buku contoh. Hal ini karena BukuDaoMemori menyimpan data di memori dan tidak memakai database. Ini menunjukkan bahwa BukuController dan PanelBuku hanya bergantung pada interface BukuDao, bukan pada cara penyimpanannya, sehingga penyimpanan dapat diganti dengan mengubah satu baris di AplikasiBuku. Setelah percobaan, kode saya kembalikan menjadi new BukuDaoJdbc().

Deklarasi Ai
Alat yang digunakan: Claude (Anthropic). Keperluan: memahami tahap-tahap pengerjaan Praktikum Pertemuan 10 dan 12, menyesuaikan kode modul dengan nama paket proyek saya, serta menelusuri error (konfigurasi pom.xml, struktur paket, dan push Git). Seluruh kode saya jalankan, uji, dan periksa sendiri di NetBeans dan MySQL.


*P13  Exception Handling dan Unit Test*

<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/7d3e834e-7e15-4914-b302-92e45acd47b1" />
## Catatan Eksperimen Praktikum 6

### Eksperimen 1: DENDA_PER_HARI diubah menjadi 2000
- **Test yang gagal:** (tulis nama test sesuai hasilmu)
- **Pesan:** (salin dari panel Output)
- **Artinya:** Test memeriksa denda dengan angka yang sudah ditetapkan (Rp1.000 per hari).
  Saat tarif berubah, hasil perhitungan tidak lagi sama dengan nilai yang diharapkan,
  sehingga test menandai perubahan aturan bisnis yang tidak disengaja.

### Eksperimen 2: Math.max(0, hariTerlambat) dihapus
- **Test yang gagal:** (tulis nama test sesuai hasilmu)
- **Pesan:** (salin dari panel Output)
- **Artinya:** Math.max menjaga agar denda tidak negatif. Tanpa itu, buku yang kembali
  sebelum jatuh tempo menghasilkan denda minus (kembali 2 hari lebih awal = -Rp2.000).
  Test baris "-2, 0" melindungi kasus batas ini.

### Eksperimen 3: Pemeriksaan sudahKembali() dijadikan komentar
- **Test yang gagal:** (tulis nama test sesuai hasilmu)
- **Pesan:** (salin dari panel Output)
- **Artinya:** Tanpa pemeriksaan ini, buku yang sudah dikembalikan dapat dikembalikan lagi
  dan stok bertambah dua kali. Test memastikan service menolak pengembalian ganda
  dengan AturanPeminjamanException.

### Eksperimen 4: @BeforeEach dihapus
- **Test yang gagal:** (tulis nama test sesuai hasilmu)
- **Pesan:** (salin dari panel Output)
- **Artinya:** @BeforeEach menyiapkan service, DAO, buku, dan anggota sebelum setiap test.
  Tanpa itu, field bernilai null sehingga muncul NullPointerException. Test hitungDenda
  tetap lulus karena method-nya static dan tidak memakai field tersebut.

  ## Deklarasi Penggunaan AI

**Alat yang dipakai:** Claude (Anthropic).

**Keperluan:**
- Memandu pengerjaan modul P13 secara bertahap (Praktikum 1 sampai 7 dan Latihan Mandiri). 
- Membantu menelusuri error selama pengerjaan, misalnya file test yang tersimpan di Source Packages, method yang tertempel di file yang salah.


# P14 - Transaksi, Laporan, dan Uji Kegunaan (SiPerpus)
Ekperimen
1. Pada halaman Laporan, isi 01/09/2026 sampai 30/09/2026 dan pilih status Terlambat. Mengapa hasilnya dapat berbeda jika dicoba pada hari lain?
Karena status Terlambat ditentukan secara dinamis dengan membandingkan kolom jatuh_tempo terhadap tanggal acuan (acuan / LocalDate.now(), yaitu tanggal sistem saat aplikasi dijalankan) untuk peminjaman yang tanggal_kembali-nya masih NULL. Jika dicoba pada hari lain (misalnya sebelum atau sesudah tanggal jatuh tempo), daftar transaksi yang memenuhi syarat p.tanggal_kembali IS NULL AND p.jatuh_tempo < ? akan ikut berubah sesuai tanggal hari tersebut.

2. Klik Ekspor CSV, lalu buka file di Excel. Apakah kolom Denda dapat dijumlahkan dengan rumus SUM?
Ya, dapat dijumlahkan. Pada file CSV, nilai kolom Denda diekspor sebagai angka murni (misalnya 0, 3000) tanpa teks mata uang "Rp" ataupun pemisah titik ribuan seperti yang ditampilkan di tabel Swing (RupiahRenderer). Karena itu, Excel langsung membacanya sebagai tipe data numerik sehingga rumus =SUM(...) bekerja normal tanpa error.

3. Klik Cetak dan pilih Microsoft Print to PDF. Periksa judul dan nomor halaman pada file PDF.
Pada file PDF hasil cetak, judul laporan muncul di bagian atas (header) dan nomor halaman muncul di bagian bawah (footer) sesuai parameter header (MessageFormat) dan footer (MessageFormat dengan placeholder {0} untuk nomor halaman) yang diteruskan ke method JTable.print(...).


## Deklarasi Penggunaan AI
Pada pengerjaan tugas ini, saya menggunakan **Gemini** sebagai asisten belajar untuk:
- Membantu men-debug error `IllegalArgumentException` (`Cannot set a null TableModel`) pada `PanelPeminjaman.java`.
- Menyesuaikan query JDBC pada `LaporanDaoJdbc.java` agar cocok dengan skema database `pbo2_perpustakaan.sql` (`anggota_id`, `buku_id`, dan `tanggal_kembali IS NULL`).
- Merapikan tata letak `JendelaUtama.java` menggunakan `BorderLayout` dan integrasi tab di `AplikasiSiPerpus.java`.






















# pbo2-2410010184

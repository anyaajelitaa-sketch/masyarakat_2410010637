# Aplikasi Pengaduan Masyarakat

Aplikasi desktop berbasis **Java Swing** untuk mengelola pengaduan masyarakat: data admin, instansi, kategori pengaduan, laporan, pimpinan, sampai tindak lanjut atas laporan. Data disimpan di database **MySQL** melalui JDBC dan dibuat dengan **NetBeans**.

|       |                      |
| ----- | -------------------- |
| Nama  | Kanya Jelita Karen       |
| NPM   | 2410010637           |
| Kelas | 5 E              |
| Topik | Masyarakat (Pengaduan) |

## Fitur

- CRUD (simpan, ubah, hapus, tampil) untuk **6 data**: Admin, Instansi, Kategori, Lapor, Pimpinan, dan Tindak Lanjut.
- Satu form (frame) untuk setiap tabel.
- Tabel di setiap form langsung diperbarui setelah simpan, ubah, atau hapus.
- Form terisi otomatis dengan **klik baris tabel**.
- Validasi isian kosong.
- Pesan yang mudah dipahami saat data tidak bisa dihapus karena masih dipakai tabel lain.

## Teknologi

- Java dan Swing (NetBeans GUI Builder)
- JDBC dengan MySQL Connector (file `.jar` di folder `lib`)
- MySQL / MariaDB (bisa lewat XAMPP)

## Struktur proyek

```
masyarakat_2410010637/
├── src/                     source code (koneksi database dan form/frame tiap tabel)
├── lib/                     library JDBC MySQL Connector
├── nbproject/               pengaturan proyek NetBeans
├── build.xml                script build Ant
├── manifest.mf              manifest aplikasi
└── .gitignore
```

## Database

Nama database: **`masyarakat_2410010637`**

| Tabel           | Keterangan                                  | Kolom                       |
| --------------- | ------------------------------------------- | --------------------------- |
| `admin`         | Data admin pengelola aplikasi               | [isi sesuai tabel di phpMyAdmin] |
| `instansi`      | Data instansi tujuan pengaduan              | [isi sesuai tabel di phpMyAdmin] |
| `kategori`      | Kategori pengaduan                          | [isi sesuai tabel di phpMyAdmin] |
| `lapor`         | Laporan/pengaduan dari masyarakat           | [isi sesuai tabel di phpMyAdmin] |
| `pimpinan`      | Data pimpinan instansi                      | [isi sesuai tabel di phpMyAdmin] |
| `tindak_lanjut` | Tindak lanjut atas laporan yang masuk       | [isi sesuai tabel di phpMyAdmin] |

Kolom `id_...` yang mengacu ke tabel lain harus sudah ada di tabel induknya.

## Cara menjalankan

1. Pasang **JDK**, **NetBeans**, dan **XAMPP** (atau MySQL).
2. Jalankan **MySQL** dari XAMPP Control Panel.
3. Buka phpMyAdmin, buat database `masyarakat_2410010637`, lalu buat atau **Import** tabelnya (`admin`, `instansi`, `kategori`, `lapor`, `pimpinan`, `tindak_lanjut`).
4. Buka NetBeans, pilih **File → Open Project**, lalu pilih folder proyek ini.
5. Pastikan library MySQL Connector terpasang: klik kanan **Libraries → Add JAR/Folder**, pilih file `.jar` di folder `lib`.
6. Sesuaikan pengaturan koneksi di class koneksi (folder `src`) bila perlu:

   ```
   private String username = "root";
   private String password = "";
   private String urlDatabase = "jdbc:mysql://localhost:3306/masyarakat_2410010637";
   ```

7. Jalankan proyek (tombol **Run** atau F6).

## Cara memakai

**Urutan mengisi data.** Karena sebagian tabel mengacu ke tabel lain, isi tabel induk lebih dulu:

1. Admin, Instansi, Kategori, dan Pimpinan
2. Lapor
3. Tindak Lanjut

**Tombol di tiap form**

- **Simpan**: isi semua kolom (kolom ID tidak perlu bila otomatis), lalu klik Simpan.
- **Ubah**: pilih baris di tabel, ubah isiannya, lalu klik Ubah.
- **Hapus**: pilih baris di tabel, lalu klik Hapus.

## Catatan

- Aplikasi ini dibuat untuk latihan praktikum PBO, jadi password disimpan dan ditampilkan apa adanya (tidak dienkripsi).

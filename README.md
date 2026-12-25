# QuestFirebase_0194

Aplikasi Android berbasis **Jetpack Compose** untuk manajemen data siswa (CRUD) menggunakan **Cloud Firestore** dengan arsitektur MVVM (`modeldata`, `repositori`, `viewmodel`, `view`, dan `controllNavigasi`).

## Informasi Proyek
- **Nama Repository:** `QuestFirebase_0194`
- **Package Utama:** `com.example.questfirebase_0194`
- **Firebase Project / Database:** `prak12-58ede` (Cloud Firestore, koleksi `siswa`)
- **Application Class:** `AplikasiDataSiswa` (terdaftar di `AndroidManifest.xml`)

## Struktur Folder Utama
- `modeldata/Siswa.kt` — `Siswa`, `DetailSiswa`, `UIStateSiswa`, dan fungsi konversi
- `repositori/RepositorySiswa.kt` — `RepositorySiswa` & `FirebaseRepositorySiswa` (`getDataSiswa`, `postDataSiswa`, `getSatuSiswa`, `editSatuSiswa`, `hapusSatuSiswa`)
- `viewmodel/` — `HomeViewModel`, `EntryViewModel`, `DetailViewModel`, `EditViewModel`, `PenyediaViewModel`
- `view/route/` — `DestinasiNavigasi`, `DestinasiHome`, `DestinasiEntry`, `DestinasiDetail`, `DestinasiEdit`
- `view/controllNavigasi/PetaNavigasi.kt` — `DataSiswaApp` & `HostNavigasi`
- `view/` — `SiswaTopAppBar`, `HalamanHome`, `HalamanEntry`, `HalamanDetail`, `HalamanEdit`
- `res/values/` — `strings.xml`, `dimens.xml`

## Screenshot Hasil Running & Operasi

### 1. Tampilan Awal / Read List (`HomeScreen`)
Menampilkan daftar siswa dari Firestore, indikator loading/error, serta tombol `+` untuk menambah data.
![Home Screen](<img width="1080" height="2160" alt="Screenshot_20261225_173823" src="https://github.com/user-attachments/assets/d0908a47-645c-4136-89c6-33d7ac473e18" />
)

### 2. Create / Tambah Data (`EntrySiswaScreen`)
Mengisi `Nama Siswa*`, `Alamat Siswa*`, dan `Telpon Siswa*`, lalu menekan `Submit`.
![Entry Siswa](<img width="1080" height="2160" alt="Screenshot_20261225_173945" src="https://github.com/user-attachments/assets/149c00dd-26f1-44b0-ad94-9f8e797befa2" />
)

### 3. Verifikasi Firestore Console
Menunjukkan dokumen tersimpan pada koleksi `siswa` di project `prak12-58ede`.
![Firestore Console](<img width="1917" height="1078" alt="Screenshot 2026-12-25 174122" src="https://github.com/user-attachments/assets/8fca206b-8517-4307-876f-f96090d1856e" />
)

### 4. Read Detail (`DetailSiswaScreen`)
Menampilkan detail satu siswa berdasarkan `idSiswa` beserta tombol edit (FAB) dan tombol `Hapus`.
![Detail Siswa](<img width="1080" height="2160" alt="Screenshot_20261225_174226" src="https://github.com/user-attachments/assets/efe36a61-9060-4fd6-9b9b-56d503a56845" />
)

### 5. Update / Edit Data (`EditSiswaScreen`)
Mengubah field siswa lalu menyimpan perubahan via `editSatuSiswa`.
![Edit Siswa](<img width="1080" height="2160" alt="Screenshot_20261225_174346" src="https://github.com/user-attachments/assets/f4128191-f5d4-4721-bc0a-2a9d5d352df0" />
)

### 6. Delete / Hapus Data (`KonfirmasiHapusDialog`)
Menampilkan dialog konfirmasi `Perhatian !` (`Ya` / `Tidak`) dan kondisi data setelah terhapus di aplikasi maupun Firestore.
![Dialog Konfirmasi Hapus](<img width="1080" height="2160" alt="Screenshot_20261225_174420" src="https://github.com/user-attachments/assets/374122e8-5cb0-464a-82b9-58d2535c1c92" />
)
![Setelah Hapus](<img width="1080" height="2160" alt="Screenshot_20261225_174519" src="https://github.com/user-attachments/assets/71d18354-6773-4b88-9a72-57671f5b7f02" />
)

## Cara Menjalankan
1. Pastikan Cloud Firestore database sudah aktif dan `google-services.json` berada di `app/`.
2. Buka project di Android Studio, lalu jalankan **Sync Project with Gradle Files**.
3. Pastikan `android:name=".AplikasiDataSiswa"` sesuai dengan lokasi class `Application`.
4. Jalankan ke emulator atau perangkat fisik.

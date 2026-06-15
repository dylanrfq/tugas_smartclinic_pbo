# Setup Database Smart Clinic

## Langkah-langkah:

### 1. Buka MySQL Command Line atau MySQL Workbench
- Username: `root`
- Password: (kosong atau sesuai setting Anda)

### 2. Copy & Paste seluruh isi file `smartClinic.sql`
File ada di: `c:\Tugas2_15745\SmartClinic\smartClinic.sql`

Atau jalankan command:
```
mysql -u root < c:\Tugas2_15745\SmartClinic\smartClinic.sql
```

### 3. Verifikasi Database ter-setup
```sql
USE smart_clinic;
SHOW TABLES;
SELECT * FROM dokter;  -- Seharusnya kosong dulu
```

## Langkah-langkah Jalankan Aplikasi:

### 1. Buka Terminal PowerShell
```
cd c:\Tugas2_15745\SmartClinic
```

### 2. Rebuild Project
```
mvn clean compile package -DskipTests
```

### 3. Jalankan Aplikasi
```
mvn javafx:run
```

### 4. Test Halaman Data Dokter
1. Klik tombol **➕ Tambah**
2. Isi Form:
   - Nama: Dr. Ahmad
   - Spesialis: Dokter Umum
   - No HP: 08123456789
3. Klik **Simpan**
4. Data akan muncul di tabel

### Catatan
- Jika masih kosong, cek Console untuk error message
- Pastikan MySQL sudah running
- Pastikan smartClinic.sql sudah di-execute

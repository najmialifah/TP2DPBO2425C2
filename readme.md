# 🖥️ Tugas Praktikum 2 DPBO 2024/2025

## 👤 Janji
*Saya Najmi Alifah Hilmiya dengan NIM 2410393 mengerjakan Tugas Praktikum 2 dalam mata kuliah Desain Pemrograman Berorientasi Objek untuk keberkahan-Nya, maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.*

---

## 🏗️ Desain Program
Tema: **Toko Laptop (Inheritance)**
Program ini dibuat untuk menampilkan serta menambah data laptop dengan menerapkan konsep **inheritance**.

### 📌 Struktur Class
1. **Produk**
   - `id` (int)
   - `nama` (string)
   - `harga` (double)
   - `berat` (double)

2. **Elektronik** (extends Produk)
   - `merek` (string)
   - `garansi` (int)
   - `stok` (int)
   - `tahunProduksi` (int)
   - `warna` (string)

3. **Laptop** (extends Elektronik)
   - `processor` (string)
   - `ram` (int)
   - `storage` (int)
   - `ukuranLayar` (double)
   - `sistemOperasi` (string)

4. **Laptop (PHP khusus)**
   - tambahan atribut: `foto_produk`

### ⚙️ Method Utama
- **Constructor** (default & berparameter)  
- **Getter & Setter** untuk semua atribut  
- **printData() / printRow()** → menampilkan data dalam tabel (console / HTML)  

---

## 📌 Desain Diagram
![alt text](<tp 2 dpbo.drawio.png>)

---

## 🛠️ Alur Program

### 1️⃣ C++ / Java / Python
Program berbasis **console** dengan menu sederhana.  
Saat dijalankan, akan ditampilkan **menu utama** dengan pilihan:

1. **Tampilkan Data** → Menampilkan semua laptop yang ada di array/list dalam bentuk tabel.  
   Data awal sudah diisi dengan beberapa laptop flagship (**MacBook Pro, Dell XPS, Asus ROG, Lenovo Legion, HP Victus**).
2. **Tambah Data** → User bisa menambahkan laptop baru dengan cara menginput semua atribut  
   (id, nama, harga, merek, processor, RAM, storage, layar, OS, dll). Data tersebut kemudian disimpan ke array/list.
0. **Keluar** → Mengakhiri program.

Program berjalan dengan **looping**, sehingga menu akan terus tampil ulang sampai user memilih keluar.  

Jadi untuk versi ini, fitur utama yang ada hanya **menampilkan data** dan **menambahkan data baru**.  
Hal ini sesuai dengan arahan soal TP2, di mana fokus utamanya adalah memperlihatkan penerapan **inheritance antar class** (`Produk → Elektronik → Laptop`), bukan CRUD penuh.  

---

### 2️⃣ PHP
- Implementasi inheritance sama (**Produk → Elektronik → Laptop**), tetapi ditambah atribut khusus **foto_produk**.  
- Data laptop dibuat secara **hardcode** di file `Main.php`.  
- Output ditampilkan dalam bentuk **tabel HTML** ketika dijalankan di browser (via XAMPP/localhost).  
- Tabel menampilkan semua atribut produk, termasuk foto produk dalam bentuk gambar.  

## 📷 Dokumentasi
![alt text](CPP/Dokumentasi/CPP.png)
![alt text](PYTHON/Dokumentasi/PYTHON.png)
![alt text](JAVA/Dokumentasi/JAVA.png)
![alt text](PHP/Dokumentasi/PHP.png)
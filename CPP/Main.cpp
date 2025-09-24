#include "Laptop.cpp"

int main() {
    Laptop listLaptop[100]; // Array statis laptop
    int jumlah = 5;         // Jumlah data awal

    // Data awal laptop flagship
    listLaptop[0] = Laptop(1, "Macbook Pro 16", 35000000, 2.1, "Apple", 1, 3, 2023, "Space Gray", "Apple M2 Max", 32, 1024, 16, "MacOS");
    listLaptop[1] = Laptop(2, "Dell XPS 15", 28000000, 1.9, "Dell", 2, 4, 2023, "Platinum Silver", "Intel i9 13th Gen", 32, 1000, 15.6, "Windows 11");
    listLaptop[2] = Laptop(3, "Asus ROG Zephyrus G14", 30000000, 1.7, "Asus", 2, 5, 2023, "Moonlight White", "AMD Ryzen 9 7940HS", 32, 1000, 14, "Windows 11");
    listLaptop[3] = Laptop(4, "Lenovo Legion 7i", 32000000, 2.5, "Lenovo", 2, 2, 2023, "Storm Grey", "Intel i9 13th Gen", 32, 2000, 16, "Windows 11");
    listLaptop[4] = Laptop(5, "HP Victus 16", 22000000, 2.4, "HP", 2, 3, 2023, "Mica Silver", "AMD Ryzen 7 7840HS", 16, 512, 16.1, "Windows 11");

    int pilih;
    do {
        // Menu utama
        cout << "\n=== Menu Toko Laptop ===\n";
        cout << "1. Tampilkan Data\n";
        cout << "2. Tambah Data\n";
        cout << "0. Keluar\n";
        cout << "Pilih menu: ";
        cin >> pilih;

        if (pilih == 1) {
            // Tampilkan tabel data laptop
            cout << "\n--- Daftar Laptop ---\n";
            cout << left << setw(3) << "ID"
                 << setw(22) << "Nama"
                 << setw(12) << "Harga"
                 << setw(8) << "Berat"
                 << setw(12) << "Merek"
                 << setw(8) << "Garansi"
                 << setw(6) << "Stok"
                 << setw(8) << "Tahun"
                 << setw(17) << "Warna"
                 << setw(20) << "Processor"
                 << setw(6) << "RAM"
                 << setw(10) << "Storage"
                 << setw(7) << "Layar"
                 << setw(12) << "OS"
                 << endl;

            cout << string(160, '-') << endl;

            for (int i = 0; i < jumlah; i++) {
                listLaptop[i].printData();
            }
        }
        else if (pilih == 2) {
            // Input data baru
            int id, garansi, stok, tahun, ram, storage;
            double harga, berat, layar;
            string nama, merek, warna, processor, os;

            cout << "Masukkan ID: "; cin >> id;
            cin.ignore();
            cout << "Masukkan Nama: "; getline(cin, nama);
            cout << "Masukkan Harga: "; cin >> harga;
            cout << "Masukkan Berat: "; cin >> berat;
            cin.ignore();
            cout << "Masukkan Merek: "; getline(cin, merek);
            cout << "Masukkan Garansi (tahun): "; cin >> garansi;
            cout << "Masukkan Stok: "; cin >> stok;
            cout << "Masukkan Tahun Produksi: "; cin >> tahun;
            cin.ignore();
            cout << "Masukkan Warna: "; getline(cin, warna);
            cout << "Masukkan Processor: "; getline(cin, processor);
            cout << "Masukkan RAM (GB): "; cin >> ram;
            cout << "Masukkan Storage (GB): "; cin >> storage;
            cout << "Masukkan Ukuran Layar (inci): "; cin >> layar;
            cin.ignore();
            cout << "Masukkan Sistem Operasi: "; getline(cin, os);

            // Simpan ke array
            listLaptop[jumlah] = Laptop(id, nama, harga, berat, merek, garansi, stok, tahun, warna, processor, ram, storage, layar, os);
            jumlah++;

            cout << "Data laptop berhasil ditambahkan!\n";
        }

    } while (pilih != 0);

    cout << "Program selesai.\n";
    return 0;
}
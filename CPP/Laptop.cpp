#include "Elektronik.cpp"

class Laptop : public Elektronik {
private:
    string processor;    // Jenis processor
    int ram;             // RAM dalam GB
    int storage;         // Storage dalam GB
    double ukuranLayar;  // Ukuran layar dalam inci
    string sistemOperasi;// Sistem operasi

public:
    // Constructor default
    Laptop() : Elektronik() {
        processor = ""; ram = 0; storage = 0; ukuranLayar = 0; sistemOperasi = "";
    }

    // Constructor dengan parameter
    Laptop(int id, string nama, double harga, double berat,
           string merek, int garansi, int stok, int tahunProduksi, string warna,
           string processor, int ram, int storage, double ukuranLayar, string sistemOperasi)
        : Elektronik(id, nama, harga, berat, merek, garansi, stok, tahunProduksi, warna) {
        this->processor = processor;
        this->ram = ram;
        this->storage = storage;
        this->ukuranLayar = ukuranLayar;
        this->sistemOperasi = sistemOperasi;
    }

    // Getter
    string getProcessor() { return processor; }
    int getRam() { return ram; }
    int getStorage() { return storage; }
    double getUkuranLayar() { return ukuranLayar; }
    string getSistemOperasi() { return sistemOperasi; }

    // Print detail laptop dalam format tabel
    void printData() {
        cout << left << setw(3) << id
             << setw(22) << nama
             << setw(12) << fixed << setprecision(0) << harga
             << setw(8) << fixed << setprecision(1) << berat
             << setw(12) << merek
             << setw(8) << garansi
             << setw(6) << stok
             << setw(8) << tahunProduksi
             << setw(17) << warna
             << setw(20) << processor
             << setw(6) << ram
             << setw(10) << storage
             << setw(7) << ukuranLayar
             << setw(12) << sistemOperasi
             << endl;
    }
};
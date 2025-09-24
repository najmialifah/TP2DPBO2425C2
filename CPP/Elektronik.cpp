#include "Produk.cpp"

class Elektronik : public Produk {
protected:
    string merek;       // Merek elektronik
    int garansi;        // Lama garansi (tahun)
    int stok;           // Jumlah stok barang
    int tahunProduksi;  // Tahun produksi
    string warna;       // Warna produk

public:
    // Constructor default
    Elektronik() : Produk() {
        merek = ""; garansi = 0; stok = 0; tahunProduksi = 0; warna = "";
    }

    // Constructor dengan parameter
    Elektronik(int id, string nama, double harga, double berat,
               string merek, int garansi, int stok, int tahunProduksi, string warna)
        : Produk(id, nama, harga, berat) {
        this->merek = merek;
        this->garansi = garansi;
        this->stok = stok;
        this->tahunProduksi = tahunProduksi;
        this->warna = warna;
    }

    // Getter
    string getMerek() { return merek; }
    int getGaransi() { return garansi; }
    int getStok() { return stok; }
    int getTahunProduksi() { return tahunProduksi; }
    string getWarna() { return warna; }
};
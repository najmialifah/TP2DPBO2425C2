#include <iostream>
#include <iomanip>
using namespace std;

class Produk {
protected:
    int id;         // ID produk
    string nama;    // Nama produk
    double harga;   // Harga produk
    double berat;   // Berat produk

public:
    // Constructor default
    Produk() {
        id = 0; nama = ""; harga = 0; berat = 0;
    }

    // Constructor dengan parameter
    Produk(int id, string nama, double harga, double berat) {
        this->id = id;
        this->nama = nama;
        this->harga = harga;
        this->berat = berat;
    }

    // Getter (akses nilai atribut)
    int getId() { return id; }
    string getNama() { return nama; }
    double getHarga() { return harga; }
    double getBerat() { return berat; }
};
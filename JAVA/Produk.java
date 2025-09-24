// Class Produk
// Superclass dengan atribut dasar semua produk
public class Produk {
    protected int id;        // ID unik produk
    protected String nama;   // Nama produk
    protected double harga;  // Harga produk
    protected double berat;  // Berat produk (kg)

    // Constructor default (nilai awal kosong/nol)
    public Produk() {
        this.id = 0;
        this.nama = "";
        this.harga = 0;
        this.berat = 0;
    }

    // Constructor dengan parameter
    public Produk(int id, String nama, double harga, double berat) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.berat = berat;
    }

    // Getter (akses nilai atribut)
    public int getId() { return id; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public double getBerat() { return berat; }
}
// Class Elektronik
// Subclass dari Produk (inheritance)
// Menambahkan atribut khusus barang elektronik
public class Elektronik extends Produk {
    protected String merek;      // Merek barang
    protected int garansi;       // Lama garansi (tahun)
    protected int stok;          // Jumlah stok tersedia
    protected int tahunProduksi; // Tahun produksi
    protected String warna;      // Warna barang

    // Constructor default
    public Elektronik() {
        super(); // panggil constructor Produk
        this.merek = "";
        this.garansi = 0;
        this.stok = 0;
        this.tahunProduksi = 0;
        this.warna = "";
    }

    // Constructor dengan parameter lengkap
    public Elektronik(int id, String nama, double harga, double berat,
                      String merek, int garansi, int stok, int tahunProduksi, String warna) {
        super(id, nama, harga, berat); // panggil constructor Produk
        this.merek = merek;
        this.garansi = garansi;
        this.stok = stok;
        this.tahunProduksi = tahunProduksi;
        this.warna = warna;
    }

    // Getter
    public String getMerek() { return merek; }
    public int getGaransi() { return garansi; }
    public int getStok() { return stok; }
    public int getTahunProduksi() { return tahunProduksi; }
    public String getWarna() { return warna; }
}
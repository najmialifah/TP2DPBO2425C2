// Class Laptop
// Subclass dari Elektronik
// Menambahkan atribut khusus laptop
public class Laptop extends Elektronik {
    private String processor;   // Jenis processor
    private int ram;            // RAM (GB)
    private int storage;        // Storage (GB)
    private double layar;       // Ukuran layar (inci)
    private String os;          // Sistem operasi

    // Constructor default
    public Laptop() {
        super();
        this.processor = "";
        this.ram = 0;
        this.storage = 0;
        this.layar = 0;
        this.os = "";
    }

    // Constructor dengan parameter lengkap
    public Laptop(int id, String nama, double harga, double berat,
                  String merek, int garansi, int stok, int tahunProduksi, String warna,
                  String processor, int ram, int storage, double layar, String os) {
        super(id, nama, harga, berat, merek, garansi, stok, tahunProduksi, warna);
        this.processor = processor;
        this.ram = ram;
        this.storage = storage;
        this.layar = layar;
        this.os = os;
    }

    // Getter
    public String getProcessor() { return processor; }
    public int getRam() { return ram; }
    public int getStorage() { return storage; }
    public double getLayar() { return layar; }
    public String getOs() { return os; }

    // Print data laptop dalam format tabel
    public void printData() {
        System.out.printf("%-3d %-22s %-12.0f %-8.1f %-12s %-8d %-6d %-8d %-17s %-20s %-6d %-10d %-7.1f %-12s\n",
                id, nama, harga, berat, merek, garansi, stok, tahunProduksi, warna,
                processor, ram, storage, layar, os);
    }
}
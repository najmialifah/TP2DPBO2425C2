import java.util.Scanner;

// Main Program (Entry Point)
// Menyediakan menu interaktif: tampilkan data & tambah data
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Laptop[] listLaptop = new Laptop[100]; // Array untuk simpan data laptop
        int jumlah = 5; // Data awal ada 5

        // Data awal laptop flagship
        listLaptop[0] = new Laptop(1, "Macbook Pro 16", 35000000, 2.1, "Apple", 1, 3, 2023, "Space Gray", "Apple M2 Max", 32, 1024, 16, "MacOS");
        listLaptop[1] = new Laptop(2, "Dell XPS 15", 28000000, 1.9, "Dell", 2, 4, 2023, "Platinum Silver", "Intel i9 13th Gen", 32, 1000, 15.6, "Windows 11");
        listLaptop[2] = new Laptop(3, "Asus ROG Zephyrus G14", 30000000, 1.7, "Asus", 2, 5, 2023, "Moonlight White", "AMD Ryzen 9 7940HS", 32, 1000, 14, "Windows 11");
        listLaptop[3] = new Laptop(4, "Lenovo Legion 7i", 32000000, 2.5, "Lenovo", 2, 2, 2023, "Storm Grey", "Intel i9 13th Gen", 32, 2000, 16, "Windows 11");
        listLaptop[4] = new Laptop(5, "HP Victus 16", 22000000, 2.4, "HP", 2, 3, 2023, "Mica Silver", "AMD Ryzen 7 7840HS", 16, 512, 16.1, "Windows 11");

        int pilih;
        do {
            // Menu utama
            System.out.println("\n=== Menu Toko Laptop ===");
            System.out.println("1. Tampilkan Data");
            System.out.println("2. Tambah Data");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine(); // buang newline

            if (pilih == 1) {
                // Tampilkan tabel data laptop
                System.out.printf("%-3s %-22s %-12s %-8s %-12s %-8s %-6s %-8s %-17s %-20s %-6s %-10s %-7s %-12s\n",
                        "ID", "Nama", "Harga", "Berat", "Merek", "Garansi", "Stok", "Tahun",
                        "Warna", "Processor", "RAM", "Storage", "Layar", "OS");
                System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                for (int i = 0; i < jumlah; i++) {
                    listLaptop[i].printData();
                }
            } else if (pilih == 2) {
                // Tambah data baru (input dari user)
                System.out.print("Masukkan ID: "); int id = sc.nextInt(); sc.nextLine();
                System.out.print("Masukkan Nama: "); String nama = sc.nextLine();
                System.out.print("Masukkan Harga: "); double harga = sc.nextDouble();
                System.out.print("Masukkan Berat: "); double berat = sc.nextDouble(); sc.nextLine();
                System.out.print("Masukkan Merek: "); String merek = sc.nextLine();
                System.out.print("Masukkan Garansi (tahun): "); int garansi = sc.nextInt();
                System.out.print("Masukkan Stok: "); int stok = sc.nextInt();
                System.out.print("Masukkan Tahun Produksi: "); int tahun = sc.nextInt(); sc.nextLine();
                System.out.print("Masukkan Warna: "); String warna = sc.nextLine();
                System.out.print("Masukkan Processor: "); String processor = sc.nextLine();
                System.out.print("Masukkan RAM (GB): "); int ram = sc.nextInt();
                System.out.print("Masukkan Storage (GB): "); int storage = sc.nextInt();
                System.out.print("Masukkan Ukuran Layar (inci): "); double layar = sc.nextDouble(); sc.nextLine();
                System.out.print("Masukkan Sistem Operasi: "); String os = sc.nextLine();

                // Tambahkan ke array
                listLaptop[jumlah] = new Laptop(id, nama, harga, berat, merek, garansi, stok, tahun, warna, processor, ram, storage, layar, os);
                jumlah++;
                System.out.println("Data laptop berhasil ditambahkan!");
            }

        } while (pilih != 0);

        System.out.println("Program selesai.");
        sc.close();
    }
}
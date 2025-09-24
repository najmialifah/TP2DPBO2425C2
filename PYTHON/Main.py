from Laptop import Laptop

# Main Program
# Menyediakan menu interaktif:
# - Tampilkan data laptop
# - Tambah data laptop baru
def main():
    listLaptop = []

    # Data awal laptop flagship
    listLaptop.append(Laptop(1, "Macbook Pro 16", 35000000, 2.1, "Apple", 1, 3, 2023, "Space Gray", "Apple M2 Max", 32, 1024, 16, "MacOS"))
    listLaptop.append(Laptop(2, "Dell XPS 15", 28000000, 1.9, "Dell", 2, 4, 2023, "Platinum Silver", "Intel i9 13th Gen", 32, 1000, 15.6, "Windows 11"))
    listLaptop.append(Laptop(3, "Asus ROG Zephyrus G14", 30000000, 1.7, "Asus", 2, 5, 2023, "Moonlight White", "AMD Ryzen 9 7940HS", 32, 1000, 14, "Windows 11"))
    listLaptop.append(Laptop(4, "Lenovo Legion 7i", 32000000, 2.5, "Lenovo", 2, 2, 2023, "Storm Grey", "Intel i9 13th Gen", 32, 2000, 16, "Windows 11"))
    listLaptop.append(Laptop(5, "HP Victus 16", 22000000, 2.4, "HP", 2, 3, 2023, "Mica Silver", "AMD Ryzen 7 7840HS", 16, 512, 16.1, "Windows 11"))

    while True:
        # Menu utama
        print("\n=== Menu Toko Laptop ===")
        print("1. Tampilkan Data")
        print("2. Tambah Data")
        print("0. Keluar")
        pilih = input("Pilih menu: ")

        if pilih == "1":
            # Tampilkan tabel data laptop
            print("\n--- Daftar Laptop ---")
            print(f"{'ID':<3} {'Nama':<22} {'Harga':<12} {'Berat':<8} {'Merek':<12} {'Garansi':<8} {'Stok':<6} {'Tahun':<8} "
                  f"{'Warna':<15} {'Processor':<20} {'RAM':<6} {'Storage':<10} {'Layar':<7} {'OS':<12}")
            print("-" * 160)
            for l in listLaptop:
                l.print_data()

        elif pilih == "2":
            # Input data baru
            id = int(input("Masukkan ID: "))
            nama = input("Masukkan Nama: ")
            harga = float(input("Masukkan Harga: "))
            berat = float(input("Masukkan Berat: "))
            merek = input("Masukkan Merek: ")
            garansi = int(input("Masukkan Garansi (tahun): "))
            stok = int(input("Masukkan Stok: "))
            tahun = int(input("Masukkan Tahun Produksi: "))
            warna = input("Masukkan Warna: ")
            processor = input("Masukkan Processor: ")
            ram = int(input("Masukkan RAM (GB): "))
            storage = int(input("Masukkan Storage (GB): "))
            layar = float(input("Masukkan Ukuran Layar (inci): "))
            os = input("Masukkan Sistem Operasi: ")

            # Tambahkan laptop baru ke list
            listLaptop.append(Laptop(id, nama, harga, berat, merek, garansi, stok, tahun, warna, processor, ram, storage, layar, os))
            print("Data laptop berhasil ditambahkan!")

        elif pilih == "0":
            # Keluar program
            print("Program selesai.")
            break
        else:
            print("Pilihan tidak valid!")

# Entry point
if __name__ == "__main__":
    main()
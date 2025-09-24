from Elektronik import Elektronik

# Class Laptop
# Turunan dari Elektronik
# Laptop memiliki atribut tambahan: processor, RAM, storage, layar, OS
class Laptop(Elektronik):
    def __init__(self, id=0, nama="", harga=0.0, berat=0.0,
                 merek="", garansi=0, stok=0, tahun=0, warna="",
                 processor="", ram=0, storage=0, layar=0.0, os=""):
        # Panggil constructor Elektronik
        super().__init__(id, nama, harga, berat, merek, garansi, stok, tahun, warna)
        self.processor = processor  # Jenis processor
        self.ram = ram              # RAM (GB)
        self.storage = storage      # Storage (GB)
        self.layar = layar          # Ukuran layar (inci)
        self.os = os                # Sistem Operasi

    # Getter
    def get_processor(self):
        return self.processor

    def get_ram(self):
        return self.ram

    def get_storage(self):
        return self.storage

    def get_layar(self):
        return self.layar

    def get_os(self):
        return self.os

    # Menampilkan data laptop dalam format tabel
    def print_data(self):
        print(f"{self.id:<3} {self.nama:<22} {self.harga:<12.0f} {self.berat:<8.1f} "
              f"{self.merek:<12} {self.garansi:<8} {self.stok:<6} {self.tahun:<8} "
              f"{self.warna:<15} {self.processor:<20} {self.ram:<6} {self.storage:<10} "
              f"{self.layar:<7.1f} {self.os:<12}")
from Produk import Produk

# Class Elektronik
# Turunan dari Produk
# Menambahkan atribut khusus barang elektronik
class Elektronik(Produk):
    def __init__(self, id=0, nama="", harga=0.0, berat=0.0,
                 merek="", garansi=0, stok=0, tahun=0, warna=""):
        super().__init__(id, nama, harga, berat)  # Panggil constructor Produk
        self.merek = merek              # Merek produk
        self.garansi = garansi          # Lama garansi (tahun)
        self.stok = stok                # Jumlah stok barang
        self.tahun = tahun              # Tahun produksi
        self.warna = warna              # Warna produk

    # Getter
    def get_merek(self):
        return self.merek

    def get_garansi(self):
        return self.garansi

    def get_stok(self):
        return self.stok

    def get_tahun(self):
        return self.tahun

    def get_warna(self):
        return self.warna
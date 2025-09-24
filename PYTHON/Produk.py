# Class Produk
# Superclass untuk semua jenis produk
# Memiliki atribut dasar: id, nama, harga, berat
class Produk:
    def __init__(self, id=0, nama="", harga=0.0, berat=0.0):
        self.id = id            # ID unik produk
        self.nama = nama        # Nama produk
        self.harga = harga      # Harga produk
        self.berat = berat      # Berat produk (kg)

    # Getter
    def get_id(self):
        return self.id

    def get_nama(self):
        return self.nama

    def get_harga(self):
        return self.harga

    def get_berat(self):
        return self.berat
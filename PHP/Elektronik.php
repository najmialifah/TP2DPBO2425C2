<?php
require_once "Produk.php";
// Class Elektronik
// Turunan dari Produk
// Menambahkan atribut khusus elektronik
class Elektronik extends Produk {
    protected $merek;        // Merek barang
    protected $garansi;      // Lama garansi (tahun)
    protected $stok;         // Jumlah stok barang
    protected $tahun;        // Tahun produksi
    protected $warna;        // Warna barang

    // Constructor
    public function __construct($id=0, $nama="", $harga=0, $berat=0, $foto="",
                                $merek="", $garansi=0, $stok=0, $tahun=0, $warna="") {
        parent::__construct($id, $nama, $harga, $berat, $foto);
        $this->merek = $merek;
        $this->garansi = $garansi;
        $this->stok = $stok;
        $this->tahun = $tahun;
        $this->warna = $warna;
    }

    // Getter
    public function getMerek() { return $this->merek; }
    public function getGaransi() { return $this->garansi; }
    public function getStok() { return $this->stok; }
    public function getTahun() { return $this->tahun; }
    public function getWarna() { return $this->warna; }
}
?>
<?php
// Class Produk
// Superclass dengan atribut dasar
class Produk {
    protected $id;        // ID produk
    protected $nama;      // Nama produk
    protected $harga;     // Harga produk
    protected $berat;     // Berat produk (kg)
    protected $foto;      // Foto produk (path file gambar)

    // Constructor
    public function __construct($id=0, $nama="", $harga=0, $berat=0, $foto="") {
        $this->id = $id;
        $this->nama = $nama;
        $this->harga = $harga;
        $this->berat = $berat;
        $this->foto = $foto;
    }

    // Getter
    public function getId() { return $this->id; }
    public function getNama() { return $this->nama; }
    public function getHarga() { return $this->harga; }
    public function getBerat() { return $this->berat; }
    public function getFoto() { return $this->foto; }
}
?>
<?php
require_once "Elektronik.php";

// Class Laptop
// Turunan dari Elektronik
// Laptop punya atribut tambahan
class Laptop extends Elektronik {
    private $processor;   // Jenis processor
    private $ram;         // RAM (GB)
    private $storage;     // Storage (GB)
    private $layar;       // Ukuran layar (inci)
    private $os;          // Sistem Operasi

    // Constructor
    public function __construct($id=0, $nama="", $harga=0, $berat=0, $foto="",
                                $merek="", $garansi=0, $stok=0, $tahun=0, $warna="",
                                $processor="", $ram=0, $storage=0, $layar=0.0, $os="") {
        parent::__construct($id, $nama, $harga, $berat, $foto, $merek, $garansi, $stok, $tahun, $warna);
        $this->processor = $processor;
        $this->ram = $ram;
        $this->storage = $storage;
        $this->layar = $layar;
        $this->os = $os;
    }

    // Getter
    public function getProcessor() { return $this->processor; }
    public function getRam() { return $this->ram; }
    public function getStorage() { return $this->storage; }
    public function getLayar() { return $this->layar; }
    public function getOs() { return $this->os; }

    // Cetak data laptop dalam bentuk tabel HTML
    public function printData() {
        echo "<tr>";
        echo "<td>{$this->id}</td>";
        echo "<td>{$this->nama}</td>";
        echo "<td>{$this->harga}</td>";
        echo "<td>{$this->berat}</td>";
        echo "<td><img src='{$this->foto}' alt='{$this->nama}' width='80'></td>";
        echo "<td>{$this->merek}</td>";
        echo "<td>{$this->garansi}</td>";
        echo "<td>{$this->stok}</td>";
        echo "<td>{$this->tahun}</td>";
        echo "<td>{$this->warna}</td>";
        echo "<td>{$this->processor}</td>";
        echo "<td>{$this->ram}</td>";
        echo "<td>{$this->storage}</td>";
        echo "<td>{$this->layar}</td>";
        echo "<td>{$this->os}</td>";
        echo "</tr>";
    }
}
?>
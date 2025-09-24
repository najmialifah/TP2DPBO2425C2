<?php
require_once "Laptop.php";
// Main Program
// Menampilkan data laptop dalam tabel HTML
// Data awal laptop flagship
$listLaptop = [
    new Laptop(1, "Macbook Pro 16", 35000000, 2.1, "images/macbook.jpg", "Apple", 1, 3, 2023, "Space Gray", "Apple M2 Max", 32, 1024, 16, "MacOS"),
    new Laptop(2, "Dell XPS 15", 28000000, 1.9, "images/dellxps.jpg", "Dell", 2, 4, 2023, "Platinum Silver", "Intel i9 13th Gen", 32, 1000, 15.6, "Windows 11"),
    new Laptop(3, "Asus ROG Zephyrus G14", 30000000, 1.7, "images/zephyrus.jpg", "Asus", 2, 5, 2023, "Moonlight White", "AMD Ryzen 9 7940HS", 32, 1000, 14, "Windows 11"),
    new Laptop(4, "Lenovo Legion 7i", 32000000, 2.5, "images/legion.jpg", "Lenovo", 2, 2, 2023, "Storm Grey", "Intel i9 13th Gen", 32, 2000, 16, "Windows 11"),
    new Laptop(5, "HP Victus 16", 22000000, 2.4, "images/victus.jpg", "HP", 2, 3, 2023, "Mica Silver", "AMD Ryzen 7 7840HS", 16, 512, 16.1, "Windows 11")
];
?>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <title>Daftar Laptop</title>
    <style>
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        th { background-color: #eee; }
    </style>
</head>
<body>
    <h2>Daftar Laptop Flagship</h2>
    <table>
        <tr>
            <th>ID</th><th>Nama</th><th>Harga</th><th>Berat</th><th>Foto</th>
            <th>Merek</th><th>Garansi</th><th>Stok</th><th>Tahun</th><th>Warna</th>
            <th>Processor</th><th>RAM</th><th>Storage</th><th>Layar</th><th>OS</th>
        </tr>
        <?php
        // Cetak tiap laptop dalam tabel
        foreach ($listLaptop as $laptop) {
            $laptop->printData();
        }
        ?>
    </table>
</body>
</html>

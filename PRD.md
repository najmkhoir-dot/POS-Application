
# Product Requirements Document (PRD)
# Aplikasi Kasir (Point of Sales)

## 1. Project Overview

Aplikasi Kasir (Point of Sales) merupakan aplikasi yang digunakan untuk membantu proses penjualan barang, pengelolaan stok, perhitungan pembayaran, dan pencatatan riwayat transaksi.

## 2. Core User Flows

### A. Pengelolaan Barang
1. Admin memasukkan kode barang.
2. Admin memasukkan nama barang.
3. Admin memasukkan harga barang.
4. Admin memasukkan jumlah stok.
5. Sistem memvalidasi data barang.
6. Sistem menyimpan data barang.

### B. Proses Transaksi
1. Kasir membuka menu transaksi.
2. Kasir memilih barang yang dibeli pelanggan.
3. Kasir memasukkan jumlah barang.
4. Sistem memeriksa ketersediaan stok.
5. Sistem menghitung subtotal setiap barang.
6. Sistem menghitung total pembayaran.
7. Kasir memasukkan jumlah uang pelanggan.
8. Sistem menghitung kembalian.
9. Sistem menyimpan transaksi.
10. Sistem mengurangi stok barang.

### C. Riwayat Transaksi
1. Kasir atau admin membuka menu riwayat.
2. Sistem menampilkan daftar transaksi.
3. Pengguna memilih transaksi untuk melihat detail.
4. Sistem menampilkan barang, jumlah, total, dan pembayaran.

## 3. Data Model & Schema

### Entity Product
- productId: String
- productName: String
- price: Double
- stock: Integer

### Entity CartItem
- product: Product
- quantity: Integer
- subtotal: Double

### Entity Transaction
- transactionId: String
- items: List<CartItem>
- total: Double
- paidAmount: Double
- change: Double
- createdAt: Date

## 4. Tech Stack & Constraints

- Bahasa pemrograman: Java JDK 17.
- Arsitektur: Model-View-Controller (MVC).
- IDE: IntelliJ IDEA.
- Version Control: Git.
- Antarmuka: Console.

### Aturan Arsitektur
- Model bertanggung jawab terhadap data dan aturan bisnis.
- View bertanggung jawab terhadap tampilan.
- Controller mengatur aliran data antara Model dan View.

### Constraints
- Dilarang menggunakan instanceof untuk menentukan perilaku bisnis.
- Dilarang mencampurkan logika tampilan dengan Model.
- Setiap class harus memiliki tanggung jawab yang jelas.
- Validasi input wajib dilakukan.
- Harga dan jumlah barang tidak boleh bernilai negatif atau nol.
- Pembelian tidak boleh melebihi stok.
- Kredensial tidak boleh ditulis langsung di dalam kode.

## 5. Acceptance Criteria

1. Sistem dapat menambahkan data barang.
2. Sistem dapat menampilkan daftar barang.
3. Sistem dapat memproses transaksi penjualan.
4. Sistem menolak jumlah pembelian yang melebihi stok.
5. Sistem menolak harga barang yang tidak valid.
6. Sistem dapat menghitung subtotal dan total pembayaran dengan benar.
7. Sistem dapat menghitung uang kembalian.
8. Sistem menolak pembayaran yang kurang dari total transaksi.
9. Sistem mengurangi stok setelah transaksi berhasil.
10. Sistem menyimpan riwayat transaksi.
11. Program memisahkan Model, View, dan Controller.
12. Program dapat dijalankan tanpa kesalahan.


# Project Context & Engineering Rules
# Aplikasi Kasir (Point of Sales)

## 1. Prinsip Desain SOLID

### Single Responsibility Principle (SRP)
Setiap class hanya mempunyai satu tanggung jawab.
Pisahkan Model, View, dan Controller.

### Open/Closed Principle (OCP)
Class harus terbuka untuk pengembangan tetapi tertutup
terhadap perubahan yang tidak diperlukan.
Gunakan interface atau abstraksi apabila diperlukan.

### Liskov Substitution Principle (LSP)
Subclass harus dapat menggantikan superclass tanpa
merusak fungsi program.

### Interface Segregation Principle (ISP)
Gunakan interface yang spesifik dan tidak memaksakan
class mengimplementasikan method yang tidak diperlukan.

### Dependency Inversion Principle (DIP)
Modul tingkat tinggi harus bergantung pada abstraksi.

## 2. Arsitektur MVC

- Model: Mengelola data barang dan transaksi.
- View: Mengelola tampilan menu dan informasi.
- Controller: Mengatur komunikasi antara Model dan View.

## 3. Clean Code

- Gunakan nama class dan variabel yang jelas.
- Gunakan PascalCase untuk nama class.
- Gunakan camelCase untuk variabel dan method.
- Setiap method hanya melakukan satu tugas.
- Hindari kode yang berulang.
- Hindari penggunaan variabel yang tidak diperlukan.
- Gunakan komentar hanya jika diperlukan.

## 4. Defensive Programming

- Validasi seluruh input pengguna.
- Harga barang harus lebih dari nol.
- Jumlah pembelian harus lebih dari nol.
- Stok tidak boleh negatif.
- Pembelian tidak boleh melebihi stok.
- Pembayaran tidak boleh kurang dari total.
- Gunakan exception untuk menangani kesalahan input.

## 5. Aturan Keamanan

- Jangan menyimpan password atau API key secara langsung.
- Jangan menampilkan informasi sensitif.
- Validasi input sebelum memproses transaksi.

## 6. Aturan Pengembangan AI

- Selalu baca PRD.md sebelum menulis kode.
- Selalu baca todo.md untuk mengetahui tugas.
- Selalu ikuti aturan dalam CLAUDE.md.
- Kerjakan satu task dalam satu waktu.
- Gunakan tahapan Explore, Plan, Implement, Verify.
- Jangan mengubah fitur lain di luar task yang sedang dikerjakan.
- Jelaskan setiap perubahan kode.
- Jalankan pengujian setelah implementasi.
- Tunggu persetujuan pengguna sebelum implementasi
  jika sedang menggunakan Plan Mode.

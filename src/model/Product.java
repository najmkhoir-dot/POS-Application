package model;

public class Product {
    private final String productId;
    private String productName;
    private double price;
    private int stock;

    public Product(String productId, String productName, double price, int stock) {
        if (productId == null || productId.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode barang tidak boleh kosong.");
        }
        this.productId = productId.trim();
        setProductName(productName);
        setPrice(price);
        setStock(stock);
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama barang tidak boleh kosong.");
        }
        this.productName = productName.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Harga barang harus lebih dari nol.");
        }
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("Stok barang tidak boleh negatif.");
        }
        this.stock = stock;
    }

    public boolean hasEnoughStock(int quantity) {
        return quantity > 0 && quantity <= this.stock;
    }

    public void reduceStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Jumlah pengurangan stok harus lebih dari nol.");
        }
        if (quantity > this.stock) {
            throw new IllegalArgumentException("Jumlah pembelian melebihi stok yang tersedia.");
        }
        this.stock -= quantity;
    }
}

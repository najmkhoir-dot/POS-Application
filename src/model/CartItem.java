package model;

public class CartItem {
    private final Product product;
    private int quantity;
    private double subtotal;

    public CartItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Barang tidak boleh null.");
        }
        this.product = product;
        setQuantity(quantity);
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Jumlah pembelian harus lebih dari nol.");
        }
        if (!product.hasEnoughStock(quantity)) {
            throw new IllegalArgumentException("Jumlah pembelian melebihi stok yang tersedia.");
        }
        this.quantity = quantity;
        recalculateSubtotal();
    }

    public double getSubtotal() {
        return subtotal;
    }

    private void recalculateSubtotal() {
        this.subtotal = product.getPrice() * quantity;
    }
}

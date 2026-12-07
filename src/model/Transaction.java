package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class Transaction {
    private final String transactionId;
    private final List<CartItem> items;
    private final double total;
    private final double paidAmount;
    private final double change;
    private final Date createdAt;

    public Transaction(String transactionId, List<CartItem> items, double paidAmount, Date createdAt) {
        if (transactionId == null || transactionId.trim().isEmpty()) {
            throw new IllegalArgumentException("ID transaksi tidak boleh kosong.");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Daftar item transaksi tidak boleh kosong.");
        }
        for (CartItem item : items) {
            if (item == null) {
                throw new IllegalArgumentException("Item dalam transaksi tidak boleh null.");
            }
        }

        double calculatedTotal = calculateTotal(items);
        if (calculatedTotal <= 0) {
            throw new IllegalArgumentException("Total transaksi harus lebih dari nol.");
        }
        if (paidAmount < calculatedTotal) {
            throw new IllegalArgumentException("Pembayaran tidak boleh kurang dari total transaksi.");
        }

        this.transactionId = transactionId.trim();
        this.items = Collections.unmodifiableList(new ArrayList<>(items));
        this.total = calculatedTotal;
        this.paidAmount = paidAmount;
        this.change = paidAmount - calculatedTotal;
        this.createdAt = (createdAt != null) ? new Date(createdAt.getTime()) : new Date();
    }

    private double calculateTotal(List<CartItem> items) {
        double sum = 0.0;
        for (CartItem item : items) {
            sum += item.getSubtotal();
        }
        return sum;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getChange() {
        return change;
    }

    public Date getCreatedAt() {
        return new Date(createdAt.getTime());
    }
}

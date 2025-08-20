package edu.pahana.model;

import java.util.List;

public class Bill {
    private int id;
    private int customerId;
    private String date;
    private double total;
    private List<BillItem> items;

    public Bill() {}

    public Bill(int id, int customerId, String date, double total) {
        this.id = id;
        this.customerId = customerId;
        this.date = date;
        this.total = total;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public List<BillItem> getItems() { return items; }
    public void setItems(List<BillItem> items) { this.items = items; }
}

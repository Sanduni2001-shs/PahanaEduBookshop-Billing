package edu.pahana.dao;

import edu.pahana.config.Database;
import edu.pahana.model.Bill;
import edu.pahana.model.BillItem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillDAO {

    // Save a bill and its items
    public int createBill(Bill bill) {
        String insertBill = "INSERT INTO bills (customer_id, date, total) VALUES (?, ?, ?)";
        String insertItem = "INSERT INTO bill_items (bill_id, item_id, quantity, price) VALUES (?, ?, ?, ?)";
        int billId = 0;

        try (Connection conn = Database.getConnection()) {
            conn.setAutoCommit(false);

            // Insert bill
            try (PreparedStatement stmt = conn.prepareStatement(insertBill, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setInt(1, bill.getCustomerId());
                stmt.setString(2, bill.getDate());
                stmt.setDouble(3, bill.getTotal());
                stmt.executeUpdate();

                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    billId = rs.getInt(1);
                }
            }

            // Insert bill items
            try (PreparedStatement stmt = conn.prepareStatement(insertItem)) {
                for (BillItem item : bill.getItems()) {
                    stmt.setInt(1, billId);
                    stmt.setInt(2, item.getItemId());
                    stmt.setInt(3, item.getQuantity());
                    stmt.setDouble(4, item.getPrice());
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }

            conn.commit();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return billId;
    }

    // Get bill with items
    public Bill getBill(int id) {
        String sqlBill = "SELECT * FROM bills WHERE id=?";
        String sqlItems = "SELECT * FROM bill_items WHERE bill_id=?";
        Bill bill = null;

        try (Connection conn = Database.getConnection()) {
            try (PreparedStatement stmt = conn.prepareStatement(sqlBill)) {
                stmt.setInt(1, id);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    bill = new Bill(
                            rs.getInt("id"),
                            rs.getInt("customer_id"),
                            rs.getString("date"),
                            rs.getDouble("total")
                    );
                }
            }

            if (bill != null) {
                List<BillItem> items = new ArrayList<>();
                try (PreparedStatement stmt = conn.prepareStatement(sqlItems)) {
                    stmt.setInt(1, id);
                    ResultSet rs = stmt.executeQuery();
                    while (rs.next()) {
                        items.add(new BillItem(
                                rs.getInt("id"),
                                rs.getInt("bill_id"),
                                rs.getInt("item_id"),
                                rs.getInt("quantity"),
                                rs.getDouble("price")
                        ));
                    }
                }
                bill.setItems(items);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return bill;
    }
}

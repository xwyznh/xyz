package com.mycompany.xy;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

public class PaymentDAO {

    public static void addPayment(Payment p) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO payment (GuestID, Amount, date) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, p.getGuestID());
            stmt.setDouble(2, p.getAmount());
            java.sql.Date sqlDate = new java.sql.Date(p.getDate().getTime());
            stmt.setDate(3, sqlDate);
            stmt.executeUpdate();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Payment error: " + ex.getMessage());
        }
    }
}

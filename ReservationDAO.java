package com.mycompany.xy;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationDAO {

    public static void insert(Reservation r) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO reservations (guestID, roomID, checkIn, checkOut) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, r.getGuestID());
            ps.setInt(2, r.getRoomID());
            ps.setDate(3, new java.sql.Date(r.getCheckIn().getTime()));
            ps.setDate(4, new java.sql.Date(r.getCheckOut().getTime()));

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Reservation> getAll() {
        List<Reservation> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM reservations";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Reservation r = new Reservation();
                r.setReservationID(rs.getInt("reservationID"));
                r.setGuestID(rs.getInt("guestID"));
                r.setRoomID(rs.getInt("roomID"));
                r.setCheckIn(rs.getDate("checkIn"));
                r.setCheckOut(rs.getDate("checkOut"));

                list.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void delete(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("DELETE FROM reservations WHERE reservationID = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package com.mycompany.xy;

import java.awt.event.*;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class ReservationController {

    ReservationView rv;
    int selectedGuestID = -1;

    // FIXED: Correct constructor (no extra parameters)
    public ReservationController(ReservationView view, int GuestID) {
        rv = view;

        loadGuestTable();
        addRowSelection();
        rv.reserveBTN.addActionListener(new ReserveAction());
    }

    private void loadGuestTable() {
        List<Guest> list = GuestDAO.getAll();
        DefaultTableModel model = (DefaultTableModel) rv.jTable1.getModel();
        model.setRowCount(0);

        for (Guest g : list) {
            Object[] row = {
                g.getGuestID(),
                g.getFirstName(),
                g.getLastName(),
                g.getAddress(),
                g.getPhoneNumber()
            };
            model.addRow(row);
        }
    }

    private void addRowSelection() {
        rv.jTable1.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                int row = rv.jTable1.getSelectedRow();
                if (row >= 0) {
                    selectedGuestID = Integer.parseInt(rv.jTable1.getValueAt(row, 0).toString());
                }
            }
        });
    }

    class ReserveAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            reserve();
        }
    }

    private void reserve() {
        try {
            // SELECT GUEST
            if (selectedGuestID == -1) {
                JOptionPane.showMessageDialog(null, "Please select a guest first.");
                return;
            }

            // SELECT ROOM
            String roomType = rv.roomBox.getSelectedItem().toString();
            Room room = RoomDAO.getByName(roomType);  // FIXED ✔

            if (room == null) {
                JOptionPane.showMessageDialog(null, "Room not found!");
                return;
            }

            int roomID = room.getRoomID();

            // DATE PICKERS
            java.util.Date checkIn = rv.jDateChooser1.getDate();
            java.util.Date checkOut = rv.jDateChooser2.getDate();

            if (checkIn == null || checkOut == null) {
                JOptionPane.showMessageDialog(null, "Please choose both dates.");
                return;
            }

            // SAVE RESERVATION
            Reservation r = new Reservation();
            r.setGuestID(selectedGuestID);
            r.setRoomID(roomID);
            r.setCheckIn(checkIn);
            r.setCheckOut(checkOut);

            ReservationDAO.insert(r);   // FIXED ✔

            JOptionPane.showMessageDialog(null, "Reservation Successful!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }
}

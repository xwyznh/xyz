package com.mycompany.xy;

import java.util.List;
import javax.swing.table.DefaultTableModel;

public class RoomController {

    RoomView rv;
    Room selectedRoom = null;

    public RoomController(RoomView view) {
        rv = view;

        loadRoomTable();
        addRowSelection();
    }

    private void loadRoomTable() {
        List<Room> list = RoomDAO.getAll();
        DefaultTableModel model = (DefaultTableModel) rv.jTable2.getModel();
        model.setRowCount(0);

        for (Room r : list) {
            Object[] row = {
                r.getRoomID(),
                r.getRoomType(),
                r.getPrice(),
                r.getStatus()
            };
            model.addRow(row);
        }
    }

    private void addRowSelection() {
        rv.jTable2.getSelectionModel().addListSelectionListener(e -> {
            int row = rv.jTable2.getSelectedRow();
            if (row >= 0) {
                selectedRoom = new Room();
                selectedRoom.setRoomID((int) rv.jTable2.getValueAt(row, 0));
                selectedRoom.setRoomType(rv.jTable2.getValueAt(row, 1).toString());
                selectedRoom.setPrice(Double.parseDouble(rv.jTable2.getValueAt(row, 2).toString()));
                selectedRoom.setStatus(rv.jTable2.getValueAt(row, 3).toString());
            }
        });
    }
}

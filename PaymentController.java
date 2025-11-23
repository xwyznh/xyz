package com.mycompany.xy;

import java.sql.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PaymentController {

    PaymentView pv;
    Guest selectedGuest = null;

    public PaymentController(PaymentView pv) {
        this.pv = pv;
        loadGuestTable();
        pv.jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!pv.jTable1.getSelectionModel().isSelectionEmpty()) {
                int row = pv.jTable1.getSelectedRow();

                selectedGuest = new Guest();
                selectedGuest.setGuestID((int) pv.jTable1.getValueAt(row, 0));
                selectedGuest.setFirstName((String) pv.jTable1.getValueAt(row, 1));
                selectedGuest.setLastName((String) pv.jTable1.getValueAt(row, 2));
            }
        });
        
        pv.payBTN.addActionListener(e -> {
    if (selectedGuest == null) {
        JOptionPane.showMessageDialog(null, "Please select a guest first.");
        return;
    }
    if (pv.jTextField2.getText().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Enter payment amount.");
        return;
    }
    double amount = Double.parseDouble(pv.jTextField2.getText());
    Payment payment = new Payment();
    payment.setGuestID(selectedGuest.getGuestID());
    payment.setAmount(amount);
    payment.setDate(new java.util.Date());
    PaymentDAO.addPayment(payment); 
    JOptionPane.showMessageDialog(null, "Payment successful!");
});
    }
    
    private void loadGuestTable() {
        List<Guest> list = GuestDAO.getAll();
        DefaultTableModel model = (DefaultTableModel) pv.jTable1.getModel();
        model.setRowCount(0);

        for (Guest g : list) {
            model.addRow(new Object[]{
                g.getGuestID(),
                g.getFirstName(),
                g.getLastName(),
                g.getAddress(),
                g.getPhoneNumber()
            });
        }
    }
}

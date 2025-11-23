package com.mycompany.xy;

import java.awt.event.*;

public class DashboardController {

    Dashboard view;

    public DashboardController(Dashboard v) {
        view = v;
        view.allListeners(new AllActions());
    }

    class AllActions implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            // OPEN GUEST VIEW
            if (e.getSource() == view.guestBTN) {
                GuestView gv = new GuestView();
                new GuestController(gv);
                gv.setVisible(true);
                view.dispose();
            }

            // OPEN ROOM VIEW
            if (e.getSource() == view.roomBTN) {
                RoomView rv = new RoomView();
                new RoomController(rv);
                rv.setVisible(true);
                view.dispose();
            }
            
            // OPEN RESERVATION VIEW
            if (e.getSource() == view.reserveBTN) {
                ReservationView rv = new ReservationView();
                new ReservationController(rv, -1);
                rv.setVisible(true);
                view.dispose();
            }

            // OPEN PAYMENT VIEW
            if (e.getSource() == view.payBTN) {
                PaymentView pv = new PaymentView();
                new PaymentController(pv);
                pv.setVisible(true);
                view.dispose();
            }

            // EXIT APP
            if (e.getSource() == view.exitBTN) {
                System.exit(0);
            }
        }
    }
}

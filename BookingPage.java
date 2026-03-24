import javax.swing.*;
import java.awt.*;

public class BookingPage {

    BookingPage(String vehicle){

        JFrame frame = new JFrame(vehicle+" Booking");

        frame.setSize(400,320);
        frame.setLayout(new GridLayout(5,1,10,10));
        frame.getContentPane().setBackground(UITheme.background);
        frame.setLocationRelativeTo(null);

        JTextField pickup = new JTextField();
        pickup.setBorder(BorderFactory.createTitledBorder("Pickup"));

        JTextField drop = new JTextField();
        drop.setBorder(BorderFactory.createTitledBorder("Drop"));

        JTextField distance = new JTextField();
        distance.setBorder(BorderFactory.createTitledBorder("Distance"));

        JLabel fare = new JLabel("Fare: ₹0",JLabel.CENTER);
        fare.setForeground(Color.WHITE);

        JButton confirm = new JButton("Confirm Ride");

        confirm.addActionListener(e -> {

            int d = Integer.parseInt(distance.getText());

            int price = FareCalculator.calculateFare(vehicle,d);

            fare.setText("Fare: ₹"+price);

            JOptionPane.showMessageDialog(frame,"Ride Booked Successfully!");

        });

        frame.add(pickup);
        frame.add(drop);
        frame.add(distance);
        frame.add(fare);
        frame.add(confirm);

        frame.setVisible(true);
    }
}
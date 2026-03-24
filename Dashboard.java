import javax.swing.*;
import java.awt.*;

public class Dashboard {

    Dashboard(){

        JFrame frame = new JFrame("Smart City Connect");

        frame.setSize(800,500);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(UITheme.background);
        frame.setLocationRelativeTo(null);

        Sidebar sidebar = new Sidebar();
        sidebar.setPreferredSize(new Dimension(150,500));

        JPanel main = new JPanel(new GridLayout(2,2,20,20));
        main.setBackground(UITheme.background);

        main.add(createCard("Auto"));
        main.add(createCard("Cab"));
        main.add(createCard("Bike"));
        main.add(createCard("Bus"));

        frame.add(sidebar,BorderLayout.WEST);
        frame.add(main,BorderLayout.CENTER);

        frame.setVisible(true);
    }

    JPanel createCard(String vehicle){

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(UITheme.card);

        JLabel label = new JLabel(vehicle,JLabel.CENTER);
        label.setFont(UITheme.title);
        label.setForeground(Color.WHITE);

        JButton book = new JButton("Book Ride");
        book.setBackground(UITheme.button);
        book.setForeground(Color.WHITE);

        book.addActionListener(e -> new BookingPage(vehicle));

        card.add(label,BorderLayout.CENTER);
        card.add(book,BorderLayout.SOUTH);

        return card;
    }
}
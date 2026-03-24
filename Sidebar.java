import javax.swing.*;
import java.awt.*;

public class Sidebar extends JPanel {
    Sidebar(){

        setBackground(UITheme.sidebar);
        setLayout(new GridLayout(4,1,10,10));

        JButton dashboard = new JButton("Dashboard");
        JButton book = new JButton("Book Ride");
        JButton history = new JButton("History");
        JButton logout = new JButton("Logout");

        add(dashboard);
        add(book);
        add(history);
        add(logout);
    }
}
import javax.swing.*;

public class BookingHistory {

    BookingHistory(){

        JFrame frame = new JFrame("Booking History");

        frame.setSize(500,300);

        String columns[]={"Vehicle","Pickup","Drop","Distance","Fare"};

        Object data[][]={
                {"Cab","Ameerpet","Hitech City","10","₹100"},
                {"Auto","Secunderabad","Begumpet","5","₹25"}
        };

        JTable table=new JTable(data,columns);

        JScrollPane scroll=new JScrollPane(table);

        frame.add(scroll);

        frame.setVisible(true);
    }
}
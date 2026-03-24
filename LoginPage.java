import javax.swing.*;
import java.awt.*;

public class LoginPage {

    LoginPage(){

        JFrame frame = new JFrame("Smart City Connect");
        frame.setSize(400,300);
        frame.getContentPane().setBackground(UITheme.background);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        JLabel title = new JLabel("Smart City Connect");
        title.setBounds(110,40,200,30);
        title.setFont(UITheme.title);
        title.setForeground(Color.WHITE);

        JTextField user = new JTextField();
        user.setBounds(100,100,200,30);

        JPasswordField pass = new JPasswordField();
        pass.setBounds(100,140,200,30);

        JButton login = new JButton("Login");
        login.setBounds(150,190,100,35);
        login.setBackground(UITheme.button);
        login.setForeground(Color.WHITE);

        login.addActionListener(e -> {

            frame.dispose();
            new Dashboard();

        });

        frame.add(title);
        frame.add(user);
        frame.add(pass);
        frame.add(login);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
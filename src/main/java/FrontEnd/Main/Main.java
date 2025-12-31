package FrontEnd.Main;

import FrontEnd.Admin.AdminView;
import FrontEnd.User.UserView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {

    private JPanel mainPanel;
    private JTextField textField;
    private JPasswordField passwordField;
    private JButton logInButton;

    private JFrame frame;

    public Main(JFrame frame) {
        this.frame = frame;

        logInButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               // NuovaSegnalazioneIssue ns = new NuovaSegnalazioneIssue(frame);
               // ns.frame.setVisible(true);
                if(textField.getText().equals("admin")){
                    AdminView adminView = new AdminView(frame, mainPanel);
                    frame.setContentPane(adminView.getPanelAdmin());
                    frame.pack();
                    frame.setLocationRelativeTo(null);
                }
                if(textField.getText().equals("user")){
                    UserView userView = new UserView(frame, mainPanel);
                    frame.setContentPane(userView.getPanelUser());
                    frame.pack();
                    frame.setLocationRelativeTo(null);
                }

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setContentPane(new Main(frame).mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

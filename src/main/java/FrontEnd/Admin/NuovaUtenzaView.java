package FrontEnd.Admin;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NuovaUtenzaView {
    private JPanel panel1;
    private JPanel nuovaUtenzaPanel;
    private JTextField textField1;
    private JPasswordField passwordField1;
    private JCheckBox utenteAdminCheckBox;
    private JButton confermaButton;
    private JButton annullaButton;

    private static JFrame frame;

    public NuovaUtenzaView(JFrame frame, JPanel precedente) {

        confermaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (utenteAdminCheckBox.isSelected()) {
                   int scelta = JOptionPane.showConfirmDialog(null, "Stai inserendo un nuovo amministratore", "Attenzione", JOptionPane.YES_NO_OPTION);
                   if(scelta == JOptionPane.YES_OPTION) {
                       //continua con l'inserimento del nuovo admin
                   } else {
                       //annulla
                   }
                }
            }
        });
        annullaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AdminView adminView = new AdminView(frame, precedente);
                frame.setContentPane(adminView.getPanelAdmin());
                frame.pack();
                frame.setLocationRelativeTo(null);
            }
        });
    }

    public JPanel getPanel() {
        return panel1;
    }
}

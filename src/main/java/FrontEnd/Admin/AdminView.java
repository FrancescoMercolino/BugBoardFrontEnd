package FrontEnd.Admin;

import javax.swing.*;
import java.awt.event.*;

public class AdminView {
    private JButton nuovaUtenzaButton;
    private JPanel adminPanel;
    private JPanel panelAdmin;
    private JButton assegnaBugButton;
    private JButton creaNuovaUtenzaButton;
    private JButton indietroButton;

    public AdminView(JFrame frame, JPanel precedente) {

        aggiornaBottoni();

        creaNuovaUtenzaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NuovaUtenzaView nuovaUtenzaView = new NuovaUtenzaView(frame, precedente);
                frame.setContentPane(nuovaUtenzaView.getPanel());
                frame.pack();
                frame.setLocationRelativeTo(null);
            }
        });

        assegnaBugButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //da decidere
            }
        });

        indietroButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.setContentPane(precedente);
                frame.pack();
                frame.setLocationRelativeTo(null);

            }
        });
    }

    public JPanel getPanelAdmin() {
        return panelAdmin;
    }

    private void aggiornaBottoni(){

        creaNuovaUtenzaButton.setSize(75, 150);
        creaNuovaUtenzaButton.setIcon(new ImageIcon(getClass().getResource("/Icone/nuovoUtente.png")));

        assegnaBugButton.setIcon(new ImageIcon(getClass().getResource("/Icone/newBug.png")));
        assegnaBugButton.setSize(150, 75);
    }
}

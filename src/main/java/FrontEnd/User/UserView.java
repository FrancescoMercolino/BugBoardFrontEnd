package FrontEnd.User;

import FrontEnd.NuovaSegnalazioneIssue;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserView {
    private JPanel userPanel;
    private JButton segnalaNuovaIssueButton;
    private JButton risolviBugButton;
    private JButton guardaRiepilogoIssueButton;
    private JLabel numeroBugLabel;
    private JLabel benvenutoLabel;
    private JButton indietroButton;

    public UserView(JFrame frame, JPanel precedente) {

        aggiornaLabel();

        segnalaNuovaIssueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NuovaSegnalazioneIssue nuovaSegnalazione = new NuovaSegnalazioneIssue(frame, userPanel);
                frame.setContentPane(nuovaSegnalazione.getPanelSegnalazione());
                frame.pack();
                frame.setLocationRelativeTo(null);
            }
        });

        risolviBugButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                RisolviBugView risolviBug = new RisolviBugView(frame, userPanel);
                frame.setContentPane(risolviBug.getPanelRisolviBug());
                frame.pack();
                frame.setLocationRelativeTo(null);
            }
        });
        guardaRiepilogoIssueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                GuardaRiepilogoIssueView riepilogoIssue = new GuardaRiepilogoIssueView(frame, userPanel);
                frame.setContentPane(riepilogoIssue.getPanelRiepilogoIssue());
                frame.pack();
                frame.setLocationRelativeTo(null);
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

    public JPanel getPanelUser() {
        return userPanel;
    }

    private void aggiornaLabel(){

        String nomeUtente = "User"; //qua va recuperato il nome di chi ha fatto il login
        benvenutoLabel.setText("Benvenuto " + nomeUtente);

        int numeroBug = 0; //qua vanno recuperati quanti bug deve risolvere l'utente che si è loggato
        numeroBugLabel.setText("Hai " + numeroBug + " bug da risolvere");
    }
}

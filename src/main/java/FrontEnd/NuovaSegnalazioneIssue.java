package FrontEnd;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NuovaSegnalazioneIssue {
    private JPanel panel1;
    private JPanel PanelNuovaSegnalazione;
    private JButton creaIssueButton;
    private JButton annullaButton;
    private JTextField titoloText;
    private JComboBox tipoBox;
    private JComboBox prioritàBox;
    private JLabel titoloLabel;
    private JLabel descrizioneLabel;
    private JLabel tipoLabel;
    private JLabel prioritàLabel;
    private JButton selezionaImmagineButton;
    private JLabel nomeImmagineLabel;
    private JTextArea descrizioneText;
    private JButton indietroButton;


    public NuovaSegnalazioneIssue(JFrame frame, JPanel precedente) {
        panel1.setSize(500, 600);
        riempiComboBox();

        selezionaImmagineButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });

        creaIssueButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(titoloText.getText().equals("") && titoloText.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Campi obbligatori mancanti!", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Issue creata con successo!", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
                    //qui va la logica che carica la segnalazione in DB
                }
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

    public JPanel getPanelSegnalazione() {
        return PanelNuovaSegnalazione;
    }

    private void riempiComboBox() {
        tipoBox.addItem(" ");
        tipoBox.addItem("Bug");
        tipoBox.addItem("Documentation");
        tipoBox.addItem("Feature");
        tipoBox.addItem("Question");

        prioritàBox.addItem(" ");
        prioritàBox.addItem("Alta");
        prioritàBox.addItem("Media");
        prioritàBox.addItem("Bassa");

    }

}

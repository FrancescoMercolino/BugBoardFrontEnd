package FrontEnd.User;

import FrontEnd.TableModelBug;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GuardaRiepilogoIssueView {
    private JPanel RiepilogoIssueView;
    private JScrollPane scroll;
    private JTable riepilogoTable;
    private JComboBox sceltaComboBox;
    private JButton confermaButton;
    private JLabel sceltaLabel;
    private JButton indietroButton;

    public GuardaRiepilogoIssueView(JFrame frame, JPanel precedente) {

        aggiornaBox();

        TableModelBug table = new TableModelBug();
        riepilogoTable.setModel(table);
        // table.setData(issue);

        indietroButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.setContentPane(precedente);
                frame.pack();
                frame.setLocationRelativeTo(null);

            }
        });
    }

    public void aggiornaBox() {
        sceltaComboBox.addItem("");
        sceltaComboBox.addItem("Bug Assegnati");
        sceltaComboBox.addItem("Cronologia");
        sceltaComboBox.addItem("Riepilogo");

    }

    public JPanel getPanelRiepilogoIssue() {
        return RiepilogoIssueView;
    }
}
package FrontEnd.User;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RisolviBugView {
    private JPanel risolviBugPanel;
    private JButton indietroButton;

    public RisolviBugView (JFrame frame, JPanel precedente) {

        indietroButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.setContentPane(precedente);
                frame.pack();
                frame.setLocationRelativeTo(null);

            }
        });
    }

    public JPanel getPanelRisolviBug() {
        return risolviBugPanel;
    }
}

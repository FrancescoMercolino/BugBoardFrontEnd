package FrontEnd;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

public class TableModelBug extends AbstractTableModel {

    // private ArrayList<Issue> issue;
    // issue =  = recupera le issue

    private String[] nomiColonne = {"ID", "Titolo", "Descrizione", "Stato", "Priorità"};

    public int getRowCount() {
        // recuperare le issue
        return 0;
    }

    public int getColumnCount() {
        return nomiColonne.length;
    }

    public Object getValueAt(int rowIndex, int columnIndex) {

        //issue recupera

        switch (columnIndex) {
            case 0: return nomiColonne[rowIndex];
            case 1: return nomiColonne[rowIndex];
            case 2: return nomiColonne[rowIndex];
            case 3: return nomiColonne[rowIndex];
            case 4: return nomiColonne[rowIndex];
            default: return null;

        }
    }

    public String getColumnName(int column) {
        return nomiColonne[column];
    }
}

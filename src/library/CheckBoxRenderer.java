package library;

import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

public class CheckBoxRenderer extends javax.swing.JCheckBox implements TableCellRenderer {
    private final JTable table; // Reference to the JTable

    public CheckBoxRenderer(JTable table) {
        this.table = table;
        // Set any properties you want for the checkbox
        // For example, you might want to set the background color:
        setBackground(table.getSelectionBackground());
    }

  public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
    if (value instanceof Boolean) {
        setSelected((boolean) value);
    }
    return this;
}
}

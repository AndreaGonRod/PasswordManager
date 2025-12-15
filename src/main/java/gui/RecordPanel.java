package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
import java.awt.*;

public class RecordPanel extends JPanel {

    private final JTable recordTable;
    private final DefaultTableModel tableModel;

    public RecordPanel() {

        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(10,20,20,20));

        UIStyles ui = new UIStyles();

        JLabel titleRecord = ui.createTitle("Registro");

        String[] columns = {"FECHA", "PLATAFORMA", "E-MAIL", "NOMBRE DE USUARIO", "CONTRASEÑA", "ACCIÓN"};

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        recordTable = new JTable(tableModel);
            recordTable.setFillsViewportHeight(true);
            recordTable.setRowHeight(25);
            recordTable.setSelectionBackground(Color.LIGHT_GRAY);
            recordTable.setSelectionForeground(new Color(250,250,250));

        JTableHeader header = recordTable.getTableHeader();
            header.setFont(ui.labelFont);
            header.setForeground(ui.labelColor);
            header.setPreferredSize(new Dimension(header.getWidth(), 40));


        JScrollPane scrollPane = new JScrollPane(recordTable);
            scrollPane.setBorder(BorderFactory.createLineBorder(ui.burgundyColor, 1, true));
        add(scrollPane, BorderLayout.CENTER);

        UIManager.put("Table.focusCellHighlightBorder", BorderFactory.createLineBorder(ui.burgundyColor));

        for (int i = 0; i < recordTable.getColumnCount(); i++) {
            recordTable.getColumnModel().getColumn(i).setCellRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value,
                                                               boolean isSelected, boolean hasFocus,
                                                               int row, int column) {
                    super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    setHorizontalAlignment(SwingConstants.CENTER);
                    setFont(new Font("Arial", Font.PLAIN, 14));
                    return this;
                }
            });
        }

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>((DefaultTableModel) recordTable.getModel());
        recordTable.setRowSorter(sorter);
        sorter.setSortable(4, false);
        sorter.setSortable(5, false);



    }

    // Añadir un registro a la tabla
    public void addRecord(String date, String platform, String email, String username, String password) {
        tableModel.addRow(new Object[]{date,platform, email, username, password});
    }

    // Limpiar tabla
    public void clearRecords() {
        tableModel.setRowCount(0);
    }

    public JTable getRecordTable() {
        return recordTable;
    }
}

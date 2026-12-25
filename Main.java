import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class Main extends JFrame {
    private final JTextField txtId = new JTextField(7);
    private final JTextField txtName = new JTextField(14);
    private final JTextField txtEmail = new JTextField(18);

    private final DefaultTableModel tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Email"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable dataTable = new JTable(tableModel);
    private int currentEditRow = -1;
    private final JButton btnEdit = new JButton("Edit");
    private final JButton btnAdd = new JButton("Create");
    private final JButton btnRemove = new JButton("Delete");
    private final JLabel lblStatus = new JLabel("Ready — Select a row and click Edit to modify.");

    public Main() {
        setTitle("CRUD Studio — Dark");
        setSize(820, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color backgroundColor = new Color(18, 20, 26);
        Color cardColor = new Color(28, 32, 41);
        Color fieldColor = new Color(38, 43, 55);
        Color textColor = new Color(235, 239, 245);
        Color labelColor = new Color(155, 165, 180);
        Color createColor = new Color(34, 197, 94);
        Color editColor = new Color(59, 130, 246);
        Color deleteColor = new Color(239, 68, 68);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 12));
        mainPanel.setBackground(backgroundColor);
        mainPanel.setBorder(new EmptyBorder(16, 16, 16, 16));

        JPanel topPanel = new JPanel(new GridLayout(2, 1, 0, 10));
        topPanel.setBackground(cardColor);
        topPanel.setBorder(new EmptyBorder(14, 16, 14, 16));

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        inputPanel.setBackground(cardColor);

        styleField(txtId, fieldColor, textColor);
        styleField(txtName, fieldColor, textColor);
        styleField(txtEmail, fieldColor, textColor);

        inputPanel.add(makeLabel("ID", labelColor));
        inputPanel.add(txtId);
        inputPanel.add(makeLabel("Name", labelColor));
        inputPanel.add(txtName);
        inputPanel.add(makeLabel("Email", labelColor));
        inputPanel.add(txtEmail);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonPanel.setBackground(cardColor);

        styleButton(btnAdd, createColor);
        styleButton(btnEdit, editColor);
        styleButton(btnRemove, deleteColor);

        JButton btnClear = new JButton("Clear");
        styleButton(btnClear, new Color(75, 85, 99));

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnRemove);
        buttonPanel.add(btnClear);

        topPanel.add(inputPanel);
        topPanel.add(buttonPanel);

        dataTable.setBackground(cardColor);
        dataTable.setForeground(textColor);
        dataTable.setRowHeight(30);
        dataTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        dataTable.setSelectionBackground(new Color(45, 85, 160));
        dataTable.setSelectionForeground(Color.WHITE);
        dataTable.setShowGrid(false);
        dataTable.setIntercellSpacing(new Dimension(0, 0));
        dataTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JTableHeader tableHeader = dataTable.getTableHeader();
        tableHeader.setBackground(new Color(35, 40, 52));
        tableHeader.setForeground(textColor);
        tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tableHeader.setPreferredSize(new Dimension(0, 34));

        DefaultTableCellRenderer rowRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean isSelected,
                                                           boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, isSelected, hasFocus, row, col);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? cardColor : new Color(23, 27, 35));
                    c.setForeground(textColor);
                }
                setBorder(new EmptyBorder(0, 10, 0, 10));
                return c;
            }
        };
        dataTable.setDefaultRenderer(Object.class, rowRenderer);

        JScrollPane scrollPane = new JScrollPane(dataTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(45, 52, 66)));
        scrollPane.getViewport().setBackground(cardColor);

        lblStatus.setForeground(labelColor);
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblStatus.setBorder(new EmptyBorder(6, 4, 0, 4));

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(lblStatus, BorderLayout.SOUTH);
        setContentPane(mainPanel);

        btnAdd.addActionListener(e -> {
            String userId = txtId.getText().trim();
            String userName = txtName.getText().trim();
            String userEmail = txtEmail.getText().trim();
            if (userId.isEmpty() || userName.isEmpty() || userEmail.isEmpty()) {
                lblStatus.setText("Fill ID, Name, and Email first.");
                return;
            }
            if (currentEditRow != -1) {
                lblStatus.setText("Save the edit first.");
                return;
            }
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (tableModel.getValueAt(i, 0).toString().equals(userId)) {
                    lblStatus.setText("This ID already exists.");
                    return;
                }
            }
            tableModel.addRow(new Object[]{userId, userName, userEmail});
            clearForm();
            lblStatus.setText("Created record #" + userId);
        });

        btnEdit.addActionListener(e -> {
            if (currentEditRow == -1) {
                int selectedRow = dataTable.getSelectedRow();
                if (selectedRow < 0) {
                    lblStatus.setText("Select a row first, then click Edit.");
                    return;
                }
                currentEditRow = selectedRow;
                txtId.setText(tableModel.getValueAt(selectedRow, 0).toString());
                txtName.setText(tableModel.getValueAt(selectedRow, 1).toString());
                txtEmail.setText(tableModel.getValueAt(selectedRow, 2).toString());
                txtId.setEditable(false);
                btnEdit.setText("Save Edit");
                lblStatus.setText("Editing row " + (selectedRow + 1) + " — update fields and click Save Edit.");
            } else {
                String userName = txtName.getText().trim();
                String userEmail = txtEmail.getText().trim();
                if (userName.isEmpty() || userEmail.isEmpty()) {
                    lblStatus.setText("Name and Email cannot be empty.");
                    return;
                }
                tableModel.setValueAt(userName, currentEditRow, 1);
                tableModel.setValueAt(userEmail, currentEditRow, 2);
                lblStatus.setText("Saved changes for ID " + tableModel.getValueAt(currentEditRow, 0));
                clearForm();
            }
        });

        btnRemove.addActionListener(e -> {
            int selectedRow = dataTable.getSelectedRow();
            if (selectedRow < 0) {
                lblStatus.setText("Select a row to delete.");
                return;
            }
            tableModel.removeRow(selectedRow);
            clearForm();
            lblStatus.setText("Deleted selected row.");
        });

        btnClear.addActionListener(e -> {
            clearForm();
            lblStatus.setText("Cleared.");
        });
    }

    private void clearForm() {
        currentEditRow = -1;
        txtId.setEditable(true);
        txtId.setText("");
        txtName.setText("");
        txtEmail.setText("");
        btnEdit.setText("Edit");
        dataTable.clearSelection();
    }

    private JLabel makeLabel(String txt, Color color) {
        JLabel l = new JLabel(txt);
        l.setForeground(color);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        return l;
    }

    private void styleField(JTextField f, Color backgroundColor, Color fg) {
        f.setBackground(backgroundColor);
        f.setForeground(fg);
        f.setCaretColor(fg);
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(65, 75, 95)),
                new EmptyBorder(6, 8, 6, 8)
        ));
    }

    private void styleButton(JButton b, Color backgroundColor) {
        b.setBackground(backgroundColor);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(8, 16, 8, 16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
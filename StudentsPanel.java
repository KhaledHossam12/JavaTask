import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;

    public StudentsPanel() {
        setTitle("Student Registration");
        setSize(800, 600);

        mainPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel title = new JLabel("Student CRUD System", SwingConstants.RIGHT);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        studentTable = new JTable();
        addNewButton = new JButton("Add new");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");
        JPanel buttons = new JPanel(new GridLayout(1, 3, 10, 0));
        buttons.add(addNewButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        mainPanel.add(new JScrollPane(studentTable), BorderLayout.CENTER);
        mainPanel.add(buttons, BorderLayout.SOUTH);
        addNewButton.setBackground(new Color(30, 90, 190));
        editButton.setBackground(new Color(30, 195, 55));
        deleteButton.setBackground(new Color(225, 20, 20));
        addNewButton.setForeground(Color.white);
        editButton.setForeground(Color.white);
        deleteButton.setForeground(Color.white);

        JLabel welcome = new JLabel("Welcome, Abdallah");
        welcome.setFont(new Font("Arial", Font.BOLD, 22));
        JPanel top = new JPanel(new BorderLayout());
        top.add(welcome, BorderLayout.WEST);
        top.add(title, BorderLayout.EAST);
        mainPanel.add(top, BorderLayout.NORTH);
        setContentPane(mainPanel);

        String[] columnNames = {"ID", "Name", "Age", "Email", "Phone"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        studentTable.setModel(model);
        for (int i = 1; i <= 10; i++) {
            model.addRow(new Object[]{"" + i, "Abdallah", "23", "asdad@gmail.com", "12456789"});
        }

        addNewButton.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(mainPanel, "ID");
            String name = JOptionPane.showInputDialog(mainPanel, "Name");
            String age = JOptionPane.showInputDialog(mainPanel, "Age");
            String email = JOptionPane.showInputDialog(mainPanel, "Email");
            String phone = JOptionPane.showInputDialog(mainPanel, "Phone");

            if (id == null || name == null || age == null || email == null || phone == null
                    || id.equals("") || name.equals("")) {
                JOptionPane.showMessageDialog(mainPanel, "ID and Name are required");
                return;
            }
            model.addRow(new Object[]{id, name, age, email, phone});
        });

        editButton.addActionListener(e -> {
            int row = studentTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(mainPanel, "Select a student first");
                return;
            }
            for (int i = 0; i < 5; i++) {
                String value = JOptionPane.showInputDialog(mainPanel, columnNames[i], model.getValueAt(row, i));
                if (value != null) {
                    model.setValueAt(value, row, i);
                }
            }
        });

        deleteButton.addActionListener(e -> {
            int row = studentTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(mainPanel, "Select a student first");
                return;
            }
            model.removeRow(row);
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
package gui;

import decorator.Loan;
import decorator.LoanOption;
import factory.ItemFactory;
import factory.LibraryItem;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import model.Member;
import proxy.LibraryService;
import proxy.LibraryServiceProxy;
import singleton.LibraryManager;

/** Swing GUI. Every button uses the patterns: Singleton data, Factory, Decorator, Observer, Proxy. */
public class LibraryGUI extends JFrame {
    private final LibraryManager lib = LibraryManager.getInstance();      // Singleton
    private final LibraryService service = new LibraryServiceProxy();    // Proxy
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Type", "Title", "Details", "Status"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private final JComboBox<Member> members = new JComboBox<>();
    private final JCheckBox extended = new JCheckBox("Extended period (+7 days, fee 5.0)");
    private final JCheckBox delivery = new JCheckBox("Home delivery (fee 10.0)");
    private final JCheckBox insurance = new JCheckBox("Insurance (fee 3.0)");
    private final JComboBox<String> type = new JComboBox<>(new String[]{"book", "magazine", "dvd"});
    private final JTextField title = new JTextField(), extra = new JTextField();
    private final JTextArea log = new JTextArea(10, 60);

    public static void launch() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) { }
        SwingUtilities.invokeLater(() -> new LibraryGUI().setVisible(true));
    }

    private LibraryGUI() {
        super("Library Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        redirectConsole();                       // proxy logs and observer messages appear in the log area
        lib.getAllMembers().forEach(members::addItem);
        table.setRowHeight(26);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if (!sel) comp.setForeground("BORROWED".equals(t.getValueAt(r, 4)) ? new Color(190, 40, 40) : Color.BLACK);
                return comp;
            }
        });
        log.setEditable(false);
        log.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JLabel header = new JLabel("Library Management System");
        header.setOpaque(true);
        header.setBackground(new Color(31, 58, 95));
        header.setForeground(Color.WHITE);
        header.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        header.setBorder(new EmptyBorder(12, 14, 12, 14));

        JPanel side = new JPanel(new GridLayout(0, 1, 4, 4));
        side.setBorder(new EmptyBorder(10, 10, 10, 10));
        side.add(new JLabel("Member:"));
        side.add(members);
        side.add(new JLabel("Loan options (Decorator):"));
        side.add(extended);
        side.add(delivery);
        side.add(insurance);
        side.add(button("Borrow selected item", e -> borrow()));
        side.add(button("Return selected item", e -> giveBack()));
        side.add(button("Toggle membership active / inactive", e -> toggleMembership()));
        side.add(new JLabel("Add item (Factory):"));
        side.add(type);
        side.add(new JLabel("Title:"));
        side.add(title);
        side.add(new JLabel("Author / Issue / Duration:"));
        side.add(extra);
        side.add(button("Add item", e -> addItem()));

        JScrollPane logPane = new JScrollPane(log);
        logPane.setBorder(new TitledBorder("Log (Proxy checks and Observer notifications)"));
        add(header, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(side, BorderLayout.EAST);
        add(logPane, BorderLayout.SOUTH);
        refresh();
        setSize(1120, 720);
        setLocationRelativeTo(null);
    }

    private static JButton button(String text, ActionListener l) {
        JButton b = new JButton(text);
        b.addActionListener(l);
        return b;
    }

    private void borrow() {
        LibraryItem item = selectedItem();
        if (item == null) return;
        ArrayList<LoanOption> opts = new ArrayList<>();                // Decorator options
        if (extended.isSelected()) opts.add(LoanOption.EXTENDED);
        if (delivery.isSelected()) opts.add(LoanOption.DELIVERY);
        if (insurance.isSelected()) opts.add(LoanOption.INSURANCE);
        try {
            Loan l = service.borrowItem((Member) members.getSelectedItem(), item.getId(), opts.toArray(new LoanOption[0]));
            System.out.println("   OK: " + l.getItem().getTitle() + " -> " + l.getDescription()
                    + " | " + l.getDays() + " days | fee: " + l.getFee());
        } catch (RuntimeException ex) {
            System.out.println("   " + ex.getMessage());
        }
        refresh();
    }

    private void giveBack() {
        LibraryItem item = selectedItem();
        if (item == null) return;
        try {
            service.returnItem((Member) members.getSelectedItem(), item.getId());   // Observer notifies waiting members
            System.out.println("   Returned: " + item.getTitle());
        } catch (RuntimeException ex) {
            System.out.println("   " + ex.getMessage());
        }
        refresh();
    }

    private void toggleMembership() {
        Member m = (Member) members.getSelectedItem();
        m.setActive(!m.isActive());
        System.out.println("   Membership of " + m.getName() + " is now " + (m.isActive() ? "ACTIVE" : "INACTIVE"));
        members.repaint();
    }

    private void addItem() {
        if (title.getText().trim().isEmpty()) { System.out.println("   Enter a title first."); return; }
        String t = (String) type.getSelectedItem();
        String id = t.substring(0, 1).toUpperCase() + (lib.getAllItems().size() + 1);
        lib.addItem(ItemFactory.create(t, id, title.getText().trim(), extra.getText().trim()));   // Factory
        System.out.println("   Added " + id + " (" + t + ") using ItemFactory");
        title.setText("");
        extra.setText("");
        refresh();
    }

    private LibraryItem selectedItem() {
        int row = table.getSelectedRow();
        if (row < 0) { System.out.println("   Select an item in the table first."); return null; }
        return lib.findItem((String) model.getValueAt(row, 0));
    }

    private void refresh() {
        int row = table.getSelectedRow();
        model.setRowCount(0);
        for (LibraryItem i : lib.getAllItems())
            model.addRow(new Object[]{i.getId(), i.getType(), i.getTitle(), i.getDetails(), i.isAvailable() ? "Available" : "BORROWED"});
        if (model.getRowCount() > 0) table.setRowSelectionInterval(Math.max(row, 0), Math.max(row, 0));
    }

    private void redirectConsole() {
        System.setOut(new PrintStream(new OutputStream() {
            @Override public void write(byte[] b, int off, int len) {
                String s = new String(b, off, len);
                SwingUtilities.invokeLater(() -> { log.append(s); log.setCaretPosition(log.getDocument().getLength()); });
            }
            @Override public void write(int b) { write(new byte[]{(byte) b}, 0, 1); }
        }, true));
    }
}

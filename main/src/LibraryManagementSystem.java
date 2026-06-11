//import javax.swing.*;
//import javax.swing.table.DefaultTableCellRenderer;
//import javax.swing.table.DefaultTableModel;
//import javax.swing.table.JTableHeader;
//import java.awt.*;
//import java.time.LocalDate;
//import java.time.temporal.ChronoUnit;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//class Book{
//    String title;
//    String code;
//    String status; // available or borrowed
//    String borrowedBy;
//    LocalDate borrowDate;
//    LocalDate dueDate;
//
//    Book (String code, String title){
//        this.code = code;
//        this.title = title;
//        this.status = "Available";
//    }
//}
//
//class Student {
//    String name;
//    String id;
//
//    Student (String name, String id){
//        this.name = name;
//        this.id = id;
//    }
//    @Override
//    public String toString() {
//        return name + " (" + id + ")";
//    }
//}
//
//class LibraryEngine {
//    static final double FINE_RATE = 50.0;
//    private final List<Students> students = new ArrayList<>();
//    private final Map<String, Book> books = new HashMap<>();
//
//    LibraryEngine () {}
//
//    String registerStudent(String name, String id) {
//        if (name == null || name.isBlank()) return "ERROR: Student name cannot be empty.";
//        if (id == null || id.isBlank())   return "ERROR: Student ID cannot be empty.";
//        for (Students s : students)
//            if (s.id.equalsIgnoreCase(id.trim()))
//                return "ERROR: Student ID \"" + id.trim() + "\" is already registered.";
//        students.add(new Students(name.trim(), id.trim()));
//        return null;
//    }
//
//    String registerBook(String code, String title) {
//        if (code == null || code.isBlank())
//            return "ERROR: Book code cannot be empty.";
//        if (title == null || title.isBlank())
//            return "ERROR: Book title cannot be empty.";
//        String key = code.trim().toUpperCase();
//        if (books.containsKey(key))
//            return "ERROR: Book code \"" + key + "\" already exists.";
//        books.put(key, new Book(key, title.trim()));
//        return null;
//    }
//
//    List<Students> getAllStudents() {
//        return new ArrayList<>(students);
//    }
//    List<Book> getAllBooks()
//    {
//        return new ArrayList<>(books.values());
//    }
//
//    // ── Book helpers ──────────────────────────
//
//    Book getBook(String code) {
//        return books.get(code.toUpperCase());
//    }
//
//    String borrowBook(String code, Students student, int days) {
//        Book b = books.get(code.toUpperCase());
//        if (b == null)
//            return "ERROR: Book code \"" + code + "\" does not exist.";
//        if (!b.status.equals("Available"))
//            return "ERROR: \"" + b.title + "\" is not available.";
//        if (days < 1)
//            return "ERROR: Borrow duration must be at least 1 day.";
//
//        b.status = "Borrowed";
//        b.borrowedBy = student.name + " (" + student.id + ")";
//        b.borrowDate = LocalDate.now();
//        b.dueDate = b.borrowDate.plusDays(days);
//
//        return "SUCCESS: \"" + b.title + "\" borrowed by " + student.name + ". Due on: " + b.dueDate;
//    }
//
//    String returnBook(String code) {
//        Book b = books.get(code.toUpperCase());
//        if (b == null)
//            return "ERROR: Book code \"" + code + "\" not found.";
//        if (b.status.equals("Available"))
//            return "ERROR: \"" + b.title + "\" is not currently borrowed.";
//
//        LocalDate returnDate  = LocalDate.now();
//        long overdueDays = ChronoUnit.DAYS.between(b.dueDate, returnDate);
//        String borrower    = b.borrowedBy;
//
//        String msg;
//        if (overdueDays > 0) {
//            double fine = overdueDays * FINE_RATE;
//            msg = String.format(
//                    "LATE RETURN\nBook:        \"%s\"\nBorrowed by: %s\nReturned:    %s\nDue was:     %s\nOverdue by:  %d day(s)\nTotal Fine:  KES %.0f  (Rate: KES %.0f/day)",
//                    b.title, borrower, returnDate, b.dueDate, overdueDays, fine, FINE_RATE);
//        } else {
//            msg = String.format(
//                    "ON TIME\nBook:        \"%s\"\nBorrowed by: %s\nReturned:    %s\nDue was:     %s\nNo fine applied. Thank you!",
//                    b.title, borrower, returnDate, b.dueDate);
//        }
//
//        // Reset book to available
//        b.status     = "Available";
//        b.borrowedBy = null;
//        b.borrowDate = null;
//        b.dueDate    = null;
//
//        return msg;
//    }
//}
//// main method
//
//public class LibraryManagementSystem extends JFrame {
//
//    public LibraryManagementSystem() {
//        setTitle("Library Management System");
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        setMinimumSize(new Dimension(960, 660));
//        setLocationRelativeTo(null);
//
//        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
//        catch (Exception ignored) {}
//
//        LibraryEngine engine = new LibraryEngine();
//
//        // ── Top bar ─────────────────────────────────
//        JPanel topBar = new JPanel(new BorderLayout());
//        topBar.setBackground(Theme.PANEL);
//        topBar.setBorder(BorderFactory.createCompoundBorder(
//                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
//                BorderFactory.createEmptyBorder(13, 22, 13, 22)));
//        topBar.add(Theme.label("📚  Library Management System", Theme.HEADING, Theme.TEXT),
//                BorderLayout.WEST);
//
//        // ── Tabs ────────────────────────────────────
//        JTabbedPane tabs = new JTabbedPane();
//        tabs.setBackground(Theme.BG);
//        tabs.setForeground(Theme.TEXT);
//        tabs.setFont(Theme.BODY);
//        tabs.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
//
//        BorrowPanel   borrowPanel   = new BorrowPanel(engine);
//        RegisterPanel registerPanel = new RegisterPanel(engine);
//        registerPanel.linkBorrowPanel(borrowPanel);   // keep dropdown in sync
//
//        tabs.addTab("📝  Library Register", registerPanel);
//        tabs.addTab("📋  Book Catalog",     new CatalogPanel(engine));
//        tabs.addTab("📤  Borrow Books",     borrowPanel);
//        tabs.addTab("📥  Return Books",     new ReturnPanel(engine));
//
//        JPanel root = new JPanel(new BorderLayout());
//        root.setBackground(Theme.BG);
//        root.add(topBar, BorderLayout.NORTH);
//        root.add(tabs,   BorderLayout.CENTER);
//
//        setContentPane(root);
//        pack();
//    }
//
//    public static void main(String[] args) {
//        System.setProperty("awt.useSystemAAFontSettings", "on");
//        System.setProperty("swing.aatext", "true");
//        SwingUtilities.invokeLater(() -> new LibraryManagementSystem().setVisible(true));
//    }
//}
//
//class Theme {
//    static final Color BG     = new Color(13,  17,  23);
//    static final Color PANEL  = new Color(22,  27,  34);
//    static final Color CARD   = new Color(30,  37,  46);
//    static final Color ACCENT = new Color(88, 166, 255);
//    static final Color GREEN  = new Color(63, 185,  80);
//    static final Color RED    = new Color(248, 81,  73);
//    static final Color YELLOW = new Color(210, 153, 34);
//    static final Color TEXT   = new Color(230, 237, 243);
//    static final Color MUTED  = new Color(125, 133, 144);
//    static final Color BORDER = new Color(48,  54,  61);
//
//    static final Font HEADING = new Font("Segoe UI", Font.BOLD,  15);
//    static final Font BODY    = new Font("Segoe UI", Font.PLAIN, 13);
//    static final Font SMALL   = new Font("Segoe UI", Font.PLAIN, 11);
//    static final Font MONO    = new Font("Consolas",  Font.PLAIN, 13);
//
//    static JButton primaryButton(String text) {
//        JButton b = new JButton(text);
//        b.setBackground(ACCENT); b.setForeground(BG);
//        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
//        b.setFocusPainted(false); b.setBorderPainted(false);
//        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
//        b.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
//        return b;
//    }
//
//    static JButton successButton(String text) {
//        JButton b = primaryButton(text);
//        b.setBackground(GREEN); b.setForeground(BG); return b;
//    }
//
//    static JButton dangerButton() {
//        JButton b = primaryButton("Return Book");
//        b.setBackground(RED); b.setForeground(Color.WHITE); return b;
//    }
//
//    static JTextField styledField(int cols) {
//        JTextField f = new JTextField(cols);
//        f.setBackground(CARD); f.setForeground(TEXT); f.setCaretColor(ACCENT); f.setFont(BODY);
//        f.setBorder(BorderFactory.createCompoundBorder(
//                BorderFactory.createLineBorder(BORDER, 1, true),
//                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
//        return f;
//    }
//
//    static JComboBox<Students> styledCombo() {
//        JComboBox<Students> c = new JComboBox<>();
//        c.setBackground(CARD); c.setForeground(TEXT); c.setFont(BODY);
//        c.setBorder(BorderFactory.createLineBorder(BORDER, 1));
//        c.setRenderer(new DefaultListCellRenderer() {
//            public Component getListCellRendererComponent(
//                    JList<?> list, Object val, int idx, boolean sel, boolean foc) {
//                super.getListCellRendererComponent(list, val, idx, sel, foc);
//                setBackground(sel ? ACCENT : CARD);
//                setForeground(sel ? BG : TEXT);
//                setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
//                return this;
//            }
//        });
//        return c;
//    }
//
//    static JLabel label(String text, Font font, Color color) {
//        JLabel l = new JLabel(text); l.setFont(font); l.setForeground(color); return l;
//    }
//
//    static JPanel card() {
//        JPanel p = new JPanel();
//        p.setBackground(CARD);
//        p.setBorder(BorderFactory.createCompoundBorder(
//                BorderFactory.createLineBorder(BORDER, 1, true),
//                BorderFactory.createEmptyBorder(18, 18, 18, 18)));
//        return p;
//    }
//
//    static void styleSpinner(JSpinner s) {
//        s.setBackground(CARD); s.setForeground(TEXT);
//        JComponent ed = s.getEditor();
//        if (ed instanceof JSpinner.DefaultEditor de) {
//            de.getTextField().setBackground(CARD);
//            de.getTextField().setForeground(TEXT);
//            de.getTextField().setFont(BODY);
//            de.getTextField().setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 6));
//        }
//    }
//
//    static void styleTable(JTable t) {
//        t.setBackground(CARD); t.setForeground(TEXT); t.setFont(BODY);
//        t.setRowHeight(32); t.setShowGrid(false);
//        t.setIntercellSpacing(new Dimension(0, 0));
//        t.setSelectionBackground(ACCENT); t.setSelectionForeground(BG);
//        JTableHeader h = t.getTableHeader();
//        h.setBackground(PANEL); h.setForeground(MUTED); h.setFont(SMALL);
//        h.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));
//    }
//
//    static JScrollPane scroll(Component c) {
//        JScrollPane s = new JScrollPane(c);
//        s.setBorder(BorderFactory.createLineBorder(BORDER));
//        s.getViewport().setBackground(CARD);
//        s.setBackground(CARD);
//        return s;
//    }
//}
//
//// ─────────────────────────────────────────────
////  PANEL 1 — LIBRARY REGISTER
//// ─────────────────────────────────────────────
//
//class RegisterPanel extends JPanel {
//
//    private final LibraryEngine      engine;
//    private final JTextField         stuNameField;
//    private final JTextField         stuIdField;
//    private final JLabel             stuResultLabel;
//    private final DefaultTableModel  stuTableModel;
//    private final JTextField         bookCodeField;
//    private final JTextField         bookTitleField;
//    private final JLabel             bookResultLabel;
//    private final DefaultTableModel  bookTableModel;
//
//    // Panels that need to be notified when a student is added
//    private BorrowPanel borrowPanel;
//
//    RegisterPanel(LibraryEngine engine) {
//        this.engine = engine;
//        setBackground(Theme.BG);
//        setLayout(new GridLayout(1, 2, 14, 0));
//        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
//
//        // ══ LEFT — Register Students ══════════════════
//        JPanel leftPane = new JPanel(new BorderLayout(0, 10));
//        leftPane.setOpaque(false);
//        leftPane.add(Theme.label("👤  Register Students", Theme.HEADING, Theme.TEXT), BorderLayout.NORTH);
//
//        JPanel stuForm = Theme.card();
//        stuForm.setLayout(new BoxLayout(stuForm, BoxLayout.Y_AXIS));
//
//        stuForm.add(Theme.label("Full Name", Theme.SMALL, Theme.MUTED));
//        stuForm.add(Box.createVerticalStrut(4));
//        stuNameField = Theme.styledField(20);
//        stuNameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
//        stuForm.add(stuNameField);
//
//        stuForm.add(Box.createVerticalStrut(10));
//        stuForm.add(Theme.label("Student ID", Theme.SMALL, Theme.MUTED));
//        stuForm.add(Box.createVerticalStrut(4));
//        stuIdField = Theme.styledField(20);
//        stuIdField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
//        stuForm.add(stuIdField);
//
//        stuForm.add(Box.createVerticalStrut(14));
//        JButton addStuBtn = Theme.primaryButton("+ Add Student");
//        addStuBtn.setAlignmentX(LEFT_ALIGNMENT);
//        addStuBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
//        stuForm.add(addStuBtn);
//
//        stuForm.add(Box.createVerticalStrut(8));
//        stuResultLabel = Theme.label("", Theme.SMALL, Theme.GREEN);
//        stuResultLabel.setAlignmentX(LEFT_ALIGNMENT);
//        stuForm.add(stuResultLabel);
//
//        String[] stuCols = {"Student Name", "Student ID"};
//        stuTableModel = new DefaultTableModel(stuCols, 0) {
//            public boolean isCellEditable(int r, int c) { return false; }
//        };
//        JTable stuTable = new JTable(stuTableModel);
//        Theme.styleTable(stuTable);
//        JScrollPane stuScroll = Theme.scroll(stuTable);
//        stuScroll.setPreferredSize(new Dimension(0, 180));
//
//        leftPane.add(stuForm,   BorderLayout.CENTER);
//        leftPane.add(stuScroll, BorderLayout.SOUTH);
//
//        // ══ RIGHT — Register Books ════════════════════
//        JPanel rightPane = new JPanel(new BorderLayout(0, 10));
//        rightPane.setOpaque(false);
//        rightPane.add(Theme.label("📖  Register Books", Theme.HEADING, Theme.TEXT), BorderLayout.NORTH);
//
//        JPanel bookForm = Theme.card();
//        bookForm.setLayout(new BoxLayout(bookForm, BoxLayout.Y_AXIS));
//
//        bookForm.add(Theme.label("Book Code  (e.g. BK001)", Theme.SMALL, Theme.MUTED));
//        bookForm.add(Box.createVerticalStrut(4));
//        bookCodeField = Theme.styledField(20);
//        bookCodeField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
//        bookForm.add(bookCodeField);
//
//        bookForm.add(Box.createVerticalStrut(10));
//        bookForm.add(Theme.label("Book Title", Theme.SMALL, Theme.MUTED));
//        bookForm.add(Box.createVerticalStrut(4));
//        bookTitleField = Theme.styledField(20);
//        bookTitleField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
//        bookForm.add(bookTitleField);
//
//        bookForm.add(Box.createVerticalStrut(14));
//        JButton addBookBtn = Theme.successButton("+ Add Book");
//        addBookBtn.setAlignmentX(LEFT_ALIGNMENT);
//        addBookBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
//        bookForm.add(addBookBtn);
//
//        bookForm.add(Box.createVerticalStrut(8));
//        bookResultLabel = Theme.label("", Theme.SMALL, Theme.GREEN);
//        bookResultLabel.setAlignmentX(LEFT_ALIGNMENT);
//        bookForm.add(bookResultLabel);
//
//        String[] bookCols = {"Book Code", "Book Title"};
//        bookTableModel = new DefaultTableModel(bookCols, 0) {
//            public boolean isCellEditable(int r, int c) { return false; }
//        };
//        JTable bookTable = new JTable(bookTableModel);
//        Theme.styleTable(bookTable);
//        JScrollPane bookScroll = Theme.scroll(bookTable);
//        bookScroll.setPreferredSize(new Dimension(0, 180));
//
//        rightPane.add(bookForm,   BorderLayout.CENTER);
//        rightPane.add(bookScroll, BorderLayout.SOUTH);
//
//        add(leftPane);
//        add(rightPane);
//
//        // ── Listeners ─────────────────────────────────
//        addStuBtn.addActionListener(e -> addStudent());
//        stuIdField.addActionListener(e -> addStudent());
//        addBookBtn.addActionListener(e -> addBook());
//        bookTitleField.addActionListener(e -> addBook());
//    }
//
//    /** Called by DashboardPanel so that the BorrowPanel dropdown stays in sync. */
//    void linkBorrowPanel(BorrowPanel bp) { this.borrowPanel = bp; }
//
//    private void addStudent() {
//        String name = stuNameField.getText().trim();
//        String id   = stuIdField.getText().trim();
//        String err  = engine.registerStudent(name, id);
//
//        if (err != null) {
//            stuResultLabel.setForeground(Theme.RED);
//            stuResultLabel.setText(err);
//        } else {
//            stuResultLabel.setForeground(Theme.GREEN);
//            stuResultLabel.setText("✔ " + name + " (" + id + ") registered successfully.");
//            stuTableModel.addRow(new Object[]{ name, id });
//            stuNameField.setText("");
//            stuIdField.setText("");
//            // Update the borrow panel's student dropdown
//            if (borrowPanel != null) borrowPanel.addStudentToCombo(new Students(name, id));
//        }
//    }
//
//    private void addBook() {
//        String code  = bookCodeField.getText().trim();
//        String title = bookTitleField.getText().trim();
//        String err   = engine.registerBook(code, title);
//
//        if (err != null) {
//            bookResultLabel.setForeground(Theme.RED);
//            bookResultLabel.setText(err);
//        } else {
//            bookResultLabel.setForeground(Theme.GREEN);
//            bookResultLabel.setText("✔ \"" + title + "\" (" + code.toUpperCase() + ") added.");
//            bookTableModel.addRow(new Object[]{ code.toUpperCase(), title });
//            bookCodeField.setText("");
//            bookTitleField.setText("");
//        }
//    }
//}
//
//// ─────────────────────────────────────────────
////  PANEL 2 — BOOK CATALOG
//// ─────────────────────────────────────────────
//
//class CatalogPanel extends JPanel {
//
//    private final LibraryEngine     engine;
//    private final DefaultTableModel tableModel;
//
//    CatalogPanel(LibraryEngine engine) {
//        this.engine = engine;
//        setBackground(Theme.BG);
//        setLayout(new BorderLayout(0, 10));
//        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
//
//        JButton refresh = Theme.primaryButton("↻  Refresh");
//        refresh.addActionListener(e -> loadTable());
//
//        JPanel header = new JPanel(new BorderLayout());
//        header.setOpaque(false);
//        header.add(Theme.label("All Books", Theme.HEADING, Theme.TEXT), BorderLayout.WEST);
//        header.add(refresh, BorderLayout.EAST);
//
//        String[] cols = {"Code", "Title", "Status", "Borrowed By", "Due Date"};
//        tableModel = new DefaultTableModel(cols, 0) {
//            public boolean isCellEditable(int r, int c) { return false; }
//        };
//
//        JTable table = new JTable(tableModel);
//        Theme.styleTable(table);
//
//        // Colour the Status column green/yellow
//        table.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
//            public Component getTableCellRendererComponent(
//                    JTable tbl, Object val, boolean sel, boolean foc, int row, int col) {
//                super.getTableCellRendererComponent(tbl, val, sel, foc, row, col);
//                setBackground(sel ? Theme.ACCENT : Theme.CARD);
//                setForeground("Available".equals(val) ? Theme.GREEN : Theme.YELLOW);
//                setFont(new Font("Segoe UI", Font.BOLD, 12));
//                return this;
//            }
//        });
//
//        add(header, BorderLayout.NORTH);
//        add(Theme.scroll(table), BorderLayout.CENTER);
//        loadTable();
//    }
//
//    private void loadTable() {
//        tableModel.setRowCount(0);
//        for (Book b : engine.getAllBooks()) {
//            tableModel.addRow(new Object[]{
//                    b.code, b.title, b.status,
//                    b.borrowedBy != null ? b.borrowedBy : "—",
//                    b.dueDate    != null ? b.dueDate.toString() : "—"
//            });
//        }
//    }
//}
//
//// ─────────────────────────────────────────────
////  PANEL 3 — BORROW BOOKS
//// ─────────────────────────────────────────────
//
//class BorrowPanel extends JPanel {
//
//    private final LibraryEngine          engine;
//    private final JComboBox<Students>     studentCombo;
//    private final JSpinner               numBooksSpinner;
//    private final JPanel                 booksEntryPanel;
//    private final List<JTextField>       codeFields  = new ArrayList<>();
//    private final List<JSpinner>         daySpinners = new ArrayList<>();
//    private final JTextArea              resultArea;
//
//    BorrowPanel(LibraryEngine engine) {
//        this.engine = engine;
//        setBackground(Theme.BG);
//        setLayout(new BorderLayout(0, 0));
//        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
//
//        // ── Step 1: Select student ──────────────────
//        JPanel step1 = Theme.card();
//        step1.setLayout(new BoxLayout(step1, BoxLayout.Y_AXIS));
//        step1.add(Theme.label("Step 1 — Select Student", Theme.HEADING, Theme.TEXT));
//        step1.add(Box.createVerticalStrut(4));
//        step1.add(Theme.label("Choose the student who is borrowing.", Theme.SMALL, Theme.MUTED));
//        step1.add(Box.createVerticalStrut(12));
//
//        studentCombo = Theme.styledCombo();
//        studentCombo.insertItemAt(null, 0);          // blank placeholder
//        studentCombo.setSelectedIndex(0);
//        studentCombo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
//        studentCombo.setPreferredSize(new Dimension(300, 38));
//        step1.add(studentCombo);
//
//        // ── Step 2: How many books ──────────────────
//        JPanel step2 = Theme.card();
//        step2.setLayout(new FlowLayout(FlowLayout.LEFT, 12, 0));
//        step2.add(Theme.label("Step 2 — How many books? (1 – 3)", Theme.HEADING, Theme.TEXT));
//
//        numBooksSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 3, 1));
//        numBooksSpinner.setPreferredSize(new Dimension(70, 34));
//        Theme.styleSpinner(numBooksSpinner);
//        JButton setBtn = Theme.primaryButton("Set");
//        step2.add(numBooksSpinner);
//        step2.add(setBtn);
//
//        // ── Step 3: Book code + days rows ───────────
//        booksEntryPanel = new JPanel();
//        booksEntryPanel.setBackground(Theme.BG);
//        booksEntryPanel.setLayout(new BoxLayout(booksEntryPanel, BoxLayout.Y_AXIS));
//
//        JButton borrowAllBtn = Theme.successButton("✔  Borrow All");
//        borrowAllBtn.setAlignmentX(LEFT_ALIGNMENT);
//
//        // ── Result area ─────────────────────────────
//        resultArea = new JTextArea(6, 40);
//        resultArea.setEditable(false);
//        resultArea.setBackground(Theme.CARD);
//        resultArea.setForeground(Theme.TEXT);
//        resultArea.setFont(Theme.MONO);
//        resultArea.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
//        resultArea.setLineWrap(true);
//        resultArea.setWrapStyleWord(true);
//
//        JPanel bottomPanel = new JPanel(new BorderLayout(0, 10));
//        bottomPanel.setOpaque(false);
//        bottomPanel.add(borrowAllBtn,             BorderLayout.NORTH);
//        bottomPanel.add(Theme.scroll(resultArea), BorderLayout.CENTER);
//
//        // Stack step1 + step2 at the top
//        JPanel topStack = new JPanel();
//        topStack.setLayout(new BoxLayout(topStack, BoxLayout.Y_AXIS));
//        topStack.setOpaque(false);
//        topStack.add(step1);
//        topStack.add(Box.createVerticalStrut(10));
//        topStack.add(step2);
//        topStack.add(Box.createVerticalStrut(10));
//
//        JScrollPane scroll = Theme.scroll(booksEntryPanel);
//
//        scroll.setOpaque(false);
//        scroll.getViewport().setOpaque(false);
//        scroll.setBorder(null);
//
//        add(topStack,    BorderLayout.NORTH);
//        add(scroll,      BorderLayout.CENTER);
//        add(bottomPanel, BorderLayout.SOUTH);
//
//        // Listeners
//        setBtn.addActionListener(e -> buildBookFields());
//        borrowAllBtn.addActionListener(e -> processBorrow());
//        buildBookFields();
//    }
//
//    /** Called by RegisterPanel whenever a new student is added. */
//    void addStudentToCombo(Students s) {
//        studentCombo.addItem(s);
//    }
//
//    private void buildBookFields() {
//        int num = (int) numBooksSpinner.getValue();
//        booksEntryPanel.removeAll();
//        codeFields.clear();
//        daySpinners.clear();
//
//        for (int i = 0; i < num; i++) {
//            JPanel row = Theme.card();
//            row.setLayout(new FlowLayout(FlowLayout.LEFT, 12, 4));
//            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
//            row.setAlignmentX(LEFT_ALIGNMENT);
//
//            row.add(Theme.label("Book " + (i + 1) + " Code:", Theme.BODY, Theme.MUTED));
//            JTextField codeF = Theme.styledField(12);
//            codeF.setPreferredSize(new Dimension(130, 34));
//            row.add(codeF);
//            codeFields.add(codeF);
//
//            row.add(Theme.label("Days:", Theme.BODY, Theme.MUTED));
//            JSpinner dayS = new JSpinner(new SpinnerNumberModel(7, 1, 90, 1));
//            dayS.setPreferredSize(new Dimension(70, 34));
//            Theme.styleSpinner(dayS);
//            row.add(dayS);
//            daySpinners.add(dayS);
//
//            booksEntryPanel.add(Box.createVerticalStrut(6));
//            booksEntryPanel.add(row);
//        }
//        booksEntryPanel.revalidate();
//        booksEntryPanel.repaint();
//    }
//
//    private void processBorrow() {
//        Students student = (Students) studentCombo.getSelectedItem();
//        if (student == null) {
//            resultArea.setForeground(Theme.RED);
//            resultArea.setText("Please select a student before borrowing.");
//            return;
//        }
//
//        StringBuilder sb = new StringBuilder();
//        for (int i = 0; i < codeFields.size(); i++) {
//            String code = codeFields.get(i).getText().trim();
//            int    days = (int) daySpinners.get(i).getValue();
//            if (code.isEmpty()) {
//                sb.append("Book ").append(i + 1).append(": No code entered.\n");
//                continue;
//            }
//            String result = engine.borrowBook(code, student, days);
//            sb.append("Book ").append(i + 1).append(": ").append(result).append("\n");
//        }
//
//        boolean hasError = sb.toString().contains("ERROR");
//        resultArea.setForeground(hasError ? Theme.YELLOW : Theme.GREEN);
//        resultArea.setText(sb.toString());
//    }
//}
//
//// ─────────────────────────────────────────────
////  PANEL 4 — RETURN BOOKS
//// ─────────────────────────────────────────────
//
//class ReturnPanel extends JPanel {
//
//    private final LibraryEngine engine;
//    private final JTextField    codeField;
//    private final JTextArea     resultArea;
//
//    ReturnPanel(LibraryEngine engine) {
//        this.engine = engine;
//        setBackground(Theme.BG);
//        setLayout(new BorderLayout(0, 16));
//        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
//
//        // ── Input card ──────────────────────────────
//        JPanel card = Theme.card();
//        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
//
//        JLabel titleLbl = Theme.label("Return a Book", Theme.HEADING, Theme.TEXT);
//        titleLbl.setAlignmentX(LEFT_ALIGNMENT);
//
//        JLabel sub = Theme.label(
//                "Enter the book code to process the return and calculate any overdue fine (KES 50/day).",
//                Theme.SMALL, Theme.MUTED);
//        sub.setAlignmentX(LEFT_ALIGNMENT);
//
//        JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
//        inputRow.setOpaque(false);
//
//        codeField = Theme.styledField(16);
//        codeField.setPreferredSize(new Dimension(180, 38));
//
//        JButton returnBtn = Theme.dangerButton();
//        inputRow.add(Theme.label("Book Code:", Theme.BODY, Theme.MUTED));
//        inputRow.add(codeField);
//        inputRow.add(returnBtn);
//
//        card.add(titleLbl);
//        card.add(Box.createVerticalStrut(4));
//        card.add(sub);
//        card.add(Box.createVerticalStrut(16));
//        card.add(inputRow);
//
//        // ── Result area ─────────────────────────────
//        resultArea = new JTextArea(10, 50);
//        resultArea.setEditable(false);
//        resultArea.setBackground(Theme.CARD);
//        resultArea.setForeground(Theme.TEXT);
//        resultArea.setFont(Theme.MONO);
//        resultArea.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
//        resultArea.setLineWrap(true);
//        resultArea.setWrapStyleWord(true);
//
//        JPanel resultPanel = new JPanel(new BorderLayout(0, 8));
//        resultPanel.setOpaque(false);
//        resultPanel.add(Theme.label("Result", Theme.HEADING, Theme.TEXT), BorderLayout.NORTH);
//        resultPanel.add(Theme.scroll(resultArea), BorderLayout.CENTER);
//
//        add(card,        BorderLayout.NORTH);
//        add(resultPanel, BorderLayout.CENTER);
//
//        // Listeners
//        returnBtn.addActionListener(e -> processReturn());
//        codeField.addActionListener(e -> processReturn());
//    }
//
//    private void processReturn() {
//        String code = codeField.getText().trim();
//        if (code.isEmpty()) {
//            resultArea.setForeground(Theme.RED);
//            resultArea.setText("Please enter a book code.");
//            return;
//        }
//        String result = engine.returnBook(code);
//        if (result.startsWith("ERROR")) {
//            resultArea.setForeground(Theme.RED);
//        } else if (result.startsWith("LATE")) {
//            resultArea.setForeground(Theme.YELLOW);
//        } else {
//            resultArea.setForeground(Theme.GREEN);
//        }
//        resultArea.setText(result + "\n\nBook status updated to: Available\nProcess Complete.");
//        codeField.setText("");
//    }
//}
//
//

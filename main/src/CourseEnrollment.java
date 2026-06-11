
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalTime;
import java.util.*;
import java.util.List;

class Students {
    private String studentId;
    private String name;

    public Students(String studentId, String name){
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }
    @Override
    public String toString(){
        return "[Student | id: " + studentId + " | Name: " + name + "]";
    }
}

class Course {
    private String courseName;
    private int maxCapacity;
    private  int enrolledCount;
    private List<Students> enrolledList;
    private Queue<Students> waitList;

    public Course (String courseName, int maxCapacity){
        this.courseName = courseName;
        this.maxCapacity = maxCapacity;
        this.enrolledCount = 0;
        this.enrolledList = new ArrayList<>(); // arraylist object
        this.waitList = new LinkedList<>(); // used as a queue
    }

    public void enroll(Students student) {
        System.out.println("enroll() called with: " + student);

        if (enrolledCount < maxCapacity) {
            enrolledList.add(student);
            enrolledCount++;
            System.out.println("succesful " + student.getName() + "enrolled successfully");

        }else {
            waitList.add(student);
            System.out.println(" ... " + student.getName() + "added to waitlist position" + waitList.size());
        }
    }


    public String dropCourse(Students student) {
        System.out.println("drop course: " + student);
        StringBuilder log = new StringBuilder();

        if (enrolledList.contains(student)) {
            enrolledList.remove(student);
            enrolledCount--;
            System.out.println(student.getName() + "student has dropped the course");

            if (!waitList.isEmpty()) {
                Students nextStudent = waitList.poll();
                enrolledList.add(nextStudent);
                enrolledCount++;
                System.out.println(nextStudent.getName() + "promoted from the wait list and is now enrolled");
            } else {
                System.out.println("no student on the waitList. seat remains open");
            }
        }else {
            System.out.println("Error. Student not found in the enrolledList");
        }
        return null;
    }

    public void printRoster() {
        System.out.println("Enrolled roster (" + courseName + ")");
        if (enrolledList.isEmpty()) {
            System.out.println("no student currently enrolled");
        }else {
            int index = 1;
            for (Students s : enrolledList) {
                System.out.println(index++ + "." + s);
            }
        }
        System.out.println("wait list");
        if (waitList.isEmpty()) {
            System.out.println("wait list is empty");
        }else{
            int pos = 1;
            for (Students s : waitList) {
                System.out.println("Position " + pos++ + ": " + s);
            }
        }
        System.out.println(" ");
    }

    public void getStatus() {
        System.out.println("course: " + courseName);
        System.out.println("Seats: " + enrolledCount + "/ " + maxCapacity);
        System.out.println("wait list size: " + waitList.size());
    }

    @Override
    public String toString() {
        return "[Course | Name: " + courseName + " | Capacity: " + maxCapacity + "]";
    }

    public List<Students> getEnrolledList() {

        return enrolledList;
    }

    public String getCourseName() {

        return courseName;
    }

    public String getEnrolledCount() {

        return String.valueOf(enrolledCount);
    }

    public String getMaxCapacity() {

        return String.valueOf(maxCapacity);
    }

    public Queue<Students> getWaitList() {

        return waitList;
    }
}


public class CourseEnrollment extends JFrame {

    // ======================== DATA ========================
    private final Map<String, Students> studentsMap = new HashMap<>();
    private final Map<String, Course> coursesMap = new HashMap<>();

    // ======================== GUI COMPONENTS ========================
    private JTextField txtStudentId, txtStudentName;
    private JTable studentTable;
    private DefaultTableModel studentModel;

    private JComboBox<String> cmbStudents, cmbCourses, cmbDropCourse, cmbDropStudent;

    private JTable enrolledTable, waitlistTable, allCoursesTable;
    private DefaultTableModel enrolledModel, waitlistModel, allCoursesModel;

    private JTextArea txtLog;

    private JLabel lblTotalStudents, lblTotalCourses, lblTotalEnrolled, lblTotalWaitlist;

    public CourseEnrollment() {
        setTitle("📚 EduEnroll - Course Enrollment System");
        setSize(1280, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 245, 250));

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(245, 245, 250));

        // ======================== HEADER ========================
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 51, 102));
        headerPanel.setPreferredSize(new Dimension(0, 90));

        JLabel titleLabel = new JLabel("📚 EduEnroll", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 34));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);

        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 12, 0));
        statsPanel.setOpaque(false);

        lblTotalStudents = createStatLabel("Students", "0");
        lblTotalCourses = createStatLabel("Courses", "0");
        lblTotalEnrolled = createStatLabel("Enrolled", "0");
        lblTotalWaitlist = createStatLabel("On Waitlist", "0");

        statsPanel.add(lblTotalStudents);
        statsPanel.add(lblTotalCourses);
        statsPanel.add(lblTotalEnrolled);
        statsPanel.add(lblTotalWaitlist);
        headerPanel.add(statsPanel, BorderLayout.SOUTH);

        // ======================== LEFT PANEL: MANAGE STUDENTS (Improved) ========================
        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.setPreferredSize(new Dimension(380, 0));

        // Add Student Form
        JPanel addStudentForm = createTitledPanel("➕ Add New Student", new Color(0, 102, 204));
        addStudentForm.setLayout(new GridLayout(3, 2, 12, 12));

        addStudentForm.add(new JLabel("Student ID:", SwingConstants.RIGHT));
        txtStudentId = new JTextField();
        addStudentForm.add(txtStudentId);

        addStudentForm.add(new JLabel("Full Name:", SwingConstants.RIGHT));
        txtStudentName = new JTextField();
        addStudentForm.add(txtStudentName);

        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        JButton btnAddStudent = createStyledButton("Add Student", new Color(0, 153, 76));
        btnAddStudent.addActionListener(e -> addStudent());

        JButton btnClear = createStyledButton("Clear", new Color(100, 100, 100));
        btnClear.addActionListener(e -> clearStudentFields());

        btnPanel.add(btnAddStudent);
        btnPanel.add(btnClear);
        addStudentForm.add(new JLabel(""));
        addStudentForm.add(btnPanel);

        // Students Table
        studentModel = new DefaultTableModel(new String[]{"Student ID", "Full Name"}, 0);
        studentTable = new JTable(studentModel);
        styleTable(studentTable);

        JScrollPane studentScroll = new JScrollPane(studentTable);
        JPanel studentTablePanel = createTitledScrollPanel("📋 All Students (" + studentsMap.size() + ")", studentScroll);

        JButton btnRemoveStudent = createStyledButton("🗑 Remove Selected Student", new Color(204, 0, 0));
        btnRemoveStudent.addActionListener(e -> removeSelectedStudent());

        leftPanel.add(addStudentForm, BorderLayout.NORTH);
        leftPanel.add(studentTablePanel, BorderLayout.CENTER);
        leftPanel.add(btnRemoveStudent, BorderLayout.SOUTH);

        // ======================== RIGHT SIDE ========================
        JPanel rightPanel = new JPanel(new BorderLayout(15, 15));

        // Add Course
        JPanel addCoursePanel = createTitledPanel("➕ Add New Course", new Color(0, 102, 204));
        addCoursePanel.setLayout(new GridLayout(3, 2, 12, 12));

        addCoursePanel.add(new JLabel("Course Name:", SwingConstants.RIGHT));
        JTextField txtCourseName = new JTextField();
        addCoursePanel.add(txtCourseName);

        addCoursePanel.add(new JLabel("Max Capacity:", SwingConstants.RIGHT));
        JTextField txtMaxCapacity = new JTextField();
        addCoursePanel.add(txtMaxCapacity);

        JButton btnAddCourse = createStyledButton("Add Course", new Color(0, 153, 76));
        btnAddCourse.addActionListener(e -> addCourse(txtCourseName, txtMaxCapacity));
        addCoursePanel.add(new JLabel(""));
        addCoursePanel.add(btnAddCourse);

        // Action Buttons Row
        JPanel actionPanel = new JPanel(new GridLayout(1, 4, 12, 0));

        // Enroll
        JPanel enrollPanel = createTitledPanel("Enroll", new Color(0, 153, 76));
        enrollPanel.setLayout(new GridLayout(3, 2, 8, 8));
        enrollPanel.add(new JLabel("Student:"));
        cmbStudents = new JComboBox<>();
        enrollPanel.add(cmbStudents);
        enrollPanel.add(new JLabel("Course:"));
        cmbCourses = new JComboBox<>();
        cmbCourses.addActionListener(e -> refreshCurrentTables());
        enrollPanel.add(cmbCourses);

        JButton btnEnroll = createStyledButton("Enroll Now", new Color(0, 153, 76));
        btnEnroll.addActionListener(e -> enrollStudent());
        enrollPanel.add(btnEnroll);

        // Drop
        JPanel dropPanel = createTitledPanel("Drop", new Color(204, 0, 0));
        dropPanel.setLayout(new GridLayout(3, 2, 8, 8));
        dropPanel.add(new JLabel("Course:"));
        cmbDropCourse = new JComboBox<>();
        cmbDropCourse.addActionListener(e -> updateDropStudentCombo());
        dropPanel.add(cmbDropCourse);
        dropPanel.add(new JLabel("Student:"));
        cmbDropStudent = new JComboBox<>();
        dropPanel.add(cmbDropStudent);

        JButton btnDrop = createStyledButton("Drop Student", new Color(204, 0, 0));
        btnDrop.addActionListener(e -> dropStudent());
        dropPanel.add(btnDrop);

        // Search & Quick Actions
        JPanel searchPanel = createTitledPanel("Search", new Color(255, 140, 0));
        JTextField txtSearch = new JTextField();
        JButton btnSearch = createStyledButton("🔍 Search", new Color(255, 140, 0));
        btnSearch.addActionListener(e -> searchStudent(txtSearch.getText().trim()));
        searchPanel.setLayout(new GridLayout(3, 1, 5, 5));
        searchPanel.add(new JLabel("ID or Name:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);

        JPanel quickPanel = createTitledPanel("Quick", new Color(128, 0, 128));
        JButton btnViewAll = createStyledButton("All Courses", new Color(128, 0, 128));
        btnViewAll.addActionListener(e -> showAllCoursesDialog());
        quickPanel.add(btnViewAll);

        actionPanel.add(enrollPanel);
        actionPanel.add(dropPanel);
        actionPanel.add(searchPanel);
        actionPanel.add(quickPanel);

        // Tables
        JPanel tablesPanel = new JPanel(new GridLayout(1, 3, 12, 0));
        enrolledModel = new DefaultTableModel(new String[]{"ID", "Name"}, 0);
        waitlistModel = new DefaultTableModel(new String[]{"Pos", "ID", "Name"}, 0);
        allCoursesModel = new DefaultTableModel(new String[]{"Course", "Enrolled", "Capacity", "Waitlist", "Status"}, 0);

        enrolledTable = new JTable(enrolledModel);
        waitlistTable = new JTable(waitlistModel);
        allCoursesTable = new JTable(allCoursesModel);

        styleTable(enrolledTable);
        styleTable(waitlistTable);
        styleTable(allCoursesTable);

        tablesPanel.add(createTitledScrollPanel("✅ Enrolled", new JScrollPane(enrolledTable)));
        tablesPanel.add(createTitledScrollPanel("⏳ Waitlist", new JScrollPane(waitlistTable)));
        tablesPanel.add(createTitledScrollPanel("📊 All Courses", new JScrollPane(allCoursesTable)));

        // Log
        txtLog = new JTextArea();
        txtLog.setEditable(false);
        txtLog.setFont(new Font("Consolas", Font.PLAIN, 13));
        txtLog.setBackground(new Color(25, 25, 25));
        txtLog.setForeground(new Color(0, 255, 180));

        JPanel logPanel = createTitledScrollPanel("📜 Activity Log", new JScrollPane(txtLog));

        // ======================== ASSEMBLE RIGHT PANEL ========================
        JPanel rightTop = new JPanel(new BorderLayout(10, 10));
        rightTop.add(addCoursePanel, BorderLayout.NORTH);
        rightTop.add(actionPanel, BorderLayout.CENTER);

        rightPanel.add(rightTop, BorderLayout.NORTH);
        rightPanel.add(tablesPanel, BorderLayout.CENTER);
        rightPanel.add(logPanel, BorderLayout.SOUTH);

        // ======================== MAIN LAYOUT ========================
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        splitPane.setDividerLocation(400);
        splitPane.setResizeWeight(0.3);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(splitPane, BorderLayout.CENTER);

        add(mainPanel);

        // Initialize
        addWindowListener(new WindowAdapter() {
            public void windowOpened(WindowEvent e) {
                refreshEverything();
            }
        });

        log("🚀 EduEnroll System started successfully. Ready to add students!");
    }

    // ======================== STUDENT MANAGEMENT METHODS ========================
    private void addStudent() {
        String id = txtStudentId.getText().trim();
        String name = txtStudentName.getText().trim();

        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Student ID and Name are required!", "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (studentsMap.containsKey(id)) {
            JOptionPane.showMessageDialog(this, "A student with this ID already exists!", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Students student = new Students(id, name);
        studentsMap.put(id, student);

        studentModel.addRow(new Object[]{id, name});
        log("✅ Student added successfully: " + id + " - " + name);

        clearStudentFields();
        refreshCombos();
        updateStats();
    }

    private void clearStudentFields() {
        txtStudentId.setText("");
        txtStudentName.setText("");
        txtStudentId.requestFocus();
    }

    private void removeSelectedStudent() {
        int row = studentTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to remove.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String id = (String) studentModel.getValueAt(row, 0);
        String name = (String) studentModel.getValueAt(row, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Remove student " + name + " (" + id + ")?\nThis cannot be undone.",
                "Confirm Removal", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            studentsMap.remove(id);
            studentModel.removeRow(row);
            log("🗑 Student removed: " + id + " - " + name);
            refreshCombos();
            updateStats();
        }
    }

    // ======================== OTHER METHODS (same as before but improved) ========================
    private void addCourse(JTextField txtCourseName, JTextField txtMaxCapacity) {
        String name = txtCourseName.getText().trim();
        String capStr = txtMaxCapacity.getText().trim();

        if (name.isEmpty() || capStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter course name and capacity.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int capacity;
        try {
            capacity = Integer.parseInt(capStr);
            if (capacity < 1) throw new Exception();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Capacity must be a positive number!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (coursesMap.containsKey(name)) {
            JOptionPane.showMessageDialog(this, "Course already exists!", "Duplicate", JOptionPane.WARNING_MESSAGE);
            return;
        }

        coursesMap.put(name, new Course(name, capacity));
        log("✅ Course added: " + name + " (Capacity: " + capacity + ")");
        txtCourseName.setText("");
        txtMaxCapacity.setText("");
        refreshEverything();
    }

    private void enrollStudent() { /* same as previous version */
        String studentStr = (String) cmbStudents.getSelectedItem();
        String courseName = (String) cmbCourses.getSelectedItem();
        if (studentStr == null || courseName == null) return;

        String id = studentStr.split(" - ")[0];
        Students student = studentsMap.get(id);
        Course course = coursesMap.get(courseName);

        course.enroll(student);
        log("✅ Enrolled: " + student.getName() + " → " + courseName);
        refreshCurrentTables();
        refreshAllCoursesTable();
        updateStats();
    }

    private void dropStudent() { /* same logic */
        String courseName = (String) cmbDropCourse.getSelectedItem();
        String studentStr = (String) cmbDropStudent.getSelectedItem();
        if (courseName == null || studentStr == null) return;

        String id = studentStr.split(" - ")[0];
        Students student = studentsMap.get(id);
        Course course = coursesMap.get(courseName);

        course.dropCourse(student);
        log("🗑 Dropped: " + student.getName() + " from " + courseName);
        refreshCurrentTables();
        updateDropStudentCombo();
        refreshAllCoursesTable();
        updateStats();
    }

    private void refreshEverything() {
        refreshStudentTable();
        refreshCombos();
        refreshAllCoursesTable();
        updateStats();
    }

    private void refreshStudentTable() {
        studentModel.setRowCount(0);
        for (Students s : studentsMap.values()) {
            studentModel.addRow(new Object[]{s.getStudentId(), s.getName()});
        }
    }

    private void refreshCombos() {
        cmbStudents.removeAllItems();
        studentsMap.values().forEach(s -> cmbStudents.addItem(s.getStudentId() + " - " + s.getName()));

        cmbCourses.removeAllItems();
        cmbDropCourse.removeAllItems();
        coursesMap.keySet().forEach(name -> {
            cmbCourses.addItem(name);
            cmbDropCourse.addItem(name);
        });

        updateDropStudentCombo();
    }

    private void updateDropStudentCombo() {
        cmbDropStudent.removeAllItems();
        String courseName = (String) cmbDropCourse.getSelectedItem();
        if (courseName == null) return;
        Course c = coursesMap.get(courseName);
        c.getEnrolledList().forEach(s -> cmbDropStudent.addItem(s.getStudentId() + " - " + s.getName()));
    }

    private void refreshCurrentTables() {
        String courseName = (String) cmbCourses.getSelectedItem();
        if (courseName != null) refreshTables(courseName);
    }

    private void refreshTables(String courseName) {
        Course course = coursesMap.get(courseName);
        if (course == null) return;

        enrolledModel.setRowCount(0);
        course.getEnrolledList().forEach(s -> enrolledModel.addRow(new Object[]{s.getStudentId(), s.getName()}));

        waitlistModel.setRowCount(0);
        int pos = 1;
        for (Students s : course.getWaitList()) {
            waitlistModel.addRow(new Object[]{pos++, s.getStudentId(), s.getName()});
        }
    }

    private void refreshAllCoursesTable() {
        allCoursesModel.setRowCount(0);
        for (Course c : coursesMap.values()) {
            String status = Integer.parseInt(c.getEnrolledCount()) < Integer.parseInt(c.getMaxCapacity()) ? "🟢 Open" : "🔴 Full";
            allCoursesModel.addRow(new Object[]{
                    c.getCourseName(),
                    c.getEnrolledCount(),
                    c.getMaxCapacity(),
                    c.getWaitList().size(),
                    status
            });
        }
    }

    private void updateStats() {
        lblTotalStudents.setText("<html><b>Students</b><br><font size='+3'>" + studentsMap.size() + "</font></html>");
        lblTotalCourses.setText("<html><b>Courses</b><br><font size='+3'>" + coursesMap.size() + "</font></html>");

        int enrolled = coursesMap.values().stream().mapToInt(c -> c.getEnrolledList().size()).sum();
        int wait = coursesMap.values().stream().mapToInt(c -> c.getWaitList().size()).sum();

        lblTotalEnrolled.setText("<html><b>Enrolled</b><br><font size='+3'>" + enrolled + "</font></html>");
        lblTotalWaitlist.setText("<html><b>Waitlist</b><br><font size='+3'>" + wait + "</font></html>");
    }

    private void searchStudent(String query) { /* same as before */
        if (query.isEmpty()) return;
        // ... (same search logic from previous version)
        StringBuilder sb = new StringBuilder("Search Results for \"" + query + "\":\n\n");
        boolean found = false;
        for (Course c : coursesMap.values()) {
            for (Students s : c.getEnrolledList()) {
                if (s.getStudentId().equalsIgnoreCase(query) || s.getName().toLowerCase().contains(query.toLowerCase())) {
                    sb.append("✅ Enrolled in: ").append(c.getCourseName()).append("\n");
                    found = true;
                }
            }
            int p = 1;
            for (Students s : c.getWaitList()) {
                if (s.getStudentId().equalsIgnoreCase(query) || s.getName().toLowerCase().contains(query.toLowerCase())) {
                    sb.append("⏳ Waitlist Position ").append(p++).append(": ").append(c.getCourseName()).append("\n");
                    found = true;
                }
            }
        }
        if (!found) sb.append("No matching student found.");
        JOptionPane.showMessageDialog(this, sb.toString(), "Search Result", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showAllCoursesDialog() {
        refreshAllCoursesTable();
        JOptionPane.showMessageDialog(this, new JScrollPane(allCoursesTable), "All Courses Overview", JOptionPane.INFORMATION_MESSAGE);
    }

    private void log(String message) {
        txtLog.append("[" + LocalTime.now().withNano(0) + "] " + message + "\n");
        txtLog.setCaretPosition(txtLog.getDocument().getLength());
    }

    // Style helpers (same as before)
    private JLabel createStatLabel(String title, String value) {
        JLabel l = new JLabel("<html><b>" + title + "</b><br><font size='+3'>" + value + "</font></html>", SwingConstants.CENTER);
        l.setForeground(Color.WHITE);
        l.setOpaque(true);
        l.setBackground(new Color(0, 102, 204));
        return l;
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.BOLD, 14));
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        return b;
    }

    private JPanel createTitledPanel(String title, Color accent) {
        JPanel p = new JPanel();
        p.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(accent, 3), " " + title + " ",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 15), accent));
        p.setBackground(Color.WHITE);
        return p;
    }

    private JPanel createTitledScrollPanel(String title, JScrollPane scroll) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder(title));
        p.add(scroll);
        return p;
    }

    private void styleTable(JTable table) {
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.setSelectionBackground(new Color(0, 153, 204));
    }

    // ======================== MAIN ========================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel"); }
            catch (Exception ignored) {}
            new CourseEnrollment().setVisible(true);
        });
    }
}

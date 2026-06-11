import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

enum Priority {
    HIGH, MEDIUM, LOW
}

class Task {
    private static int nextId = 1;
    private final int id;
    private String title;
    private String description;
    private LocalDate deadline;
    private Priority priority;
    private boolean completed;

    public Task(String title, String description, LocalDate deadline, Priority priority) {
        this.id = nextId++;
        this.title = title;
        this.description = (description == null) ? "" : description;
        this.deadline = deadline;
        this.priority = priority;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}

public class TaskManager extends JFrame {
    private final List<Task> tasks = new ArrayList<>();
    private final DefaultTableModel tableModel;
    private final JTable taskTable;
    private final JTextArea detailsArea;

    public TaskManager() {
        setTitle("Task Manager - Simple & Easy to Use");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);

        // Table setup
        String[] columnNames = {"ID", "Title", "Deadline", "Priority", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        taskTable = new JTable(tableModel);
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskTable.getSelectionModel().addListSelectionListener(e -> showTaskDetails());
        taskTable.getColumnModel().getColumn(1).setPreferredWidth(250); // Wider title column
        taskTable.getColumnModel().getColumn(2).setPreferredWidth(120);

        JScrollPane tableScroll = new JScrollPane(taskTable);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JButton addBtn = new JButton("Add Task");
        JButton editBtn = new JButton("Edit Task");
        JButton deleteBtn = new JButton("Delete Task");
        JButton completeBtn = new JButton("Mark Complete / Pending");
        JButton sortPriorityBtn = new JButton("Sort by Priority");
        JButton sortDeadlineBtn = new JButton("Sort by Deadline");

        addBtn.addActionListener(e -> addTask());
        editBtn.addActionListener(e -> editTask());
        deleteBtn.addActionListener(e -> deleteTask());
        completeBtn.addActionListener(e -> toggleComplete());
        sortPriorityBtn.addActionListener(e -> sortByPriority());
        sortDeadlineBtn.addActionListener(e -> sortByDeadline());

        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(completeBtn);
        buttonPanel.add(sortPriorityBtn);
        buttonPanel.add(sortDeadlineBtn);

        // Details panel (south)
        detailsArea = new JTextArea(8, 60);
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane detailsScroll = new JScrollPane(detailsArea);

        // Main layout
        setLayout(new BorderLayout(10, 10));
        add(buttonPanel, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);
        add(detailsScroll, BorderLayout.SOUTH);

        // Add a couple of demo tasks so the app isn't empty
        addDemoTasks();

        refreshTable();
        setVisible(true);
    }

    private void addDemoTasks() {
        tasks.add(new Task("Finish project report", "Complete the final slides and submit",
                LocalDate.now().plusDays(2), Priority.HIGH));
        tasks.add(new Task("Buy groceries", "Milk, eggs, bread",
                LocalDate.now().plusDays(1), Priority.MEDIUM));
        tasks.add(new Task("Call dentist", "Schedule checkup",
                LocalDate.now().plusDays(7), Priority.LOW));
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Task t : tasks) {
            String status = t.isCompleted() ? "Completed" : "Pending";
            tableModel.addRow(new Object[]{
                    String.valueOf(t.getId()),
                    t.getTitle(),
                    t.getDeadline(),
                    t.getPriority(),
                    status
            });
        }
    }

    private Task findTaskById(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) return t;
        }
        return null;
    }

    private void showTaskDetails() {
        int row = taskTable.getSelectedRow();
        if (row == -1) {
            detailsArea.setText("");
            return;
        }
        int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        Task t = findTaskById(id);
        if (t == null) return;

        String details = "=== TASK DETAILS ===\n\n" +
                "ID          : " + t.getId() + "\n" +
                "Title       : " + t.getTitle() + "\n" +
                "Description : " + t.getDescription() + "\n" +
                "Deadline    : " + t.getDeadline() + "\n" +
                "Priority    : " + t.getPriority() + "\n" +
                "Status      : " + (t.isCompleted() ? "Completed" : "Pending") + "\n\n" +
                "Tip: Select another task or use the buttons above.";
        detailsArea.setText(details);
    }

    private JPanel createTaskInputPanel(Task existingTask) {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField titleField = new JTextField(existingTask != null ? existingTask.getTitle() : "", 25);
        JTextField descField = new JTextField(existingTask != null ? existingTask.getDescription() : "", 25);
        JTextField deadlineField = new JTextField(
                existingTask != null ? existingTask.getDeadline().format(DateTimeFormatter.ISO_LOCAL_DATE) : "", 25);
        JComboBox<Priority> priorityBox = new JComboBox<>(Priority.values());
        if (existingTask != null) priorityBox.setSelectedItem(existingTask.getPriority());

        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Description:"));
        panel.add(descField);
        panel.add(new JLabel("Deadline (YYYY-MM-DD):"));
        panel.add(deadlineField);
        panel.add(new JLabel("Priority:"));
        panel.add(priorityBox);

        // Store the fields in client properties so we can retrieve them later
        panel.putClientProperty("titleField", titleField);
        panel.putClientProperty("descField", descField);
        panel.putClientProperty("deadlineField", deadlineField);
        panel.putClientProperty("priorityBox", priorityBox);

        return panel;
    }

    private void addTask() {
        JPanel panel = createTaskInputPanel(null);
        int result = JOptionPane.showConfirmDialog(this, panel,
                "Add New Task", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) return;

        try {
            JTextField titleField = (JTextField) panel.getClientProperty("titleField");
            JTextField descField = (JTextField) panel.getClientProperty("descField");
            JTextField deadlineField = (JTextField) panel.getClientProperty("deadlineField");
            JComboBox<Priority> priorityBox = (JComboBox<Priority>) panel.getClientProperty("priorityBox");

            String title = titleField.getText().trim();
            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDate deadline = LocalDate.parse(deadlineField.getText().trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            Priority priority = (Priority) priorityBox.getSelectedItem();

            Task newTask = new Task(title, descField.getText().trim(), deadline, priority);
            tasks.add(newTask);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Task added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this,
                    "Invalid date! Please use format YYYY-MM-DD (example: 2026-04-15)",
                    "Date Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editTask() {
        int row = taskTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a task to edit!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        Task task = findTaskById(id);
        if (task == null) return;

        JPanel panel = createTaskInputPanel(task);
        int result = JOptionPane.showConfirmDialog(this, panel,
                "Edit Task #" + id, JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) return;

        try {
            JTextField titleField = (JTextField) panel.getClientProperty("titleField");
            JTextField descField = (JTextField) panel.getClientProperty("descField");
            JTextField deadlineField = (JTextField) panel.getClientProperty("deadlineField");
            JComboBox<Priority> priorityBox = (JComboBox<Priority>) panel.getClientProperty("priorityBox");

            String title = titleField.getText().trim();
            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Title cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDate deadline = LocalDate.parse(deadlineField.getText().trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            Priority priority = (Priority) priorityBox.getSelectedItem();

            task.setTitle(title);
            task.setDescription(descField.getText().trim());
            task.setDeadline(deadline);
            task.setPriority(priority);

            refreshTable();
            showTaskDetails(); // Refresh details panel
            JOptionPane.showMessageDialog(this, "Task updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this,
                    "Invalid date! Please use format YYYY-MM-DD",
                    "Date Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteTask() {
        int row = taskTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a task to delete!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        Task task = findTaskById(id);
        if (task == null) return;

        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete task #" + id + " - \"" + task.getTitle() + "\"?\nThis action cannot be undone.",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            tasks.remove(task);
            refreshTable();
            detailsArea.setText("");
            JOptionPane.showMessageDialog(this, "Task deleted successfully!", "Deleted", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void toggleComplete() {
        int row = taskTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a task!", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        Task task = findTaskById(id);
        if (task == null) return;

        task.setCompleted(!task.isCompleted());
        refreshTable();
        showTaskDetails();
    }

    private void sortByPriority() {
        tasks.sort(Comparator.comparing(Task::getPriority)); // HIGH (0) comes first
        refreshTable();
        JOptionPane.showMessageDialog(this, "Tasks sorted by Priority (HIGH first)", "Sorted", JOptionPane.INFORMATION_MESSAGE);
    }

    private void sortByDeadline() {
        tasks.sort(Comparator.comparing(Task::getDeadline));
        refreshTable();
        JOptionPane.showMessageDialog(this, "Tasks sorted by Deadline (earliest first)", "Sorted", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        // Use Swing's thread-safe launch
        SwingUtilities.invokeLater(() -> new TaskManager());
    }
}

//import javax.swing.*;
//import javax.swing.border.*;
//import javax.swing.table.*;
//import java.awt.*;
//import java.awt.event.*;
//import java.time.*;
//import java.time.format.*;
//import java.time.temporal.ChronoUnit;
//import java.util.*;
//import java.util.List;
//import java.util.Timer;
//
////vehicle size
//
//enum VehicleSize{
//    SMALL, MEDIUM, LARGE;
//    static VehicleSize from(String type) {
//        return switch (type.toLowerCase()) {
//            case "car", "motorcycle", "tuktuk" ->SMALL;
//            case"van", "minibus" -> MEDIUM;
//            default -> LARGE;
//        };
//    }
//}
//
////vehicle
//class Vehicle {
//    final String plate;
//    final String type;
//    final VehicleSize size;
//    Vehicle(String plate, String type){
//        this.plate = plate.trim().toUpperCase();
//        this.type = type;
//        this.size = VehicleSize.from(type);
//    }
//}
//
//// ParkingSlots
//
//class ParkingSlot {
//    final String slotId;
//    final VehicleSize size;
//    final int num;
//    boolean occupied;
//    Vehicle vehicle;
//    ParkingSlot(String prefix, int n, VehicleSize sz){
//        slotId = prefix + "-" + String.format("%03d", n);
//        num= n;
//        size = sz;
//    }
//    void occupy(Vehicle v) {
//        occupied = true;
//        vehicle = v;
//    }
//    void vacate(){
//        occupied = false;
//        vehicle = null;
//    }
//}
//
//// tickets
//class Ticket {
//    private static int seq = 1000;
//    final String no, slotId, plate, location;
//    final LocalDateTime issuedAt;
//    Ticket(String slotId, String plate, String loc){
//        this.no = "TKT-" + (++seq);
//        this.slotId = slotId;
//        this.plate = plate;
//        this.location = loc;
//        this.issuedAt = LocalDateTime.now();
//    }
//}
//
////parkingSession
//class ParkingSession {
//    final Vehicle vehicle;
//    final ParkingSlot slot;
//    final Ticket ticket;
//    final String locationName;
//    final LocalDateTime entryTime;
//    LocalDateTime exitTime;
//    ParkingSession(Vehicle v, ParkingSlot s, Ticket t, String loc){
//        vehicle = v;
//        slot = s;
//        ticket = t;
//        locationName = loc;
//        entryTime = LocalDateTime.now();
//    }
//    long minutes() {
//        return  ChronoUnit.MINUTES.between(entryTime, exitTime != null ? exitTime : LocalDateTime.now());
//    }
//    boolean billable(){
//        return minutes() > 15;
//    }
//    void close(){
//        exitTime = LocalDateTime.now();
//    }
//}
//
//// billingEngine
//class BillingEngine {
//    static final int FREE_MIN = 15;
//    double rate(int occ, int tot){
//        if(tot ==0) return 50;
//        double p = (double) occ / tot * 100;
//        return p > 80 ? 100 : p > 50? 75 : 50;
//    }
//    String demand(int occ, int tot) {
//        if (tot==0) return "Low";
//        double p = (double) occ / tot * 100;
//        return  p > 80 ? "High" : p > 50? "Medium" : "Low";
//    }
//    double bill(ParkingSession s, int occ, int tot){
//        long m = s.minutes();
//        if (m<= FREE_MIN) return  0;
//        return Math.round(((m-FREE_MIN) / 60.0) * rate(occ, tot) * 100) /100.0;
//    }
//}
//
//// parking location
//class ParkingLocation {
//    final String name, prefix;
//    final List<ParkingSlot> small = new ArrayList<>();
//    final List<ParkingSlot> medium = new ArrayList<>();
//    final List<ParkingSlot> large = new ArrayList<>();
//    final Map<String, ParkingSession> sessions = new LinkedHashMap<>();
//    final BillingEngine billing = new BillingEngine();
//
//    ParkingLocation(String name, String prefix, int s, int m, int l){
//        this.name = name;
//        this.prefix = prefix;
//        for (int i = 1; i<=s; i++) small.add(new ParkingSlot(prefix+"S", i, VehicleSize.SMALL));
//        for (int i = 1; i<=m; i++) medium.add(new ParkingSlot(prefix+"M", i, VehicleSize.MEDIUM));
//        for (int i = 1; i<=l; i++) large.add(new ParkingSlot(prefix+"L", i, VehicleSize.LARGE));
//    }
//    List<ParkingSlot> slots(VehicleSize sz) {
//        return switch (sz) {
//            case SMALL -> small;
//            case MEDIUM -> medium;
//            default -> large;
//        };
//    }
//
//    //find available slot - closest slot or lowest number slot free
//    ParkingSlot findAvailableSlot(VehicleSize sz){
//        return slots(sz).stream().filter(s -> !s.occupied).min(Comparator.comparingInt(s -> s.num)).orElse(null);
//    }
//
//    Ticket parkVehicle(Vehicle v) {
//        ParkingSlot slot = findAvailableSlot(v.size);
//        if (slot == null) return  null;
//        slot.occupy(v);
//        Ticket t = new Ticket(slot.slotId, v.plate, name);
//        sessions.put(slot.slotId, new ParkingSession(v, slot, t, name));
//        return  t;
//    }
//    //release slot
//    Map.Entry<ParkingSession, Double> releaseSlot(String slotId) {
//        ParkingSession s = sessions.get(slotId);
//        if (s == null) return null;
//        s.close();
//        double charge = billing.bill(s, occupied(), total());
//        s.slot.vacate(); sessions.remove(slotId);
//        return Map.entry(s, charge);
//    }
//    int freeFor(VehicleSize sz){
//        return (int) slots(sz).stream().filter(s-> !s.occupied).count();
//    }
//    int occupied(){
//        return (int) (small.stream().filter(s->s.occupied).count()+medium.stream().filter(s->s.occupied).count()
//                +large.stream().filter(s->s.occupied).count());
//    }
//    int total(){
//        return small.size() + medium.size() + large.size();
//    }
//    int available(){
//        return  total() - occupied();
//    }
//    double rate(){
//        return billing.rate(occupied(), total());
//    }
//    String demand(){
//        return billing.demand(occupied(), total());
//    }
//}
//// parking system data
//class ParkingSystemData {
//    final List<ParkingLocation> locations = new ArrayList<>();
//    final List<String[]> log = new ArrayList<>();
//    double revenue = 0;
//
//    void add(ParkingLocation l) {
//        locations.add(l);
//    }
//
//    ParkingLocation find(String name) {
//        return locations.stream().filter(l -> l.name.equalsIgnoreCase(name.trim())).findFirst().orElse(null);
//    }
//
//    int totalSlots() {
//        return locations.stream().mapToInt(ParkingLocation::total).sum();
//    }
//
//    int totalOccupied() {
//        return locations.stream().mapToInt(ParkingLocation::occupied).sum();
//    }
//
//    int totalFree() {
//        return locations.stream().mapToInt(ParkingLocation::available).sum();
//    }
//
//    void addLog(String type, String msg) {
//        String t = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
//        log.add(0, new String[]{
//                type, msg, t});
//        if (log.size() > 40) log.remove(log.size() - 1);
//    }
//}
////main GUI
//public class ParkManagerApp extends JFrame{
//
//    private final ParkingSystemData sys;
//
//    // stat labels
//    private JLabel lblTotal, lblOccupied, lblFree, lblRevenue;
//
//    private JTextField plateFld;
//    private JComboBox<String> typeCmb, locCmb;
//    private JLabel sizeHint, slotHint;   // instance fields — assigned in buildEntryPanel()
//
//    private DefaultTableModel tableModel;
//
//    private JTextArea logArea;
//
//    ParkManagerApp(ParkingSystemData sys) {
//        super("ParkManager - Nairobi Parking");
//        this.sys = sys;
//        setDefaultCloseOperation((EXIT_ON_CLOSE));
//        setSize(950, 650);
//        setLocationRelativeTo(null);
//        getContentPane().setBackground(new Color(0xF5F7FA));
//        setLayout(new BorderLayout(8, 8));
//
//        add(buildTop(), BorderLayout.NORTH);
//        add(buildCenter(), BorderLayout.CENTER);
//        add(buildBottom(), BorderLayout.SOUTH);
//
//        refresh();
//        startClock();
//
//        new Timer().schedule(new TimerTask() {
//            @Override
//            public void run() {
//                SwingUtilities.invokeLater(ParkManagerApp.this::refreshTable);}
//
//        }, 60_000, 60_000);
//        setVisible(true);
//    }
//
//    private JPanel buildTop() {
//        JPanel bar = new JPanel(new BorderLayout(12, 0));
//        bar.setBackground(Color.WHITE);
//        bar.setBorder(new CompoundBorder(new MatteBorder(0,0,1,0, new Color(0xDDE1EA)), new EmptyBorder(10, 14, 10, 14)));
//
//
//        JLabel title = new JLabel("park manager");
//        title.setFont(new Font("SanSerif", Font.BOLD, 17));
//        bar.add(title, BorderLayout.WEST);
//
//        JPanel stats = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
//        stats.setOpaque(false);
//        lblTotal = statBox("Total", "0", new Color(0xDBEAFE), new Color(0x2563EB));
//        lblOccupied = statBox("Occupied", "0", new Color(0xFEF3C7), new Color(0xD97706));
//        lblFree = statBox("Free", "0", new Color(0xDCFCE7), new Color(0x16A34A));
//        lblRevenue = statBox("KES Rev.", "0", new Color(0xDBEAFE), new Color(0x2563EB));
//        stats.add(lblTotal.getParent());
//        stats.add(lblOccupied.getParent());
//        stats.add(lblFree.getParent());
//        stats.add(lblRevenue.getParent());
//        bar.add(stats, BorderLayout.CENTER);
//
//        JLabel clock = new JLabel("--:--");
//        clock.setFont(new Font("Monospaced", Font.PLAIN, 13));
//        clock.setForeground(new Color(0x6B7280));
//        bar.add(clock, BorderLayout.EAST);
//
//        new Timer().schedule(new TimerTask() {
//            @Override public void run() {
//                SwingUtilities.invokeLater(() ->
//                        clock.setText(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"))));
//            }
//        }, 0, 1000);
//
//        return bar;
//    }
//
//    /** Creates a small coloured stat box and returns the value label */
//    private JLabel statBox(String title, String val, Color bg, Color fg) {
//        JPanel box = new JPanel(new BorderLayout(0, 2));
//        box.setBackground(bg);
//        box.setBorder(new EmptyBorder(8, 16, 8, 16));
//
//        JLabel t = new JLabel(title, SwingConstants.CENTER);
//        t.setFont(new Font("SansSerif", Font.PLAIN, 10));
//        t.setForeground(fg);
//
//        JLabel v = new JLabel(val, SwingConstants.CENTER);
//        v.setFont(new Font("SansSerif", Font.BOLD, 22));
//        v.setForeground(fg);
//
//        box.add(t, BorderLayout.NORTH);
//        box.add(v, BorderLayout.CENTER);
//        return v;  // caller saves reference to update value later
//    }
//
//    private JSplitPane buildCenter() {
//        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
//                buildEntryPanel(), buildTablePanel());
//        split.setDividerLocation(310);
//        split.setDividerSize(6);
//        split.setBorder(new EmptyBorder(8, 8, 0, 8));
//        split.setOpaque(false);
//        return split;
//    }
//
//    private JPanel buildEntryPanel() {
//        JPanel p = new JPanel(new GridBagLayout());
//        p.setBackground(Color.WHITE);
//        p.setBorder(new CompoundBorder(
//                new LineBorder(new Color(0xDDE1EA), 1, true),
//                new EmptyBorder(16, 16, 16, 16)));
//
//        GridBagConstraints g = new GridBagConstraints();
//        g.fill = GridBagConstraints.HORIZONTAL;
//        g.insets = new Insets(4, 0, 4, 0);
//        g.gridx = 0; g.weightx = 1;
//
//        // Section heading
//        g.gridy = 0;
//        JLabel heading = new JLabel("Register Vehicle");
//        heading.setFont(new Font("SansSerif", Font.BOLD, 15));
//        p.add(heading, g);
//
//        // Number plate
//        g.gridy = 1; p.add(label("Number Plate"), g);
//        g.gridy = 2;
//        plateFld = new JTextField();
//        style(plateFld);
//        plateFld.addKeyListener(new KeyAdapter() {
//            @Override public void keyReleased(KeyEvent e) {
//                plateFld.setText(plateFld.getText().toUpperCase());
//            }
//        });
//        p.add(plateFld, g);
//
//        // Vehicle type
//        g.gridy = 3; p.add(label("Vehicle Type"), g);
//        g.gridy = 4;
//        typeCmb = new JComboBox<>(new String[]{
//                "Car","Motorcycle","Tuk-Tuk","Van","Minibus","Truck","Lorry","Bus"});
//        style(typeCmb);
//        typeCmb.addActionListener(e -> updateHints());
//        p.add(typeCmb, g);
//
//        // Detected size hint
//        g.gridy = 5;
//        sizeHint = new JLabel("Size: SMALL");
//        sizeHint.setFont(new Font("SansSerif", Font.BOLD, 11));
//        sizeHint.setForeground(new Color(0x16A34A));
//        p.add(sizeHint, g);
//
//        // Location
//        g.gridy = 6; p.add(label("Location"), g);
//        g.gridy = 7;
//        locCmb = new JComboBox<>();
//        sys.locations.forEach(l -> locCmb.addItem(l.name));
//        style(locCmb);
//        locCmb.addActionListener(e -> updateHints());
//        p.add(locCmb, g);
//
//        // ── FIX: removed "JLabel" type keyword so this assigns the instance field
//
//        // New (fixed):         slotHint = new JLabel(" ");  ← assigns the instance field
//        g.gridy = 8;
//        slotHint = new JLabel(" ");
//        slotHint.setFont(new Font("SansSerif", Font.PLAIN, 11));
//        slotHint.setForeground(new Color(0x6B7280));
//        p.add(slotHint, g);
//
//        // Register button
//        g.gridy = 9; g.insets = new Insets(10, 0, 4, 0);
//        JButton enter = greenBtn("✓  Register Entry");
//        enter.addActionListener(e -> doEntry());
//        p.add(enter, g);
//
//        // Separator
//        g.gridy = 10; g.insets = new Insets(14, 0, 8, 0);
//        JSeparator sep = new JSeparator();
//        sep.setForeground(new Color(0xDDE1EA));
//        p.add(sep, g);
//
//        // Location quick view
//        g.gridy = 11; g.insets = new Insets(2, 0, 2, 0);
//        JLabel locHead = new JLabel("Location Overview");
//        locHead.setFont(new Font("SansSerif", Font.BOLD, 12));
//        p.add(locHead, g);
//
//        for (ParkingLocation loc : sys.locations) {
//            g.gridy++;
//            JLabel row = new JLabel(buildLocLine(loc));
//            row.setFont(new Font("SansSerif", Font.PLAIN, 11));
//            row.setForeground(new Color(0x374151));
//            p.add(row, g);
//        }
//
//        // Spacer to push everything up
//        g.gridy++; g.weighty = 1;
//        p.add(Box.createVerticalGlue(), g);
//
//        return p;
//    }
//
//
//    private String buildLocLine(ParkingLocation loc) {
//        return String.format("<html><b>%s</b>  S:%d  M:%d  L:%d  | %.0f KES/hr</html>",
//                loc.name,
//                loc.freeFor(VehicleSize.SMALL),
//                loc.freeFor(VehicleSize.MEDIUM),
//                loc.freeFor(VehicleSize.LARGE),
//                loc.rate());
//    }
//
//    private void updateHints() {
//        String type = (String) typeCmb.getSelectedItem();
//        String locName = (String) locCmb.getSelectedItem();
//        if (type == null || locName == null) return;
//
//        VehicleSize sz = VehicleSize.from(type);
//        sizeHint.setText("Size: " + sz);
//        sizeHint.setForeground(sz == VehicleSize.LARGE ? new Color(0xDC2626)
//                : sz == VehicleSize.MEDIUM ? new Color(0xD97706)
//                : new Color(0x16A34A));
//
//        ParkingLocation loc = sys.find(locName);
//        if (loc == null) return;
//        int free = loc.freeFor(sz);
//        slotHint.setText(free == 0
//                ? "⚠ No " + sz + " slots free here"
//                : free + " " + sz + " slot(s) free  |  KES " + (int)loc.rate() + "/hr");
//        slotHint.setForeground(free == 0 ? new Color(0xDC2626) : new Color(0x6B7280));
//    }
//
//    private JPanel buildTablePanel() {
//        JPanel p = new JPanel(new BorderLayout(0, 6));
//        p.setOpaque(false);
//
//        JLabel heading = new JLabel("  Active Sessions");
//        heading.setFont(new Font("SansSerif", Font.BOLD, 14));
//        heading.setForeground(new Color(0x1A1D27));
//        p.add(heading, BorderLayout.NORTH);
//
//        String[] cols = {"Ticket","Plate","Type","Size","Location","Slot","Duration","Status","Action"};
//        tableModel = new DefaultTableModel(cols, 0) {
//            @Override public boolean isCellEditable(int r, int c) { return c == 8; }
//        };
//
//        JTable tbl = new JTable(tableModel) {
//            @Override public Component prepareRenderer(TableCellRenderer r, int row, int col) {
//                Component c = super.prepareRenderer(r, row, col);
//                c.setBackground(isRowSelected(row) ? new Color(0xDBEAFE)
//                        : row % 2 == 0 ? Color.WHITE : new Color(0xF9FAFC));
//                c.setForeground(new Color(0x1A1D27));
//                if (c instanceof JComponent jc) jc.setBorder(new EmptyBorder(0, 8, 0, 8));
//                return c;
//            }
//        };
//        tbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
//        tbl.setRowHeight(36);
//        tbl.setGridColor(new Color(0xDDE1EA));
//        tbl.setShowHorizontalLines(true);
//        tbl.setShowVerticalLines(false);
//        tbl.setFillsViewportHeight(true);
//        tbl.setBackground(Color.WHITE);
//
//        // Header style
//        JTableHeader hdr = tbl.getTableHeader();
//        hdr.setFont(new Font("SansSerif", Font.BOLD, 11));
//        hdr.setForeground(new Color(0x6B7280));
//        hdr.setBackground(new Color(0xF4F6FA));
//        hdr.setBorder(new MatteBorder(0, 0, 1, 0, new Color(0xDDE1EA)));
//
//        // Status column — coloured badge
//        tbl.getColumnModel().getColumn(7).setCellRenderer((t, val, sel, foc, r, c) -> {
//            JLabel lbl = new JLabel("  " + val, SwingConstants.CENTER);
//            lbl.setFont(new Font("SansSerif", Font.BOLD, 11));
//            lbl.setOpaque(true);
//            boolean billing = "Billing".equals(val);
//            lbl.setBackground(sel ? new Color(0xDBEAFE) : billing ? new Color(0xFEF3C7) : new Color(0xDCFCE7));
//            lbl.setForeground(billing ? new Color(0xD97706) : new Color(0x16A34A));
//            return lbl;
//        });
//
//        // Size column — coloured
//        tbl.getColumnModel().getColumn(3).setCellRenderer((t, val, sel, foc, r, c) -> {
//            JLabel lbl = new JLabel("  " + val);
//            lbl.setFont(new Font("SansSerif", Font.BOLD, 11));
//            lbl.setOpaque(true);
//            String v = val == null ? "" : val.toString();
//            lbl.setBackground(sel ? new Color(0xDBEAFE)
//                    : "LARGE".equals(v) ? new Color(0xFEE2E2)
//                    : "MEDIUM".equals(v) ? new Color(0xFEF3C7)
//                    : new Color(0xDCFCE7));
//            lbl.setForeground("LARGE".equals(v) ? new Color(0xDC2626)
//                    : "MEDIUM".equals(v) ? new Color(0xD97706)
//                    : new Color(0x16A34A));
//            return lbl;
//        });
//
//        // Depart button column
//        tbl.getColumnModel().getColumn(8).setCellRenderer(
//                (t, val, sel, foc, r, c) -> departBtn());
//        tbl.getColumnModel().getColumn(8).setCellEditor(new DepartEditor(tbl));
//        tbl.getColumnModel().getColumn(8).setPreferredWidth(80);
//        tbl.getColumnModel().getColumn(0).setPreferredWidth(82);
//        tbl.getColumnModel().getColumn(1).setPreferredWidth(95);
//
//        JScrollPane scroll = new JScrollPane(tbl);
//        scroll.setBorder(new LineBorder(new Color(0xDDE1EA), 1, true));
//        p.add(scroll, BorderLayout.CENTER);
//
//        JLabel hint = new JLabel("  Click  Depart  to check out a vehicle");
//        hint.setFont(new Font("SansSerif", Font.PLAIN, 11));
//        hint.setForeground(new Color(0x6B7280));
//        p.add(hint, BorderLayout.SOUTH);
//
//        return p;
//    }
//
//    private JButton departBtn() {
//        JButton btn = new JButton("Depart");
//        btn.setFont(new Font("SansSerif", Font.BOLD, 11));
//        btn.setForeground(new Color(0xDC2626));
//        btn.setBackground(new Color(0xFEE2E2));
//        btn.setFocusPainted(false);
//        btn.setBorder(new EmptyBorder(4, 10, 4, 10));
//        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
//        return btn;
//    }
//
//    private JPanel buildBottom() {
//        JPanel p = new JPanel(new BorderLayout(0, 4));
//        p.setOpaque(false);
//        p.setBorder(new EmptyBorder(4, 8, 8, 8));
//
//        JLabel head = new JLabel("Activity Log");
//        head.setFont(new Font("SansSerif", Font.BOLD, 12));
//        p.add(head, BorderLayout.NORTH);
//
//        logArea = new JTextArea(4, 0);
//        logArea.setEditable(false);
//        logArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
//        logArea.setBackground(Color.WHITE);
//        logArea.setForeground(new Color(0x374151));
//        logArea.setBorder(new EmptyBorder(6, 8, 6, 8));
//
//        JScrollPane scroll = new JScrollPane(logArea);
//        scroll.setBorder(new LineBorder(new Color(0xDDE1EA), 1, true));
//        p.add(scroll, BorderLayout.CENTER);
//        return p;
//    }
//
//    private void refresh() {
//        // Stat tiles
//        lblTotal.setText(String.valueOf(sys.totalSlots()));
//        lblOccupied.setText(String.valueOf(sys.totalOccupied()));
//        lblFree.setText(String.valueOf(sys.totalFree()));
//        lblRevenue.setText(String.format("%.0f", sys.revenue));
//
//        refreshTable();
//        refreshLog();
//        updateHints();
//    }
//
//
//    private void refreshTable() {
//        tableModel.setRowCount(0);
//        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm");
//        for (ParkingLocation loc : sys.locations) {
//            for (ParkingSession s : loc.sessions.values()) {
//                long dur = s.minutes();
//                String ds = dur < 60 ? dur + "m" : (dur/60) + "h" + (dur%60) + "m";
//                tableModel.addRow(new Object[]{
//                        s.ticket.no, s.vehicle.plate, s.vehicle.type,
//                        s.vehicle.size.toString(), s.locationName,
//                        s.slot.slotId, ds,
//                        s.billable() ? "Billing" : "Free",
//                        "DEPART::" + s.slot.slotId + "::" + loc.name
//                });
//            }
//        }
//    }
//
//    private void refreshLog() {
//        StringBuilder sb = new StringBuilder();
//        for (String[] e : sys.log) {
//            sb.append(e[2]).append("  ").append("green".equals(e[0]) ? "▶ " : "◀ ").append(e[1]).append("\n");
//        }
//        logArea.setText(sb.toString());
//        logArea.setCaretPosition(0);
//    }
//
//    private void doEntry() {
//        String plate   = plateFld.getText().trim().toUpperCase();
//        String type    = (String) typeCmb.getSelectedItem();
//        String locName = (String) locCmb.getSelectedItem();
//
//        if (plate.isEmpty()) { msg("Please enter a number plate."); return; }
//
//        ParkingLocation loc = sys.find(locName);
//        if (loc == null) { msg("Location not found."); return; }
//
//        Vehicle v = new Vehicle(plate, type);
//
//        // No slots available — show alternatives
//        if (loc.freeFor(v.size) == 0) {
//            StringBuilder alt = new StringBuilder();
//            alt.append("No ").append(v.size).append(" slots at ").append(locName).append(".\n\nAlternatives:\n");
//            boolean found = false;
//            for (ParkingLocation a : sys.locations) {
//                if (!a.name.equals(locName) && a.freeFor(v.size) > 0) {
//                    alt.append("  → ").append(a.name)
//                            .append("  (").append(a.freeFor(v.size)).append(" free, KES ")
//                            .append((int) a.rate()).append("/hr)\n");
//                    found = true;
//                }
//            }
//            if (!found) alt.append("  All locations full for this size.");
//            JOptionPane.showMessageDialog(this, alt.toString(), "No Slots Available",
//                    JOptionPane.WARNING_MESSAGE);
//            sys.addLog("red", plate + " turned away — " + locName + " full.");
//            refresh(); return;
//        }
//
//        // Park — ticket auto-issued
//        Ticket ticket = loc.parkVehicle(v);
//        if (ticket == null) { msg("Could not assign a slot."); return; }
//
//        sys.addLog("green", plate + " (" + v.size + ") → Slot " + ticket.slotId
//                + " at " + locName + "  [" + ticket.no + "]");
//
//        // Show ticket in a simple dialog
//        String ticketInfo = "Ticket No  : " + ticket.no + "\n"
//                + "Slot ID    : " + ticket.slotId + "\n"
//                + "Plate      : " + ticket.plate + "\n"
//                + "Location   : " + ticket.location + "\n"
//                + "Size       : " + v.size + "\n"
//                + "Issued     : " + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")) + "\n\n"
//                + "First 15 minutes are FREE.";
//        JOptionPane.showMessageDialog(this, ticketInfo, "🎫 Ticket Issued",
//                JOptionPane.INFORMATION_MESSAGE);
//
//        plateFld.setText("");
//        refresh();
//    }
//
//    void doDepart(String slotId, String locName) {
//        ParkingLocation loc = sys.find(locName);
//        if (loc == null) return;
//        Map.Entry<ParkingSession, Double> res = loc.releaseSlot(slotId);
//        if (res == null) return;
//
//        ParkingSession s = res.getKey();
//        double charge    = res.getValue();
//        sys.revenue += charge;
//
//        // Receipt in a simple dialog
//        long dur = s.minutes();
//        String ds = dur < 60 ? dur + " min" : (dur/60) + "h " + (dur%60) + "m";
//        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd MMM  HH:mm");
//        String receipt =
//                "=== PARKING RECEIPT ===\n" +
//                        "Ticket     : " + s.ticket.no + "\n" +
//                        "Plate      : " + s.vehicle.plate + "\n" +
//                        "Type       : " + s.vehicle.type + "\n" +
//                        "Size       : " + s.vehicle.size + "\n" +
//                        "Slot       : " + s.slot.slotId + "\n" +
//                        "Location   : " + s.locationName + "\n" +
//                        "Entry      : " + s.entryTime.format(fmt) + "\n" +
//                        "Exit       : " + s.exitTime.format(fmt) + "\n" +
//                        "Duration   : " + ds + "\n" +
//                        "Free Period: 15 minutes\n" +
//                        "Chargeable : " + (dur > 15 ? (dur-15) + " min" : "None") + "\n" +
//                        "─────────────────────\n" +
//                        "AMOUNT DUE : KES " + (charge == 0 ? "0.00  [ FREE ]" : String.format("%.2f", charge));
//
//        JOptionPane.showMessageDialog(this, receipt, "🧾 Receipt — " + s.vehicle.plate,
//                JOptionPane.INFORMATION_MESSAGE);
//
//        sys.addLog("red", s.vehicle.plate + " departed from " + locName
//                + ". Charged: KES " + String.format("%.2f", charge));
//        refresh();
//    }
//
//    private void msg(String m) {
//        JOptionPane.showMessageDialog(this, m, "Notice", JOptionPane.WARNING_MESSAGE);
//    }
//
//    private JLabel label(String text) {
//        JLabel l = new JLabel(text);
//        l.setFont(new Font("SansSerif", Font.BOLD, 11));
//        l.setForeground(new Color(0x6B7280));
//        return l;
//    }
//
//    private void style(JTextField f) {
//        f.setFont(new Font("SansSerif", Font.PLAIN, 13));
//        f.setBorder(BorderFactory.createCompoundBorder(
//                new LineBorder(new Color(0xDDE1EA), 1, true),
//                new EmptyBorder(7, 10, 7, 10)));
//    }
//
//    private void style(JComboBox<String> c) {
//        c.setFont(new Font("SansSerif", Font.PLAIN, 13));
//        c.setBackground(Color.WHITE);
//        c.setBorder(new LineBorder(new Color(0xDDE1EA), 1, true));
//    }
//
//    private JButton greenBtn(String text) {
//        JButton btn = new JButton(text);
//        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
//        btn.setForeground(Color.WHITE);
//        btn.setBackground(new Color(0x16A34A));
//        btn.setFocusPainted(false);
//        btn.setBorderPainted(false);
//        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
//        btn.setPreferredSize(new Dimension(0, 42));
//        return btn;
//    }
//
//    private void startClock() {}
//
//    class DepartEditor extends DefaultCellEditor {
//        private String cellVal;
//        DepartEditor(JTable t) {
//            super(new JCheckBox());
//            JButton btn = departBtn();
//            btn.addActionListener(e -> {
//                fireEditingStopped();
//                if (cellVal != null && cellVal.startsWith("DEPART::")) {
//                    String[] p = cellVal.split("::");
//                    if (p.length == 3) doDepart(p[1], p[2]);
//                }
//            });
//            editorComponent = btn;
//        }
//        @Override public Component getTableCellEditorComponent(
//                JTable t, Object v, boolean s, int r, int c) {
//            cellVal = v == null ? "" : v.toString();
//            return editorComponent;
//        }
//        @Override public Object getCellEditorValue() { return cellVal; }
//    }
//
//    public static void main(String[] args) {
//        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
//        catch (Exception ignored) {}
//
//        ParkingSystemData sys = new ParkingSystemData();
//        // name, prefix, smallSlots, mediumSlots, largeSlots
//        sys.add(new ParkingLocation("Garden City", "GC",  60, 30, 10));
//        sys.add(new ParkingLocation("TRM",         "TRM", 48, 24,  8));
//        sys.add(new ParkingLocation("Two Rivers",  "TR",  72, 36, 12));
//
//        SwingUtilities.invokeLater(() -> new ParkManagerApp(sys));
//    }
//
//}

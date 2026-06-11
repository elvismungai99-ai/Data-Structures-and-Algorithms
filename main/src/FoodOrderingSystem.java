//import javax.swing.*;
//import javax.swing.border.*;
//import javax.swing.table.*;
//import java.awt.*;
//import java.awt.event.*;
//import java.util.ArrayList;
//import java.util.List;
//
//
//// STEP 1: DATA MODELS
//
//
//class Product {
//    private String id;
//    private String name;
//    private String description;
//    private double price;
//    private String category;
//
//    public Product(String id, String name, String description, double price, String category) {
//        this.id = id;
//        this.name = name;
//        this.description = description;
//        this.price = price;
//        this.category = category;
//    }
//
//    public String getId()          { return id; }
//    public String getName()        { return name; }
//    public String getDescription() { return description; }
//    public double getPrice()       { return price; }
//    public String getCategory()    { return category; }
//
//    @Override
//    public String toString() {
//        return name + " ($" + String.format("%.2f", price) + ")";
//    }
//}
//
//class User {
//    private String userId;
//    private String name;
//    private String address;
//
//    public User(String userId, String name, String address) {
//        this.userId = userId;
//        this.name = name;
//        this.address = address;
//    }
//
//    public String getUserId()  { return userId; }
//    public String getName()    { return name; }
//    public String getAddress() { return address; }
//}
//
//class OrderItem {
//    private Product product;
//    private int quantity;
//    private String customizationNote;
//
//    public OrderItem(Product product, int quantity, String customizationNote) {
//        this.product = product;
//        this.quantity = quantity;
//        this.customizationNote = customizationNote;
//    }
//
//    public Product getProduct()            { return product; }
//    public int getQuantity()               { return quantity; }
//    public String getCustomizationNote()   { return customizationNote; }
//    public void setQuantity(int qty)       { this.quantity = qty; }
//    public void setCustomizationNote(String note) { this.customizationNote = note; }
//    public double getSubtotal()            { return product.getPrice() * quantity; }
//}
//
//class Order {
//    private User user;
//    private List<OrderItem> items;
//    private double totalAmount;
//
//    public Order(User user, List<OrderItem> items) {
//        this.user = user;
//        this.items = new ArrayList<>(items);
//        this.totalAmount = calculateTotal();
//    }
//
//    public double calculateTotal() {
//        double sum = 0;
//        for (OrderItem item : items) {
//            sum += item.getProduct().getPrice() * item.getQuantity();
//        }
//        this.totalAmount = sum;
//        return totalAmount;
//    }
//
//    public User getUser() {
//        return user;
//    }
//    public List<OrderItem> getItems() {
//        return items;
//    }
//    public double getTotalAmount() {
//        return totalAmount;
//    }
//}
//
//
//// STEP 2–4: MAIN APPLICATION WITH GUI
//
//public class FoodOrderingSystem extends JFrame {
//
//    // --- Colors & Fonts ---
//    private static final Color BG_DARK      = new Color(230, 240, 255);
//    private static final Color BG_PANEL     = new Color(210, 228, 252);
//    private static final Color BG_CARD      = new Color(190, 215, 248);
//    private static final Color ACCENT       = new Color(10, 70, 180);
//    private static final Color ACCENT_SOFT  = new Color(10, 70, 180, 40);
//    private static final Color TEXT_PRIMARY = new Color(5, 20, 60);
//    private static final Color TEXT_MUTED   = new Color(60, 90, 140);
//    private static final Color BORDER_COLOR = new Color(150, 190, 230);
//    private static final Color SUCCESS      = new Color(20, 140, 100);
//    private static final Color DANGER       = new Color(180, 40, 40);
//
//    private static final Font FONT_TITLE  = new Font("Times New Roman", Font.BOLD, 24);
//    private static final Font FONT_LABEL  = new Font("Times New Roman", Font.BOLD, 13);
//    private static final Font FONT_BODY   = new Font("Times New Roman", Font.PLAIN, 12);
//    private static final Font FONT_SMALL  = new Font("Times New Roman", Font.PLAIN, 11);
//    private static final Font FONT_BUTTON = new Font("Times New Roman", Font.BOLD, 13);
//
//    // --- Data ---
//    private List<Product> menu = new ArrayList<>();
//    private List<OrderItem> currentCart = new ArrayList<>();
//
//    // --- UI Components ---
//    private JTextField tfUserId, tfUserName, tfAddress;
//    private JTable menuTable, cartTable;
//    private DefaultTableModel menuModel, cartModel;
//    private JLabel lblTotal;
//
//    public FoodOrderingSystem() {
//        initMenu();
//        buildUI();
//        setTitle("FOOD  |  Order System");
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        setSize(1050, 720);
//        setMinimumSize(new Dimension(900, 600));
//        setLocationRelativeTo(null);
//        getContentPane().setBackground(BG_DARK);
//        setVisible(true);
//    }
//
//
//    // INITIALIZE MENU
//
//    private void initMenu() {
//        menu.add(new Product("P001", "Classic Burger",    "Beef patty, lettuce, tomato, cheddar",       8.99,  "Burgers"));
//        menu.add(new Product("P002", "Double Smash",      "Double beef, caramelized onions, pickles",   12.49, "Burgers"));
//        menu.add(new Product("P003", "Veggie Burger",     "Black bean patty, avocado, sprouts",         9.49,  "Burgers"));
//        menu.add(new Product("P004", "Margherita Pizza",  "San Marzano tomato, fresh mozzarella, basil",11.99, "Pizza"));
//        menu.add(new Product("P005", "Pepperoni Blaze",   "Spicy pepperoni, jalapeños, mozzarella",     13.49, "Pizza"));
//        menu.add(new Product("P006", "BBQ Chicken Pizza", "Smoked chicken, red onion, BBQ sauce",       13.99, "Pizza"));
//        menu.add(new Product("P007", "Truffle Fries",     "Hand-cut fries with truffle oil & parmesan", 5.99,  "Sides"));
//        menu.add(new Product("P008", "Onion Rings",       "Beer-battered crispy rings",                 4.99,  "Sides"));
//        menu.add(new Product("P009", "Craft Soda",        "House-made sodas, rotating flavors",         2.99,  "Drinks"));
//        menu.add(new Product("P010", "Fresh Lemonade",    "Freshly squeezed, hint of mint",             3.49,  "Drinks"));
//        menu.add(new Product("P011", "Cold Brew Coffee",  "18-hour steeped, served over ice",           4.49,  "Drinks"));
//        menu.add(new Product("P012", "Chocolate Lava",    "Warm chocolate cake, vanilla ice cream",     6.99,  "Desserts"));
//    }
//
//
//    // BUILD THE MAIN UI
//
//    private void buildUI() {
//        setLayout(new BorderLayout(0, 0));
//
//        // --- Header ---
//        add(buildHeader(), BorderLayout.NORTH);
//
//        // --- Center Split ---
//        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
//                buildLeftPanel(), buildRightPanel());
//        splitPane.setDividerLocation(520);
//        splitPane.setDividerSize(4);
//        splitPane.setBorder(null);
//        splitPane.setBackground(BG_DARK);
//        add(splitPane, BorderLayout.CENTER);
//
//        // --- Footer ---
//        add(buildFooter(), BorderLayout.SOUTH);
//    }
//
//    private JPanel buildHeader() {
//        JPanel header = new JPanel(new BorderLayout());
//        header.setBackground(BG_PANEL);
//        header.setBorder(new MatteBorder(0, 0, 1, 0, BORDER_COLOR));
//        header.setPreferredSize(new Dimension(0, 60));
//
//        JLabel title = new JLabel("  ◈  FOOD  ORDER SYSTEM", SwingConstants.LEFT);
//        title.setFont(FONT_TITLE);
//        title.setForeground(ACCENT);
//        title.setBorder(new EmptyBorder(0, 20, 0, 0));
//
//        JLabel sub = new JLabel("Fast. Fresh. Yours.  ", SwingConstants.RIGHT);
//        sub.setFont(FONT_SMALL);
//        sub.setForeground(TEXT_MUTED);
//
//        header.add(title, BorderLayout.WEST);
//        header.add(sub, BorderLayout.EAST);
//        return header;
//    }
//
//
//    // LEFT PANEL: User Info + Menu
//
//    private JPanel buildLeftPanel() {
//        JPanel panel = new JPanel(new BorderLayout(0, 12));
//        panel.setBackground(BG_DARK);
//        panel.setBorder(new EmptyBorder(14, 14, 14, 7));
//
//        // SECTION A: User Input
//        panel.add(buildUserInfoSection(), BorderLayout.NORTH);
//
//        // SECTION B: Menu Table
//        panel.add(buildMenuSection(), BorderLayout.CENTER);
//
//        return panel;
//    }
//
//    private JPanel buildUserInfoSection() {
//        JPanel card = new JPanel(new GridBagLayout());
//        card.setBackground(BG_CARD);
//        card.setBorder(new CompoundBorder(
//                new LineBorder(BORDER_COLOR, 1),
//                new EmptyBorder(12, 14, 12, 14)));
//
//        GridBagConstraints gc = new GridBagConstraints();
//        gc.insets = new Insets(4, 4, 4, 4);
//        gc.fill = GridBagConstraints.HORIZONTAL;
//
//        JLabel sectionTitle = new JLabel("CUSTOMER DETAILS");
//        sectionTitle.setFont(new Font("Georgia", Font.BOLD, 11));
//        sectionTitle.setForeground(ACCENT);
//        gc.gridx = 0; gc.gridy = 0; gc.gridwidth = 4;
//        card.add(sectionTitle, gc);
//
//        gc.gridwidth = 1;
//        gc.weightx = 0;
//
//        // Row 1
//        gc.gridy = 1; gc.gridx = 0;
//        card.add(makeLabel("USER ID"), gc);
//        gc.gridx = 1; gc.weightx = 0.3;
//        tfUserId = makeField("e.g. U-001");
//        card.add(tfUserId, gc);
//
//        gc.gridx = 2; gc.weightx = 0;
//        card.add(makeLabel("NAME"), gc);
//        gc.gridx = 3; gc.weightx = 0.7;
//        tfUserName = makeField("Full name");
//        card.add(tfUserName, gc);
//
//        // Row 2
//        gc.gridy = 2; gc.gridx = 0; gc.weightx = 0;
//        card.add(makeLabel("ADDRESS"), gc);
//        gc.gridx = 1; gc.gridwidth = 3; gc.weightx = 1;
//        tfAddress = makeField("Delivery address");
//        card.add(tfAddress, gc);
//
//        return card;
//    }
//
//    private JPanel buildMenuSection() {
//        JPanel panel = new JPanel(new BorderLayout(0, 8));
//        panel.setBackground(BG_DARK);
//
//        JLabel title = new JLabel("MENU");
//        title.setFont(new Font("Georgia", Font.BOLD, 11));
//        title.setForeground(ACCENT);
//        title.setBorder(new EmptyBorder(0, 2, 0, 0));
//        panel.add(title, BorderLayout.NORTH);
//
//        String[] cols = {"ID", "Name", "Category", "Description", "Price"};
//        menuModel = new DefaultTableModel(cols, 0) {
//            public boolean isCellEditable(int r, int c) { return false; }
//        };
//
//        for (Product p : menu) {
//            menuModel.addRow(new Object[]{
//                    p.getId(), p.getName(), p.getCategory(),
//                    p.getDescription(), String.format("$%.2f", p.getPrice())
//            });
//        }
//
//        menuTable = new JTable(menuModel);
//        styleTable(menuTable);
//        menuTable.getColumnModel().getColumn(0).setPreferredWidth(50);
//        menuTable.getColumnModel().getColumn(1).setPreferredWidth(130);
//        menuTable.getColumnModel().getColumn(2).setPreferredWidth(75);
//        menuTable.getColumnModel().getColumn(3).setPreferredWidth(200);
//        menuTable.getColumnModel().getColumn(4).setPreferredWidth(55);
//
//        JScrollPane scroll = styledScroll(menuTable);
//        panel.add(scroll, BorderLayout.CENTER);
//        return panel;
//    }
//
//
//    // RIGHT PANEL: Cart + Buttons
//    private JPanel buildRightPanel() {
//        JPanel panel = new JPanel(new BorderLayout(0, 12));
//        panel.setBackground(BG_DARK);
//        panel.setBorder(new EmptyBorder(14, 7, 14, 14));
//
//        panel.add(buildCartSection(), BorderLayout.CENTER);
//        panel.add(buildActionSection(), BorderLayout.SOUTH);
//        return panel;
//    }
//
//    private JPanel buildCartSection() {
//        JPanel panel = new JPanel(new BorderLayout(0, 8));
//        panel.setBackground(BG_DARK);
//
//        JLabel title = new JLabel("CURRENT CART");
//        title.setFont(new Font("Georgia", Font.BOLD, 11));
//        title.setForeground(ACCENT);
//        title.setBorder(new EmptyBorder(0, 2, 0, 0));
//        panel.add(title, BorderLayout.NORTH);
//
//        String[] cols = {"Product", "Qty", "Note", "Subtotal"};
//        cartModel = new DefaultTableModel(cols, 0) {
//            public boolean isCellEditable(int r, int c) { return false; }
//        };
//        cartTable = new JTable(cartModel);
//        styleTable(cartTable);
//        cartTable.getColumnModel().getColumn(0).setPreferredWidth(120);
//        cartTable.getColumnModel().getColumn(1).setPreferredWidth(35);
//        cartTable.getColumnModel().getColumn(2).setPreferredWidth(140);
//        cartTable.getColumnModel().getColumn(3).setPreferredWidth(70);
//
//        panel.add(styledScroll(cartTable), BorderLayout.CENTER);
//        return panel;
//    }
//
//    // SECTION C: Action Buttons
//    private JPanel buildActionSection() {
//        JPanel wrapper = new JPanel(new BorderLayout(0, 8));
//        wrapper.setBackground(BG_DARK);
//
//        // Total bar
//        JPanel totalBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
//        totalBar.setBackground(BG_CARD);
//        totalBar.setBorder(new CompoundBorder(
//                new LineBorder(BORDER_COLOR, 1), new EmptyBorder(6, 12, 6, 12)));
//        JLabel lbl = new JLabel("ORDER TOTAL: ");
//        lbl.setFont(FONT_LABEL);
//        lbl.setForeground(TEXT_MUTED);
//        lblTotal = new JLabel("$0.00");
//        lblTotal.setFont(new Font("Georgia", Font.BOLD, 18));
//        lblTotal.setForeground(ACCENT);
//        totalBar.add(lbl);
//        totalBar.add(lblTotal);
//
//        // Buttons
//        JPanel btnPanel = new JPanel(new GridLayout(1, 3, 8, 0));
//        btnPanel.setBackground(BG_DARK);
//
//        JButton btnAdd      = makeButton("＋  ADD TO CART",  ACCENT,   BG_DARK);
//        JButton btnModify   = makeButton("✎  MODIFY ITEM",   new Color(100, 180, 240), BG_DARK);
//        JButton btnCheckout = makeButton("✔  CHECKOUT",      SUCCESS,  BG_DARK);
//
//        btnAdd.addActionListener(e -> onAddToCart());
//        btnModify.addActionListener(e -> onModifyItem());
//        btnCheckout.addActionListener(e -> onCheckout());
//
//        btnPanel.add(btnAdd);
//        btnPanel.add(btnModify);
//        btnPanel.add(btnCheckout);
//
//        wrapper.add(totalBar, BorderLayout.NORTH);
//        wrapper.add(btnPanel, BorderLayout.SOUTH);
//        return wrapper;
//    }
//
//    private JPanel buildFooter() {
//        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
//        footer.setBackground(BG_PANEL);
//        footer.setBorder(new MatteBorder(1, 0, 0, 0, BORDER_COLOR));
//        JLabel lbl = new JLabel("Select a menu item and click ADD TO CART to begin your order.");
//        lbl.setFont(FONT_SMALL);
//        lbl.setForeground(TEXT_MUTED);
//        footer.add(lbl);
//        return footer;
//    }
//
//    // EVENT HANDLERS
//
//    // IF "Add to Cart" Button Clicked
//    private void onAddToCart() {
//        int row = menuTable.getSelectedRow();
//        if (row == -1) {
//            showError("Please select a menu item first.");
//            return;
//        }
//        Product selected = menu.get(row);
//
//        // Prompt for Quantity
//        String qtyStr = JOptionPane.showInputDialog(this,
//                "Enter quantity for: " + selected.getName(),
//                "1");
//        if (qtyStr == null) return;
//        int qty;
//        try {
//            qty = Integer.parseInt(qtyStr.trim());
//            if (qty <= 0) throw new NumberFormatException();
//        } catch (NumberFormatException e) {
//            showError("Please enter a valid quantity (>0).");
//            return;
//        }
//
//        // Prompt for Customization
//        String note = JOptionPane.showInputDialog(this,
//                "Any customization? (e.g. No onions, Extra ice)\nLeave blank for none:",
//                "");
//        if (note == null) return;
//        note = note.trim().isEmpty() ? "—" : note.trim();
//
//        // Add to cart
//        OrderItem item = new OrderItem(selected, qty, note);
//        currentCart.add(item);
//        refreshCart();
//    }
//
//    // IF "Modify Item" Button Clicked
//    private void onModifyItem() {
//        int row = cartTable.getSelectedRow();
//        if (row == -1) {
//            showError("Please select an item in the cart to modify.");
//            return;
//        }
//        OrderItem item = currentCart.get(row);
//
//        // Prompt for new quantity
//        String qtyStr = JOptionPane.showInputDialog(this,
//                "Modify quantity for: " + item.getProduct().getName() + "\n(Enter 0 to remove)",
//                String.valueOf(item.getQuantity()));
//        if (qtyStr == null) return;
//        int newQty;
//        try {
//            newQty = Integer.parseInt(qtyStr.trim());
//            if (newQty < 0) throw new NumberFormatException();
//        } catch (NumberFormatException e) {
//            showError("Please enter a valid quantity (0 to remove).");
//            return;
//        }
//
//        if (newQty == 0) {
//            currentCart.remove(row);
//        } else {
//            item.setQuantity(newQty);
//
//            // Prompt for updated customization
//            String note = JOptionPane.showInputDialog(this,
//                    "Update customization note:",
//                    item.getCustomizationNote().equals("—") ? "" : item.getCustomizationNote());
//            if (note != null) {
//                item.setCustomizationNote(note.trim().isEmpty() ? "—" : note.trim());
//            }
//        }
//        refreshCart();
//    }
//
//    // IF "Checkout" Button Clicked
//    private void onCheckout() {
//        String userId  = tfUserId.getText().trim();
//        String name    = tfUserName.getText().trim();
//        String address = tfAddress.getText().trim();
//
//        if (userId.isEmpty() || name.isEmpty() || address.isEmpty()) {
//            showError("Please fill in all customer details (ID, Name, Address).");
//            return;
//        }
//        if (currentCart.isEmpty()) {
//            showError("Your cart is empty. Please add items before checking out.");
//            return;
//        }
//
//        User finalUser   = new User(userId, name, address);
//        Order finalOrder = new Order(finalUser, currentCart);
//
//        showReceipt(finalOrder);
//
//        // Clear cart and reset
//        currentCart.clear();
//        tfUserId.setText("");
//        tfUserName.setText("");
//        tfAddress.setText("");
//        refreshCart();
//    }
//
//    // RECEIPT WINDOW
//    private void showReceipt(Order order) {
//        JDialog receipt = new JDialog(this, "Order Receipt", true);
//        receipt.setSize(500, 520);
//        receipt.setLocationRelativeTo(this);
//        receipt.getContentPane().setBackground(BG_PANEL);
//        receipt.setLayout(new BorderLayout());
//
//        // Header
//        JLabel hdr = new JLabel("  ◈  ORDER CONFIRMED", SwingConstants.LEFT);
//        hdr.setFont(FONT_TITLE);
//        hdr.setForeground(SUCCESS);
//        hdr.setOpaque(true);
//        hdr.setBackground(BG_DARK);
//        hdr.setBorder(new EmptyBorder(16, 20, 16, 20));
//        receipt.add(hdr, BorderLayout.NORTH);
//
//        // Body
//        JTextArea body = new JTextArea();
//        body.setFont(FONT_BODY);
//        body.setBackground(BG_PANEL);
//        body.setForeground(TEXT_PRIMARY);
//        body.setEditable(false);
//        body.setBorder(new EmptyBorder(14, 20, 14, 20));
//        body.setLineWrap(true);
//        body.setWrapStyleWord(true);
//
//        StringBuilder sb = new StringBuilder();
//        sb.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
//        sb.append("  CUSTOMER: ").append(order.getUser().getName()).append("\n");
//        sb.append("  USER ID : ").append(order.getUser().getUserId()).append("\n");
//        sb.append("  ADDRESS : ").append(order.getUser().getAddress()).append("\n");
//        sb.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
//        sb.append("  ITEMS ORDERED:\n\n");
//
//        for (OrderItem item : order.getItems()) {
//            sb.append(String.format("  [%dx] %-22s  $%.2f%n",
//                    item.getQuantity(),
//                    item.getProduct().getName(),
//                    item.getSubtotal()));
//            if (!item.getCustomizationNote().equals("—")) {
//                sb.append("       Note: ").append(item.getCustomizationNote()).append("\n");
//            }
//            sb.append("\n");
//        }
//
//        sb.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
//        sb.append(String.format("  FINAL TOTAL:  $%.2f%n", order.getTotalAmount()));
//        sb.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
//        sb.append("\n  Thank you for your order!\n");
//
//        body.setText(sb.toString());
//        receipt.add(new JScrollPane(body), BorderLayout.CENTER);
//
//        // Close button
//        JButton close = makeButton("  CLOSE RECEIPT  ", ACCENT, BG_DARK);
//        close.addActionListener(e -> receipt.dispose());
//        JPanel btnBar = new JPanel(new FlowLayout(FlowLayout.CENTER));
//        btnBar.setBackground(BG_DARK);
//        btnBar.setBorder(new EmptyBorder(10, 0, 14, 0));
//        btnBar.add(close);
//        receipt.add(btnBar, BorderLayout.SOUTH);
//
//        receipt.setVisible(true);
//    }
//
//    // HELPERS
//    private void refreshCart() {
//        cartModel.setRowCount(0);
//        double total = 0;
//        for (OrderItem item : currentCart) {
//            cartModel.addRow(new Object[]{
//                    item.getProduct().getName(),
//                    item.getQuantity(),
//                    item.getCustomizationNote(),
//                    String.format("$%.2f", item.getSubtotal())
//            });
//            total += item.getSubtotal();
//        }
//        lblTotal.setText(String.format("$%.2f", total));
//    }
//
//    private void showError(String msg) {
//        JOptionPane.showMessageDialog(this, msg, "Notice", JOptionPane.WARNING_MESSAGE);
//    }
//
//    private JLabel makeLabel(String text) {
//        JLabel lbl = new JLabel(text + " ");
//        lbl.setFont(FONT_SMALL);
//        lbl.setForeground(TEXT_MUTED);
//        return lbl;
//    }
//
//    private JTextField makeField(String placeholder) {
//        JTextField tf = new JTextField(12);
//        tf.setFont(FONT_BODY);
//        tf.setBackground(Color.WHITE);
//        tf.setForeground(TEXT_PRIMARY);
//        tf.setCaretColor(ACCENT);
//        tf.setBorder(new CompoundBorder(
//                new LineBorder(BORDER_COLOR, 1),
//                new EmptyBorder(5, 8, 5, 8)));
//        tf.putClientProperty("JTextField.placeholderText", placeholder);
//        return tf;
//    }
//
//    private JButton makeButton(String text, Color fg, Color bg) {
//        JButton btn = new JButton(text) {
//            @Override protected void paintComponent(Graphics g) {
//                Graphics2D g2 = (Graphics2D) g.create();
//                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//                if (getModel().isPressed()) {
//                    g2.setColor(fg.darker());
//                } else if (getModel().isRollover()) {
//                    g2.setColor(new Color(fg.getRed(), fg.getGreen(), fg.getBlue(), 30));
//                } else {
//                    g2.setColor(bg);
//                }
//                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
//                g2.setColor(fg);
//                g2.setStroke(new BasicStroke(1.5f));
//                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 6, 6);
//                g2.dispose();
//                super.paintComponent(g);
//            }
//        };
//        btn.setFont(FONT_BUTTON);
//        btn.setForeground(fg);
//        btn.setBackground(bg);
//        btn.setFocusPainted(false);
//        btn.setBorderPainted(false);
//        btn.setContentAreaFilled(false);
//        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
//        btn.setPreferredSize(new Dimension(0, 42));
//        return btn;
//    }
//
//    private void styleTable(JTable table) {
//        table.setBackground(BG_CARD);
//        table.setForeground(TEXT_PRIMARY);
//        table.setFont(FONT_SMALL);
//        table.setRowHeight(26);
//        table.setShowGrid(false);
//        table.setIntercellSpacing(new Dimension(0, 1));
//        table.setSelectionBackground(ACCENT_SOFT);
//        table.setSelectionForeground(TEXT_PRIMARY);
//        table.setGridColor(BORDER_COLOR);
//
//        JTableHeader header = table.getTableHeader();
//        header.setBackground(BG_PANEL);
//        header.setForeground(ACCENT);
//        header.setFont(new Font("Georgia", Font.BOLD, 11));
//        header.setBorder(new MatteBorder(0, 0, 1, 0, BORDER_COLOR));
//        header.setReorderingAllowed(false);
//    }
//
//    private JScrollPane styledScroll(JComponent comp) {
//        JScrollPane sp = new JScrollPane(comp);
//        sp.setBackground(BG_CARD);
//        sp.getViewport().setBackground(BG_CARD);
//        sp.setBorder(new LineBorder(BORDER_COLOR, 1));
//        sp.getVerticalScrollBar().setBackground(BG_PANEL);
//        return sp;
//    }
//
//
//    // MAIN ENTRY POINT
//
//    public static void main(String[] args) {
//        try {
//            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
//        } catch (Exception ignored) {}
//
//        SwingUtilities.invokeLater(FoodOrderingSystem::new);
//    }
//}

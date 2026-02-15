package com.lostfound.ui;

import com.lostfound.models.LostItem;
import com.lostfound.storage.FileHelper;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class LostItemsListUI extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private JTextField searchField;
    private JComboBox<String> categoryFilter;
    private JLabel countLabel;

    private List<LostItem> allItems = new ArrayList<>();

    private static final Color GOLD = new Color(234, 179, 8);
    private static final Color GOLD_LIGHT = new Color(234, 179, 8, 55);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color TEXT = new Color(40, 40, 40);
    private static final Color BORDER = new Color(210, 210, 210);

    public LostItemsListUI() {
        setLayout(new BorderLayout());
        setOpaque(false);

        add(buildRoot(), BorderLayout.CENTER);

        loadData();
    }

    // ----------------------------------------------------------
    // ROOT WITH GRADIENT BACKGROUND
    // ----------------------------------------------------------
    private JComponent buildRoot() {

        JPanel root = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();

                int w = getWidth();
                int h = getHeight();

                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(15, 23, 42),
                        w, h, new Color(6, 12, 24));

                g2.setPaint(gp);
                g2.fillRect(0, 0, w, h);

                g2.dispose();
            }
        };

        root.setOpaque(false);
        root.setBorder(new EmptyBorder(16, 16, 16, 16));

        root.add(buildHeader(), BorderLayout.NORTH);

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.add(buildCard(), BorderLayout.CENTER);

        root.add(wrap, BorderLayout.CENTER);
        return root;
    }

    // ----------------------------------------------------------
    // HEADER TITLE + SUBTITLE
    // ----------------------------------------------------------
    private JComponent buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("Lost Items");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));

        JLabel sub = new JLabel("View and filter all reported lost items");
        sub.setForeground(new Color(180, 200, 230));
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.add(title);
        left.add(Box.createVerticalStrut(4));
        left.add(sub);

        header.add(left, BorderLayout.WEST);
        return header;
    }

    // ----------------------------------------------------------
    // WHITE PREMIUM CARD (LIKE FORM UI)
    // ----------------------------------------------------------
    private JComponent buildCard() {

        JPanel card = new JPanel(new BorderLayout()) {

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int arc = 28;
                int w = getWidth();
                int h = getHeight();

                // gold glow
                g2.setColor(GOLD_LIGHT);
                g2.fillRoundRect(-4, -4, w + 8, h + 8, arc + 8, arc + 8);

                // card background
                g2.setColor(CARD_BG);
                g2.fillRoundRect(0, 0, w, h, arc, arc);

                // gold border
                g2.setStroke(new BasicStroke(2f));
                g2.setColor(GOLD);
                g2.drawRoundRect(1, 1, w - 2, h - 2, arc, arc);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        card.setOpaque(false);
        card.setBorder(new EmptyBorder(26, 28, 26, 28));

        card.add(buildControls(), BorderLayout.NORTH);
        card.add(buildTableSection(), BorderLayout.CENTER);
        card.add(buildBottom(), BorderLayout.SOUTH);

        return card;
    }

    // ----------------------------------------------------------
    // SEARCH + CATEGORY FILTER (WHITE THEME)
    // ----------------------------------------------------------
    private JComponent buildControls() {

        JPanel controls = new JPanel(new BorderLayout(20, 10));
        controls.setOpaque(false);

        // SEARCH
        JPanel s = new JPanel(new BorderLayout());
        s.setOpaque(false);

        JLabel sLbl = new JLabel("Search");
        sLbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sLbl.setForeground(TEXT);

        searchField = new JTextField();
        styleField(searchField);
        searchField.getDocument().addDocumentListener(new SimpleDocumentListener(this::refreshTable));

        s.add(sLbl, BorderLayout.NORTH);
        s.add(searchField, BorderLayout.CENTER);

        // CATEGORY
        JPanel c = new JPanel(new BorderLayout());
        c.setOpaque(false);

        JLabel cLbl = new JLabel("Category");
        cLbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cLbl.setForeground(TEXT);

        categoryFilter = new JComboBox<>(new String[] {
                "All", "Electronics", "Documents", "Accessories",
                "Clothing", "Bags", "Other"
        });
        styleCombo(categoryFilter);

        categoryFilter.addActionListener(e -> refreshTable());

        c.add(cLbl, BorderLayout.NORTH);
        c.add(categoryFilter, BorderLayout.CENTER);

        controls.add(s, BorderLayout.CENTER);
        controls.add(c, BorderLayout.EAST);

        return controls;
    }

    // ----------------------------------------------------------
    // TABLE (PREMIUM GOLD HEADER + WHITE ROWS)
    // ----------------------------------------------------------
    private JComponent buildTableSection() {

        // MODEL
        model = new DefaultTableModel(
                new Object[] { "ID", "Item", "Category", "Lost On", "Location", "Owner", "Contact" }, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(250, 240, 200));

        // HEADER STYLE GOLD
        JTableHeader header = table.getTableHeader();
        header.setBackground(GOLD);
        header.setForeground(Color.BLACK);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setReorderingAllowed(false);

        // ALTERNATING ROWS
        table.setDefaultRenderer(Object.class, new TableCellRenderer() {

            private final DefaultTableCellRenderer base = new DefaultTableCellRenderer();

            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object val, boolean sel, boolean foc, int row,
                    int col) {

                Component c = base.getTableCellRendererComponent(tbl, val, sel, foc, row, col);

                if (!sel) {
                    c.setBackground(row % 2 == 0 ? new Color(255, 255, 255)
                            : new Color(245, 245, 245));
                }

                c.setForeground(TEXT);
                return c;
            }
        });

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createEmptyBorder());
        sp.getViewport().setBackground(Color.WHITE);

        return sp;
    }

    // ----------------------------------------------------------
    // BOTTOM ROW COUNT
    // ----------------------------------------------------------
    private JComponent buildBottom() {
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);

        countLabel = new JLabel("0 items");
        countLabel.setForeground(TEXT);
        countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        bottom.add(countLabel, BorderLayout.WEST);

        return bottom;
    }

    // ----------------------------------------------------------
    // DATA LOADING & FILTERING
    // ----------------------------------------------------------
    private void loadData() {
        List<LostItem> loaded = FileHelper.getLostItems();
        allItems = (loaded != null) ? loaded : new ArrayList<>();
        refreshTable();
    }

    private void refreshTable() {

        model.setRowCount(0);

        String q = searchField.getText().trim().toLowerCase();
        String cat = categoryFilter.getSelectedItem().toString();

        int count = 0;

        for (LostItem item : allItems) {

            if (item == null)
                continue;

            boolean matchSearch = q.isEmpty() ||
                    item.getName().toLowerCase().contains(q) ||
                    item.getDescription().toLowerCase().contains(q);

            boolean matchCat = cat.equals("All") ||
                    item.getCategory().equalsIgnoreCase(cat);

            if (matchSearch && matchCat) {

                model.addRow(new Object[] {
                        item.getId(),
                        item.getName(),
                        item.getCategory(),
                        item.getDate(),
                        item.getLocation(),
                        item.getReporterName(),
                        item.getReporterEmail()
                });

                count++;
            }
        }

        countLabel.setText(count + " item(s)");
    }

    // ----------------------------------------------------------
    // FIELD & COMBO STYLING (WHITE THEME)
    // ----------------------------------------------------------
    private void styleField(JTextField f) {
        f.setBackground(Color.WHITE);
        f.setForeground(TEXT);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(8, 10, 8, 10)));
        f.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }

    private void styleCombo(JComboBox<?> c) {
        c.setBackground(Color.WHITE);
        c.setForeground(TEXT);
        c.setBorder(BorderFactory.createLineBorder(BORDER));
        c.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }

    // ----------------------------------------------------------
    // SIMPLE DOCUMENT LISTENER
    // ----------------------------------------------------------
    private interface ChangeHandler {
        void handle();
    }

    private static class SimpleDocumentListener implements javax.swing.event.DocumentListener {
        private final ChangeHandler h;

        SimpleDocumentListener(ChangeHandler h) {
            this.h = h;
        }

        public void insertUpdate(javax.swing.event.DocumentEvent e) {
            h.handle();
        }

        public void removeUpdate(javax.swing.event.DocumentEvent e) {
            h.handle();
        }

        public void changedUpdate(javax.swing.event.DocumentEvent e) {
            h.handle();
        }
    }
}

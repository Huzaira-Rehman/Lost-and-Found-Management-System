package com.lostfound.ui;

import com.lostfound.models.FoundItem;
import com.lostfound.storage.FileHelper;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class FoundItemsListUI extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private JTextField searchField;
    private JComboBox<String> categoryFilter;
    private JLabel countLabel;

    private List<FoundItem> allItems = new ArrayList<>();

    private static final Color CARD_BG = Color.WHITE;
    private static final Color BORDER = new Color(217, 217, 217);
    private static final Color GOLD = new Color(234, 179, 8);
    private static final Color GOLD_GLOW = new Color(234, 179, 8, 40);
    private static final Color SHADOW = new Color(0, 0, 0, 40);
    private static final Color TEXT = new Color(28, 34, 44);

    public FoundItemsListUI() {
        setLayout(new BorderLayout());
        setOpaque(false);

        add(buildRoot(), BorderLayout.CENTER);
        loadData();
    }

    private JComponent buildRoot() {

        JPanel root = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(15, 23, 42),
                        getWidth(), getHeight(), new Color(6, 12, 24));

                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());

                g2.dispose();
                super.paintComponent(g);
            }
        };

        root.setOpaque(false);
        root.setBorder(new EmptyBorder(18, 18, 18, 18));

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildCard(), BorderLayout.CENTER);

        return root;
    }

    private JComponent buildHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("Found Items");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        JLabel subtitle = new JLabel("View and filter all reported found items");
        subtitle.setForeground(new Color(200, 210, 230));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.add(title);
        left.add(Box.createVerticalStrut(4));
        left.add(subtitle);

        header.add(left, BorderLayout.WEST);

        return header;
    }

    private JComponent buildCard() {

        JPanel card = new JPanel(new BorderLayout()) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int arc = 26;
                int w = getWidth();
                int h = getHeight();

                // Shadow
                g2.setColor(SHADOW);
                g2.fillRoundRect(6, 8, w - 12, h - 12, arc, arc);

                // Soft gold glow
                g2.setColor(GOLD_GLOW);
                g2.fillRoundRect(-3, -3, w + 6, h + 6, arc + 6, arc + 6);

                // Main white card
                g2.setColor(CARD_BG);
                g2.fillRoundRect(0, 0, w, h, arc, arc);

                // Gold border
                g2.setStroke(new BasicStroke(1.8f));
                g2.setColor(GOLD);
                g2.drawRoundRect(1, 1, w - 3, h - 3, arc, arc);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        card.setOpaque(false);
        card.setBorder(new EmptyBorder(24, 30, 24, 30));

        card.add(buildControls(), BorderLayout.NORTH);
        card.add(buildTableSection(), BorderLayout.CENTER);
        card.add(buildFooter(), BorderLayout.SOUTH);

        return card;
    }

    private JComponent buildControls() {

        JPanel controls = new JPanel(new BorderLayout(20, 10));
        controls.setOpaque(false);

        // Search
        JPanel search = new JPanel(new BorderLayout());
        search.setOpaque(false);

        JLabel sLbl = new JLabel("Search");
        sLbl.setForeground(TEXT);
        sLbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        searchField = new JTextField();
        styleInput(searchField);
        searchField.getDocument().addDocumentListener(new SimpleDocumentListener(this::refreshTable));

        search.add(sLbl, BorderLayout.NORTH);
        search.add(searchField, BorderLayout.CENTER);

        // Category filter
        JPanel filter = new JPanel(new BorderLayout());
        filter.setOpaque(false);

        JLabel fLbl = new JLabel("Category");
        fLbl.setForeground(TEXT);
        fLbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        categoryFilter = new JComboBox<>(new String[] {
                "All", "Electronics", "Documents", "Accessories",
                "Clothing", "Bags", "Other"
        });

        styleCombo(categoryFilter);
        categoryFilter.addActionListener(e -> refreshTable());

        filter.add(fLbl, BorderLayout.NORTH);
        filter.add(categoryFilter, BorderLayout.CENTER);

        controls.add(search, BorderLayout.CENTER);
        controls.add(filter, BorderLayout.EAST);

        return controls;
    }

    private JComponent buildTableSection() {

        model = new DefaultTableModel(
                new Object[] { "ID", "Item", "Category", "Found On", "Location", "Finder", "Contact" }, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setForeground(TEXT);

        // WHITE table background
        table.setBackground(Color.WHITE);

        // Alternating row color
        table.setDefaultRenderer(Object.class, new PremiumTableRenderer());

        // Gold header
        JTableHeader header = table.getTableHeader();
        header.setBackground(GOLD);
        header.setForeground(Color.BLACK);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));

        return scroll;
    }

    private JComponent buildFooter() {

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);

        countLabel = new JLabel("0 item(s)");
        countLabel.setForeground(TEXT);
        countLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        bottom.add(countLabel, BorderLayout.WEST);

        return bottom;
    }

    // ------------------ DATA ------------------

    private void loadData() {

        List<FoundItem> loaded = FileHelper.getFoundItems();
        allItems = (loaded != null) ? loaded : new ArrayList<>();

        refreshTable();
    }

    private void refreshTable() {

        model.setRowCount(0);

        String q = searchField.getText().trim().toLowerCase();
        String cat = categoryFilter.getSelectedItem().toString();

        int count = 0;

        for (FoundItem item : allItems) {

            if (item == null)
                continue;

            boolean matchSearch = q.isEmpty() ||
                    item.getName().toLowerCase().contains(q) ||
                    item.getDescription().toLowerCase().contains(q);

            boolean matchCat = cat.equals("All") ||
                    item.getCategory().equalsIgnoreCase(cat);

            if (matchSearch && matchCat) {
                model.addRow(new Object[] {
                        item.getId(), item.getName(), item.getCategory(),
                        item.getDate(), item.getLocation(),
                        item.getFinderName()
                });

                count++;
            }
        }

        countLabel.setText(count + " item(s)");
    }

    // ------------------ STYLE METHODS ------------------

    private void styleInput(JTextField f) {
        f.setBackground(Color.WHITE);
        f.setForeground(TEXT);
        f.setCaretColor(TEXT);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(6, 10, 6, 10)));
    }

    private void styleCombo(JComboBox<?> c) {
        c.setBackground(Color.WHITE);
        c.setForeground(TEXT);
        c.setBorder(BorderFactory.createLineBorder(BORDER));
        c.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }

    // Premium Renderer (Alternating rows)
    private static class PremiumTableRenderer extends DefaultTableCellRenderer {

        private static final Color ROW1 = new Color(255, 255, 255);
        private static final Color ROW2 = new Color(248, 248, 248);

        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value, boolean selected,
                boolean focused, int row, int col) {

            super.getTableCellRendererComponent(table, value, selected, focused, row, col);

            if (selected) {
                setBackground(new Color(255, 239, 170));
                setForeground(Color.BLACK);
            } else {
                setBackground((row % 2 == 0) ? ROW1 : ROW2);
                setForeground(new Color(28, 34, 44));
            }

            setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
            return this;
        }
    }

    // Document listener
    private interface ChangeHandler {
        void handle();
    }

    private static class SimpleDocumentListener
            implements javax.swing.event.DocumentListener {

        private final ChangeHandler handler;

        SimpleDocumentListener(ChangeHandler h) {
            this.handler = h;
        }

        public void insertUpdate(javax.swing.event.DocumentEvent e) {
            handler.handle();
        }

        public void removeUpdate(javax.swing.event.DocumentEvent e) {
            handler.handle();
        }

        public void changedUpdate(javax.swing.event.DocumentEvent e) {
            handler.handle();
        }
    }
}

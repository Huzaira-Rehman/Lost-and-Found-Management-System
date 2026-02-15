package com.lostfound.ui;

import com.lostfound.models.MatchHistory;
import com.lostfound.storage.FileHelper;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class MatchResultsUI extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    private static final Color GOLD = new Color(234, 179, 8);
    private static final Color GOLD_LIGHT = new Color(234, 179, 8, 60);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color BORDER = new Color(210, 210, 210);
    private static final Color TEXT = new Color(40, 40, 40);

    public MatchResultsUI() {

        setLayout(new BorderLayout());
        setOpaque(false);

        add(buildRoot(), BorderLayout.CENTER);

        loadData();
    }

    // ---------------------------------------------------
    // ROOT (gradient background)
    // ---------------------------------------------------
    private JComponent buildRoot() {

        JPanel root = new JPanel(new BorderLayout()) {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();

                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(15, 23, 42),
                        getWidth(), getHeight(), new Color(6, 12, 24));

                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };

        root.setBorder(new EmptyBorder(20, 20, 20, 20));
        root.setOpaque(false);

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildCard(), BorderLayout.CENTER);

        return root;
    }

    // ---------------------------------------------------
    // HEADER
    // ---------------------------------------------------
    private JComponent buildHeader() {

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel title = new JLabel("Lost–Found Match History");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Review similarity scores between reported lost and found items.");
        subtitle.setForeground(new Color(180, 200, 230));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitle);

        return header;
    }

    // ---------------------------------------------------
    // WHITE CARD (gold trim)
    // ---------------------------------------------------
    private JComponent buildCard() {

        JPanel card = new JPanel(new BorderLayout()) {

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();

                int arc = 28;
                int w = getWidth();
                int h = getHeight();

                // gold outer glow
                g2.setColor(GOLD_LIGHT);
                g2.fillRoundRect(-4, -4, w + 8, h + 8, arc + 10, arc + 10);

                // main card bg
                g2.setColor(CARD_BG);
                g2.fillRoundRect(0, 0, w, h, arc, arc);

                // gold border
                g2.setColor(GOLD);
                g2.setStroke(new BasicStroke(2f));
                g2.drawRoundRect(1, 1, w - 2, h - 2, arc, arc);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        card.setOpaque(false);
        card.setBorder(new EmptyBorder(28, 32, 28, 32));

        card.add(buildTable(), BorderLayout.CENTER);
        card.add(buildButtons(), BorderLayout.SOUTH);

        return card;
    }

    // ---------------------------------------------------
    // TABLE SECTION (GOLD HEADER + WHITE ROWS)
    // ---------------------------------------------------
    private JComponent buildTable() {

        String[] cols = { "Lost Item ID", "Found Item ID", "Score", "Date" };

        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);

        // gold header
        JTableHeader header = table.getTableHeader();
        header.setBackground(GOLD);
        header.setForeground(Color.BLACK);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setReorderingAllowed(false);

        // alternate row styling
        table.setDefaultRenderer(Object.class, new TableCellRenderer() {

            final DefaultTableCellRenderer base = new DefaultTableCellRenderer();

            @Override
            public Component getTableCellRendererComponent(
                    JTable tbl, Object val, boolean sel, boolean foc, int row, int col) {

                Component c = base.getTableCellRendererComponent(tbl, val, sel, foc, row, col);

                if (!sel) {
                    c.setBackground(row % 2 == 0 ? new Color(255, 255, 255) : new Color(245, 245, 245));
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

    // ---------------------------------------------------
    // BUTTON ROW (bottom)
    // ---------------------------------------------------
    private JComponent buildButtons() {

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        bottom.setOpaque(false);

        JButton refresh = new JButton("Refresh");
        refresh.setBackground(Color.WHITE);
        refresh.setForeground(TEXT);
        refresh.setBorder(BorderFactory.createLineBorder(BORDER));
        refresh.setFocusPainted(false);
        refresh.addActionListener(e -> loadData());

        JButton details = new JButton("View details");
        details.setBackground(GOLD);
        details.setForeground(Color.BLACK);
        details.setFont(new Font("Segoe UI", Font.BOLD, 14));
        details.setFocusPainted(false);
        details.addActionListener(e -> openDetails());

        bottom.add(refresh);
        bottom.add(details);

        return bottom;
    }

    // ---------------------------------------------------
    // DATA LOADING
    // ---------------------------------------------------
    private void loadData() {

        model.setRowCount(0);

        List<MatchHistory> list = FileHelper.getMatches();
        if (list == null)
            return;

        for (MatchHistory m : list) {
            model.addRow(new Object[] {
                    m.getLostId(),
                    m.getFoundId(),
                    m.getScore(),
                    m.getDate()
            });
        }
    }

    // ---------------------------------------------------
    // DETAILS POP-UP
    // ---------------------------------------------------
    private void openDetails() {

        int r = table.getSelectedRow();
        if (r == -1) {
            JOptionPane.showMessageDialog(this, "Select a match first.");
            return;
        }

        String lostId = model.getValueAt(r, 0).toString();
        String foundId = model.getValueAt(r, 1).toString();
        String score = model.getValueAt(r, 2).toString();
        String date = model.getValueAt(r, 3).toString();

        JOptionPane.showMessageDialog(
                this,
                "Lost Item ID : " + lostId +
                        "\nFound Item ID : " + foundId +
                        "\nMatch Score   : " + score +
                        "\nDate           : " + date,
                "Match Details",
                JOptionPane.INFORMATION_MESSAGE);
    }
}

package com.lostfound.ui;

import com.lostfound.reports.CSVExporter;
import com.lostfound.reports.PDFExporter;
import com.lostfound.storage.FileHelper;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.util.List;

public class ExportReportsUI extends JPanel {

    // THEME COLORS
    private static final Color BG = new Color(10, 17, 36); // dark navy background
    private static final Color CARD_BG = new Color(244, 246, 250); // soft white/grey
    private static final Color BORDER = new Color(59, 130, 246); // soft blue border

    private static final Color TITLE = new Color(17, 24, 39);
    private static final Color SUB = new Color(75, 85, 99);

    // GOLDEN BUTTONS ⭐
    private static final Color BTN = new Color(234, 179, 8); // main gold
    private static final Color BTN_HOVER = new Color(202, 138, 4); // darker gold
    private static final Color BTN_TEXT = new Color(30, 30, 30); // readable dark text

    public ExportReportsUI() {

        setLayout(new BorderLayout());
        setBackground(BG);

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(BG);
        header.setBorder(new EmptyBorder(30, 35, 10, 20));
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Export Reports");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));

        JLabel sub = new JLabel("Download Lost, Found, or Match History as CSV or PDF.");
        sub.setForeground(new Color(200, 200, 200));
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(sub);

        add(header, BorderLayout.NORTH);

        // MAIN BODY
        JPanel main = new JPanel();
        main.setBackground(BG);
        main.setLayout(new GridLayout(3, 1, 28, 28));
        main.setBorder(new EmptyBorder(10, 45, 45, 45));

        main.add(createSection("Lost Items Report", FileHelper::getLostItems, "lost_items"));
        main.add(createSection("Found Items Report", FileHelper::getFoundItems, "found_items"));
        main.add(createSection("Match History Report", FileHelper::getMatches, "match_history"));

        add(main, BorderLayout.CENTER);
    }

    // SECTION CARD UI
    private JPanel createSection(String title, DataFetcher fetcher, String prefix) {

        JPanel card = new JPanel(new BorderLayout());
        card.setOpaque(true);
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 2),
                new EmptyBorder(22, 22, 22, 22)));

        JLabel lbl = new JLabel(title);
        lbl.setForeground(TITLE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 5));
        btns.setOpaque(false);

        JButton csv = createButton("Export CSV");
        JButton pdf = createButton("Export PDF");

        csv.addActionListener(e -> exportCSV(fetcher, prefix));
        pdf.addActionListener(e -> exportPDF(fetcher, prefix));

        btns.add(csv);
        btns.add(pdf);

        card.add(lbl, BorderLayout.NORTH);
        card.add(btns, BorderLayout.SOUTH);

        return card;
    }

    // BUTTON STYLE CREATOR (GOLD)
    private JButton createButton(String text) {

        JButton btn = new JButton(text);
        btn.setBackground(BTN);
        btn.setForeground(BTN_TEXT);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(BTN_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(BTN);
            }
        });

        return btn;
    }

    // FUNCTIONALITY
    private interface DataFetcher {
        List<?> fetch();
    }

    private void exportCSV(DataFetcher fetcher, String name) {
        List<?> data = fetcher.fetch();

        if (data == null || data.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No data available to export.");
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File(name + ".csv"));

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                CSVExporter exporter = new CSVExporter();
                exporter.export(data, chooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "CSV exported successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Export failed: " + ex.getMessage());
            }
        }
    }

    private void exportPDF(DataFetcher fetcher, String name) {
        List<?> data = fetcher.fetch();

        if (data == null || data.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No data available to export.");
            return;
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File(name + ".pdf"));

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                PDFExporter exporter = new PDFExporter();
                exporter.export(data, chooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "PDF exported successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Export failed: " + ex.getMessage());
            }
        }
    }
}

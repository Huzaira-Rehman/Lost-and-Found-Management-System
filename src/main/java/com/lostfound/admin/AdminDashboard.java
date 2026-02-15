package com.lostfound.admin;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {
        setTitle("Admin Analytics Dashboard");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel();
        main.setLayout(new BorderLayout());

        // Top stats panel
        JPanel stats = new JPanel(new GridLayout(1, 4, 10, 10));

        stats.add(createStatCard("Total Lost", AnalyticsData.getTotalLost()));
        stats.add(createStatCard("Total Found", AnalyticsData.getTotalFound()));
        stats.add(createStatCard("Total Matches", AnalyticsData.getTotalMatches()));
        stats.add(createStatCard("Match Rate %", (int) AnalyticsData.getMatchRate()));

        // Charts
        Map<String, Integer> categoryData = AnalyticsData.getCategoryStats();

        JPanel charts = new JPanel(new GridLayout(1, 2));
        charts.add(ChartVisualizer.createBarChart(categoryData));
        charts.add(ChartVisualizer.createPieChart(categoryData));

        main.add(stats, BorderLayout.NORTH);
        main.add(charts, BorderLayout.CENTER);

        add(main);
    }

    private JPanel createStatCard(String title, int value) {
        JPanel p = new JPanel();
        p.setBackground(new Color(240, 248, 255));
        p.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        p.setLayout(new GridLayout(2, 1));

        JLabel t = new JLabel(title, SwingConstants.CENTER);
        t.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel v = new JLabel(String.valueOf(value), SwingConstants.CENTER);
        v.setFont(new Font("Arial", Font.BOLD, 30));

        p.add(t);
        p.add(v);

        return p;
    }

    public static void showDashboard() {
        new AdminDashboard().setVisible(true);
    }
}

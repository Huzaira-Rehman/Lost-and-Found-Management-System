package com.lostfound.admin;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class ChartVisualizer {

    public static JPanel createBarChart(Map<String, Integer> data) {
        return new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                int x = 20;
                for (String category : data.keySet()) {
                    int value = data.get(category);
                    int barHeight = value * 20;

                    g.setColor(new Color(70, 130, 180));
                    g.fillRect(x, getHeight() - barHeight - 30, 40, barHeight);

                    g.setColor(Color.BLACK);
                    g.drawString(category, x, getHeight() - 10);

                    x += 70;
                }
            }
        };
    }

    public static JPanel createPieChart(Map<String, Integer> data) {
        return new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                int total = data.values().stream().mapToInt(i -> i).sum();
                int start = 0;

                Color[] colors = { Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE, Color.MAGENTA };

                int i = 0;
                for (String key : data.keySet()) {
                    int arc = (int) ((data.get(key) * 360.0) / total);

                    g.setColor(colors[i % colors.length]);
                    g.fillArc(40, 30, 200, 200, start, arc);

                    start += arc;
                    i++;
                }
            }
        };
    }
}

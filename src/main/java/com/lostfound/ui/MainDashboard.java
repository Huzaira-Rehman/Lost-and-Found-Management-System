package com.lostfound.ui;

import com.lostfound.auth.LoginUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainDashboard extends JFrame {

    private JPanel contentPanel;

    // left side buttons
    private JButton homeBtn, lostBtn, foundBtn, reportLostBtn, reportFoundBtn, matchesBtn;
    private JButton qrBtn, qrGenBtn, analyticsBtn;

    // right side buttons
    private JButton notifBtn, chatbotBtn, reportsBtn;
    private JButton profileBtn, settingsBtn, helpBtn, feedbackBtn, logoutBtn;

    public MainDashboard() {
        setTitle("Lost & Found – Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1380, 820);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        add(buildTopBar(), BorderLayout.NORTH);
        add(buildCenterArea(), BorderLayout.CENTER);

        setHomeScreen();
        setActiveButton(homeBtn);

        setVisible(true);
    }

    // --------------------- TOP BAR ---------------------
    private JPanel buildTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(8, 12, 20));
        topBar.setBorder(new EmptyBorder(12, 22, 12, 22));

        JLabel heading = new JLabel("Dashboard");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));

        JLabel user = new JLabel("Admin • Lost & Found");
        user.setForeground(new Color(148, 163, 184));
        user.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        topBar.add(heading, BorderLayout.WEST);
        topBar.add(user, BorderLayout.EAST);

        return topBar;
    }

    // --------------------- MAIN BACKGROUND + FLOATING SIDE PANELS
    // ---------------------
    private JPanel buildCenterArea() {

        JPanel background = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(16, 24, 40),
                        getWidth(), getHeight(), new Color(6, 12, 28));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setBorder(new EmptyBorder(18, 18, 18, 18));

        JPanel area = new JPanel(new BorderLayout());
        area.setOpaque(false);

        // ---------- left floating dock ----------
        JPanel leftContent = new JPanel();
        leftContent.setOpaque(false);
        leftContent.setLayout(new BoxLayout(leftContent, BoxLayout.Y_AXIS));

        JLabel brandTitle = new JLabel("Lost & Found");
        brandTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        brandTitle.setForeground(Color.WHITE);

        JLabel brandTag = new JLabel("Smart Recovery System");
        brandTag.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        brandTag.setForeground(new Color(234, 179, 8));

        JPanel brandBox = new JPanel();
        brandBox.setOpaque(false);
        brandBox.setLayout(new BoxLayout(brandBox, BoxLayout.Y_AXIS));
        brandBox.add(brandTitle);
        brandBox.add(Box.createVerticalStrut(4));
        brandBox.add(brandTag);
        brandBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftContent.add(brandBox);
        leftContent.add(Box.createVerticalStrut(10));

        homeBtn = makeMenuButton("Home");
        lostBtn = makeMenuButton("Lost Items");
        foundBtn = makeMenuButton("Found Items");
        reportLostBtn = makeMenuButton("Report Lost");
        reportFoundBtn = makeMenuButton("Report Found");
        matchesBtn = makeMenuButton("Matches");
        qrBtn = makeMenuButton("QR Scanner");
        qrGenBtn = makeMenuButton("Generate QR");

        for (JButton b : new JButton[] {
                homeBtn, lostBtn, foundBtn, reportLostBtn, reportFoundBtn,
                matchesBtn, qrBtn, qrGenBtn
        }) {
            b.setAlignmentX(Component.LEFT_ALIGNMENT);
            leftContent.add(b);
            leftContent.add(Box.createVerticalStrut(6));
        }

        DockPanel leftDock = new DockPanel(leftContent, new Color(234, 179, 8));

        JPanel leftWrapper = new JPanel(new BorderLayout());
        leftWrapper.setOpaque(false);
        leftWrapper.setBorder(new EmptyBorder(0, 0, 0, 18));
        leftWrapper.add(leftDock, BorderLayout.CENTER);

        // ---------- right floating dock ----------
        JPanel rightContent = new JPanel();
        rightContent.setOpaque(false);
        rightContent.setLayout(new BoxLayout(rightContent, BoxLayout.Y_AXIS));

        JLabel toolsLabel = new JLabel("Tools & Account");
        toolsLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        toolsLabel.setForeground(new Color(191, 219, 254));
        toolsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        rightContent.add(toolsLabel);
        rightContent.add(Box.createVerticalStrut(10));

        notifBtn = makeMenuButton("Notifications");
        chatbotBtn = makeMenuButton("ChatBot");
        reportsBtn = makeMenuButton("Export Reports");
        profileBtn = makeMenuButton("Profile");
        feedbackBtn = makeMenuButton("Feedback");
        logoutBtn = makeMenuButton("Logout");

        for (JButton b : new JButton[] {
                notifBtn, chatbotBtn, reportsBtn,
                profileBtn, feedbackBtn, logoutBtn
        }) {
            b.setAlignmentX(Component.LEFT_ALIGNMENT);
            rightContent.add(b);
            rightContent.add(Box.createVerticalStrut(6));
        }

        DockPanel rightDock = new DockPanel(rightContent, new Color(56, 189, 248));

        JPanel rightWrapper = new JPanel(new BorderLayout());
        rightWrapper.setOpaque(false);
        rightWrapper.setBorder(new EmptyBorder(0, 18, 0, 0));
        rightWrapper.add(rightDock, BorderLayout.CENTER);

        // ---------- center content area ----------
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setOpaque(false);

        area.add(leftWrapper, BorderLayout.WEST);
        area.add(contentPanel, BorderLayout.CENTER);
        area.add(rightWrapper, BorderLayout.EAST);

        background.add(area, BorderLayout.CENTER);
        wireMenuActions();

        return background;
    }

    // --------------------- MENU BUTTON STYLE ---------------------
    private JButton makeMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBackground(new Color(25, 27, 40));
        btn.setForeground(new Color(229, 231, 235));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setBorder(new EmptyBorder(8, 14, 8, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);

        // sab buttons same size
        Dimension size = new Dimension(180, 34);
        btn.setPreferredSize(size);
        btn.setMaximumSize(size);

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                Color gold = new Color(234, 179, 8);
                Color blue = new Color(56, 189, 248);
                if (!btn.getBackground().equals(gold) && !btn.getBackground().equals(blue)) {
                    btn.setBackground(new Color(36, 40, 60));
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                Color gold = new Color(234, 179, 8);
                Color blue = new Color(56, 189, 248);
                if (!btn.getBackground().equals(gold) && !btn.getBackground().equals(blue)) {
                    btn.setBackground(new Color(25, 27, 40));
                }
            }
        });

        return btn;
    }

    // --------------------- QUICK ACTION BUTTON STYLE ---------------------
    private JButton makeQuickButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBackground(bgColor);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(140, 40));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(bgColor.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(bgColor);
            }
        });

        return btn;
    }

    // --------------------- HOME SCREEN (GOLDEN HERO PANEL) ---------------------
    private void setHomeScreen() {
        contentPanel.removeAll();

        JPanel root = new JPanel(new GridBagLayout());
        root.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.anchor = GridBagConstraints.CENTER;

        // HERO PANEL CONTENT
        JPanel heroContent = new JPanel();
        heroContent.setOpaque(false);
        heroContent.setLayout(new BoxLayout(heroContent, BoxLayout.Y_AXIS));
        heroContent.setBorder(new EmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("AI-Powered Lost & Found Recovery");
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Secure reporting, QR scanning and smart matching—all in one place.");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitle.setForeground(new Color(210, 220, 240));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel features = new JLabel("• Smart item matching  • Live notifications  • Visual reports");
        features.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        features.setForeground(new Color(245, 208, 127));
        features.setAlignmentX(Component.CENTER_ALIGNMENT);

        heroContent.add(title);
        heroContent.add(Box.createVerticalStrut(10));
        heroContent.add(subtitle);
        heroContent.add(Box.createVerticalStrut(12));
        heroContent.add(features);
        heroContent.add(Box.createVerticalStrut(22));

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        actions.setOpaque(false);

        actions.add(makeQuickButton("Report Lost", new Color(234, 179, 8)));
        actions.add(makeQuickButton("Report Found", new Color(56, 189, 248)));
        actions.add(makeQuickButton("Open Matches", new Color(129, 140, 248)));
        actions.add(makeQuickButton("Scan QR", new Color(190, 242, 100)));

        heroContent.add(actions);

        HeroCard hero = new HeroCard(heroContent);

        gbc.gridx = 0;
        gbc.gridy = 0;
        root.add(hero, gbc);

        contentPanel.add(root, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // --------------------- MENU ACTIONS ---------------------
    private void wireMenuActions() {

        homeBtn.addActionListener(e -> {
            setHomeScreen();
            setActiveButton(homeBtn);
        });

        lostBtn.addActionListener(e -> {
            showPanel(new LostItemsListUI());
            setActiveButton(lostBtn);
        });

        foundBtn.addActionListener(e -> {
            showPanel(new FoundItemsListUI());
            setActiveButton(foundBtn);
        });

        reportLostBtn.addActionListener(e -> {
            showPanel(new LostFormUI());
            setActiveButton(reportLostBtn);
        });

        reportFoundBtn.addActionListener(e -> {
            showPanel(new FoundFormUI());
            setActiveButton(reportFoundBtn);
        });

        matchesBtn.addActionListener(e -> {
            showPanel(new MatchResultsUI());
            setActiveButton(matchesBtn);
        });

        // 🔹 QR SCANNER – NEW WINDOW
        qrBtn.addActionListener(e -> {
            JFrame f = new JFrame("QR Scanner");
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            f.setSize(700, 500);
            f.setLocationRelativeTo(this);
            f.setContentPane(new QRScannerUI()); // QRScannerUI must be a JPanel
            f.setVisible(true);
            setActiveButton(qrBtn);
        });

        // 🔹 QR GENERATOR – NEW WINDOW
        qrGenBtn.addActionListener(e -> {
            JFrame f = new JFrame("QR Generator");
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            f.setSize(700, 500);
            f.setLocationRelativeTo(this);
            f.setContentPane(new QRGeneratorUI()); // QRGeneratorUI must be a JPanel
            f.setVisible(true);
            setActiveButton(qrGenBtn);
        });

        /*
         * notifBtn.addActionListener(e -> {
         * showPanel(makeComingSoonPanel("Notification Center"));
         * setActiveButton(notifBtn);
         * });
         */
        notifBtn.addActionListener(e -> {
            new NotificationPopup().setVisible(true);
        });

        /*
         * chatbotBtn.addActionListener(e -> {
         * showPanel(makeComingSoonPanel("ChatBot Assistant"));
         * setActiveButton(chatbotBtn);
         * });
         */
        chatbotBtn.addActionListener(e -> {
            showPanel(new ChatBotUI()); // Load your chatbot screen
            setActiveButton(chatbotBtn); // Highlight the button
        });

        /*
         * reportsBtn.addActionListener(e -> {
         * showPanel(makeComingSoonPanel("Export Reports"));
         * setActiveButton(reportsBtn);
         * });
         */
        reportsBtn.addActionListener(e -> {
            showPanel(new ExportReportsUI());
            setActiveButton(reportsBtn);
        });

        /*
         * profileBtn.addActionListener(e -> {
         * showPanel(makeComingSoonPanel("User Profile"));
         * setActiveButton(profileBtn);
         * });
         */
        profileBtn.addActionListener(e -> {
            showPanel(new UserProfileUI());
            setActiveButton(profileBtn);
        });

        /*
         * feedbackBtn.addActionListener(e -> {
         * showPanel(makeComingSoonPanel("Feedback"));
         * setActiveButton(feedbackBtn);
         * });
         */
        feedbackBtn.addActionListener(e -> {
            showPanel(new FeedbackUI());
            setActiveButton(feedbackBtn);
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginUI();
        });
    }

    // coming soon panel
    private JPanel makeComingSoonPanel(String title) {
        contentPanel.removeAll();

        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 30));
        t.setForeground(Color.WHITE);

        JLabel s = new JLabel("This module will be available soon.");
        s.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        s.setForeground(new Color(148, 163, 184));

        t.setAlignmentX(Component.LEFT_ALIGNMENT);
        s.setAlignmentX(Component.LEFT_ALIGNMENT);

        p.add(t);
        p.add(Box.createVerticalStrut(10));
        p.add(s);

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);
        wrap.add(p, BorderLayout.NORTH);

        contentPanel.add(wrap, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();

        return wrap;
    }

    // active button highlight (gold for left, blue for right)
    private void setActiveButton(JButton active) {

        JButton[] leftButtons = {
                homeBtn, lostBtn, foundBtn, reportLostBtn, reportFoundBtn,
                matchesBtn, qrBtn, qrGenBtn, analyticsBtn
        };

        JButton[] rightButtons = {
                notifBtn, chatbotBtn, reportsBtn,
                profileBtn, settingsBtn, helpBtn, feedbackBtn, logoutBtn
        };

        Color leftNormalBg = new Color(25, 27, 40);
        Color rightNormalBg = new Color(25, 27, 40);

        for (JButton b : leftButtons) {
            if (b == null)
                continue;
            if (b == active) {
                b.setBackground(new Color(234, 179, 8));
                b.setForeground(Color.BLACK);
            } else {
                b.setBackground(leftNormalBg);
                b.setForeground(new Color(229, 231, 235));
            }
        }

        for (JButton b : rightButtons) {
            if (b == null)
                continue;
            if (b == active) {
                b.setBackground(new Color(56, 189, 248));
                b.setForeground(Color.BLACK);
            } else {
                b.setBackground(rightNormalBg);
                b.setForeground(new Color(229, 231, 235));
            }
        }
    }

    // center content swap
    private void showPanel(JPanel panel) {
        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // --------------------- GOLDEN HERO CARD ---------------------
    private static class HeroCard extends JPanel {
        private float alpha = 0f;

        HeroCard(JPanel inner) {
            setOpaque(false);
            setLayout(new BorderLayout());
            add(inner, BorderLayout.CENTER);

            Timer timer = new Timer(18, e -> {
                alpha += 0.06f;
                if (alpha >= 1f) {
                    alpha = 1f;
                    ((Timer) e.getSource()).stop();
                }
                repaint();
            });
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

            GradientPaint gp = new GradientPaint(
                    0, 0, new Color(15, 23, 42),
                    getWidth(), getHeight(), new Color(6, 12, 24));
            g2.setPaint(gp);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.95f * alpha));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 26, 26);

            Color gold = new Color(234, 179, 8);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.9f * alpha));
            g2.setColor(gold);
            g2.setStroke(new BasicStroke(2.4f));
            g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 26, 26);

            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.25f * alpha));
            g2.setColor(new Color(234, 179, 8));
            g2.setStroke(new BasicStroke(6f));
            g2.drawRoundRect(3, 3, getWidth() - 7, getHeight() - 7, 30, 30);

            g2.dispose();
        }
    }

    // --------------------- GLASS DOCK FOR SIDE MENUS ---------------------
    private static class DockPanel extends JPanel {
        private final Color accent;

        DockPanel(JPanel inner, Color accent) {
            this.accent = accent;
            setOpaque(false);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(14, 14, 14, 14));
            add(inner, BorderLayout.CENTER);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.20f));
            g2.setColor(Color.BLACK);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 22, 22);

            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f));
            g2.setColor(accent);
            g2.setStroke(new BasicStroke(1.6f));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 22, 22);

            g2.dispose();
        }
    }
}

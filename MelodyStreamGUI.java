
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class MelodyStreamGUI extends JFrame {

    Color bg = new Color(14, 13, 20);
    Color sidebarColor = new Color(24, 21, 33);
    Color cardColor = new Color(31, 28, 42);
    Color purple = new Color(174, 108, 255);
    Color purpleDark = new Color(111, 58, 177);
    Color borderColor = new Color(57, 49, 72);
    Color fieldColor = new Color(38, 34, 49);
    Color white = new Color(245, 243, 250);
    Color muted = new Color(180, 176, 191);

    JPanel content;
    JLabel playerStatus;
    JTable table;
    DefaultTableModel model;
    String currentTable = "SONGS";

    public MelodyStreamGUI() {
        setTitle("MelodyStream  •  Your Music Universe");
        setSize(1360, 820);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setIconImage(createLogoImage());
        getContentPane().setFont(new Font("Segoe UI", Font.PLAIN, 13));
        setLocationRelativeTo(null);

        getContentPane().setBackground(bg);
        setLayout(new BorderLayout());

        add(buildSidebar(), BorderLayout.WEST);

        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(bg);
        right.add(buildHeader(), BorderLayout.NORTH);

        content = new JPanel(new BorderLayout(12, 12));
        content.setBackground(bg);
        content.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        right.add(content, BorderLayout.CENTER);
        right.add(buildPlayerBar(), BorderLayout.SOUTH);

        add(right, BorderLayout.CENTER);

        showHome();
        setVisible(true);
    }

    // LEFT SIDEBAR

    JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(17, 15, 25));
        sidebar.setPreferredSize(new Dimension(228, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 16, 20, 16));

        JPanel brand = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        brand.setOpaque(false);
        JLabel mark = new JLabel("♫");
        mark.setForeground(new Color(219, 181, 255));
        mark.setFont(new Font("Segoe UI Symbol", Font.BOLD, 30));
        JLabel logo = new JLabel("MelodyStream");
        logo.setForeground(white);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        brand.add(mark); brand.add(logo);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(brand);
        sidebar.add(Box.createVerticalStrut(7));
        JLabel tagline = new JLabel("YOUR SOUND. YOUR SPACE.");
        tagline.setForeground(new Color(145, 127, 169));
        tagline.setFont(new Font("Segoe UI", Font.BOLD, 9));
        tagline.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0));
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(tagline);
        sidebar.add(Box.createVerticalStrut(30));

        JLabel libraryLabel = new JLabel("  YOUR LIBRARY");
        libraryLabel.setForeground(new Color(124, 113, 145));
        libraryLabel.setFont(new Font("Segoe UI", Font.BOLD, 10));
        libraryLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(libraryLabel);
        sidebar.add(Box.createVerticalStrut(10));
        addNav(sidebar, "⌂", "Overview", this::showHome);
        addNav(sidebar, "⌕", "Search songs", this::showSearch);
        addNav(sidebar, "♫", "Songs", () -> showTable("SONGS"));
        addNav(sidebar, "♬", "Artists", () -> showTable("ARTIST"));
        addNav(sidebar, "▧", "Albums", () -> showTable("ALBUM"));
        addNav(sidebar, "▤", "Playlists", () -> showTable("PLAYLIST"));
        addNav(sidebar, "♙", "Users", () -> showTable("USER"));
        addNav(sidebar, "✦", "Subscription plans", () -> showTable("SUBSCRIPTION_PLAN"));
        addNav(sidebar, "☷", "Playlist songs", () -> showTable("PLAYLIST_SONG"));

        sidebar.add(Box.createVerticalGlue());
        JPanel tip = new JPanel();
        tip.setLayout(new BoxLayout(tip, BoxLayout.Y_AXIS));
        tip.setBackground(new Color(34, 25, 48));
        tip.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(67, 46, 89)),
            BorderFactory.createEmptyBorder(13, 12, 13, 12)));
        JLabel tipTitle = new JLabel("✦  MADE FOR YOUR MOOD");
        tipTitle.setForeground(new Color(222, 187, 255));
        tipTitle.setFont(new Font("Segoe UI", Font.BOLD, 10));
        JLabel tipText = new JLabel("<html>One library.<br>Every vibe.</html>");
        tipText.setForeground(new Color(190, 177, 207));
        tipText.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tip.add(tipTitle); tip.add(Box.createVerticalStrut(7)); tip.add(tipText);
        tip.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(tip);
        return sidebar;
    }

    void addNav(JPanel sidebar, String symbol, String text, Runnable action) {
        JPanel holder = new JPanel(new BorderLayout());
        holder.setOpaque(false);
        holder.setMaximumSize(new Dimension(230, 45));
        holder.setPreferredSize(new Dimension(196, 45));
        JButton button = new JButton();
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        button.setLayout(new BorderLayout(12, 0));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBackground(new Color(17, 15, 25));
        button.setForeground(new Color(184, 174, 199));
        button.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        button.setBorder(BorderFactory.createEmptyBorder(0, 13, 0, 10));
        button.setFocusPainted(false); button.setContentAreaFilled(true); button.setOpaque(true);
        JLabel ico = new JLabel(symbol);
        ico.setForeground(new Color(184, 144, 235));
        ico.setFont(new Font("Segoe UI Symbol", Font.BOLD, 18));
        JLabel label = new JLabel(text);
        label.setForeground(new Color(216, 207, 228));
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        button.add(ico, BorderLayout.WEST); button.add(label, BorderLayout.CENTER);
        button.addActionListener(e -> action.run());
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(new Color(46, 32, 64));
                ico.setForeground(new Color(230, 199, 255));
                label.setForeground(Color.WHITE);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(new Color(17, 15, 25));
                ico.setForeground(new Color(184, 144, 235));
                label.setForeground(new Color(216, 207, 228));
            }
        });
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        holder.add(button, BorderLayout.CENTER);
        sidebar.add(holder); sidebar.add(Box.createVerticalStrut(5));
    }

    // TOP HEADER

    JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout(20, 0));
        header.setBackground(bg);
        header.setBorder(BorderFactory.createEmptyBorder(22, 28, 12, 28));
        JPanel titleBlock = new JPanel();
        titleBlock.setOpaque(false);
        titleBlock.setLayout(new BoxLayout(titleBlock, BoxLayout.Y_AXIS));
        JLabel eyebrow = new JLabel("YOUR PERSONAL MUSIC SPACE");
        eyebrow.setForeground(new Color(174, 130, 221));
        eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 10));
        JLabel heading = new JLabel("Discover your music");
        heading.setForeground(white);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 27));
        titleBlock.add(eyebrow); titleBlock.add(Box.createVerticalStrut(4)); titleBlock.add(heading);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        right.setOpaque(false);
        JLabel connected = new JLabel("●  MYSQL CONNECTED");
        connected.setForeground(new Color(151, 220, 180));
        connected.setFont(new Font("Segoe UI", Font.BOLD, 10));
        connected.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(47, 87, 69)),
            BorderFactory.createEmptyBorder(7, 10, 7, 10)));
        connected.setOpaque(true); connected.setBackground(new Color(24, 43, 36));
        JLabel avatar = new JLabel("  ♫  ");
        avatar.setForeground(new Color(245, 230, 255));
        avatar.setFont(new Font("Segoe UI Symbol", Font.BOLD, 17));
        avatar.setOpaque(true); avatar.setBackground(new Color(69, 42, 91));
        avatar.setBorder(BorderFactory.createLineBorder(new Color(114, 73, 148)));
        right.add(connected); right.add(avatar);
        header.add(titleBlock, BorderLayout.WEST); header.add(right, BorderLayout.EAST);
        return header;
    }

    // BOTTOM PLAYER BAR - VISUAL CONTROLS

    JPanel buildPlayerBar() {
        JPanel player = new JPanel(new BorderLayout(18, 0));
        player.setBackground(new Color(22, 19, 30));
        player.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(63, 46, 81)),
            BorderFactory.createEmptyBorder(12, 24, 12, 24)));
        JPanel track = new JPanel(new BorderLayout(12, 0)); track.setOpaque(false);
        JLabel cover = new JLabel("♫", SwingConstants.CENTER);
        cover.setPreferredSize(new Dimension(45, 45));
        cover.setForeground(Color.WHITE); cover.setFont(new Font("Segoe UI Symbol", Font.BOLD, 25));
        cover.setOpaque(true); cover.setBackground(new Color(104, 62, 142));
        cover.setBorder(BorderFactory.createLineBorder(new Color(153, 102, 191)));
        JPanel labels = new JPanel(); labels.setOpaque(false); labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));
        playerStatus = new JLabel("MelodyStream  ·  Ready to explore");
        playerStatus.setForeground(white); playerStatus.setFont(new Font("Segoe UI", Font.BOLD, 12));
        JLabel sub = new JLabel("YOUR LIBRARY • CONNECTED TO DATABASE");
        sub.setForeground(new Color(139, 128, 154)); sub.setFont(new Font("Segoe UI", Font.PLAIN, 9));
        labels.add(playerStatus); labels.add(Box.createVerticalStrut(5)); labels.add(sub);
        track.add(cover, BorderLayout.WEST); track.add(labels, BorderLayout.CENTER);

        JPanel controls = new JPanel(); controls.setOpaque(false);
        controls.setLayout(new BoxLayout(controls, BoxLayout.Y_AXIS));
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 13, 0)); buttons.setOpaque(false);
        JButton prev = playerButton("|◀", "Previous track (visual control)");
        JButton play = playerButton("▶", "Play / pause (visual demo)");
        JButton next = playerButton("▶|", "Next track (visual control)");
        play.setBackground(new Color(151, 93, 204)); play.setForeground(Color.WHITE);
        prev.addActionListener(e -> setStatus("MelodyStream | Previous-track control selected"));
        next.addActionListener(e -> setStatus("MelodyStream | Next-track control selected"));
        play.addActionListener(e -> setStatus("MelodyStream | Player control selected (visual demo)"));
        buttons.add(prev); buttons.add(play); buttons.add(next);
        JPanel progress = new JPanel(new BorderLayout(8, 0)); progress.setOpaque(false);
        JLabel start = new JLabel("0:00"); start.setForeground(muted); start.setFont(new Font("Segoe UI", Font.PLAIN, 9));
        JProgressBar bar = new JProgressBar(0, 100); bar.setValue(0); bar.setPreferredSize(new Dimension(280, 4));
        bar.setBorderPainted(false); bar.setForeground(new Color(190, 128, 245)); bar.setBackground(new Color(63, 53, 73));
        JLabel end = new JLabel("--:--"); end.setForeground(muted); end.setFont(new Font("Segoe UI", Font.PLAIN, 9));
        progress.add(start, BorderLayout.WEST); progress.add(bar, BorderLayout.CENTER); progress.add(end, BorderLayout.EAST);
        controls.add(buttons); controls.add(Box.createVerticalStrut(8)); controls.add(progress);

        JPanel volume = new JPanel(new FlowLayout(FlowLayout.RIGHT, 7, 11)); volume.setOpaque(false);
        JLabel volIcon = new JLabel("♫"); volIcon.setForeground(muted);
        JSlider slider = new JSlider(0, 100, 70); slider.setPreferredSize(new Dimension(90, 20));
        slider.setOpaque(false); slider.setFocusable(false);
        volume.add(volIcon); volume.add(slider);
        player.add(track, BorderLayout.WEST); player.add(controls, BorderLayout.CENTER); player.add(volume, BorderLayout.EAST);
        return player;
    }

    JButton playerButton(String text, String tip) {
        JButton b = new JButton(text); b.setUI(new javax.swing.plaf.basic.BasicButtonUI()); b.setToolTipText(tip);
        b.setFont(new Font("Segoe UI Symbol", Font.BOLD, 12)); b.setForeground(new Color(224, 212, 238));
        b.setBackground(new Color(43, 34, 55)); b.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        b.setFocusPainted(false); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { b.setBackground(new Color(89, 54, 117)); }
            public void mouseExited(java.awt.event.MouseEvent e) { b.setBackground(new Color(43, 34, 55)); }
        });
        return b;
    }

    void setStatus(String message) {
        if (playerStatus != null) {
            playerStatus.setText(message);
        }
    }

    // HOME PAGE

    void showHome() {
        content.removeAll(); content.setLayout(new BorderLayout(0, 0));
        JPanel page = new JPanel(); page.setBackground(bg);
        page.setBorder(BorderFactory.createEmptyBorder(4, 2, 20, 2));
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));

        GradientPanel hero = new GradientPanel(new Color(81, 42, 116), new Color(36, 38, 70));
        hero.setLayout(new BorderLayout(15, 0)); hero.setBorder(BorderFactory.createEmptyBorder(26, 30, 26, 28));
        hero.setPreferredSize(new Dimension(900, 210)); hero.setMaximumSize(new Dimension(Integer.MAX_VALUE, 210));
        JPanel words = new JPanel(); words.setOpaque(false); words.setLayout(new BoxLayout(words, BoxLayout.Y_AXIS));
        JLabel badge = new JLabel("  ✦  MELODYSTREAM ORIGINAL  ");
        badge.setForeground(new Color(239, 220, 255)); badge.setFont(new Font("Segoe UI", Font.BOLD, 10));
        badge.setOpaque(true); badge.setBackground(new Color(93, 62, 127));
        badge.setBorder(BorderFactory.createEmptyBorder(6, 7, 6, 7)); badge.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel title = new JLabel("Find your next\nfavorite sound.");
        title.setForeground(Color.WHITE); title.setFont(new Font("Segoe UI", Font.BOLD, 31)); title.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel desc = new JLabel("Songs, artists, albums and playlists — all in one place.");
        desc.setForeground(new Color(229, 215, 243)); desc.setFont(new Font("Segoe UI", Font.PLAIN, 13)); desc.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton explore = new JButton("Explore the library  →"); styleButton(explore, new Color(164, 105, 220));
        explore.setAlignmentX(Component.LEFT_ALIGNMENT); explore.addActionListener(e -> showTable("SONGS"));
        words.add(badge); words.add(Box.createVerticalStrut(12)); words.add(title); words.add(Box.createVerticalStrut(8)); words.add(desc); words.add(Box.createVerticalStrut(15)); words.add(explore);
        JPanel art = new JPanel() {
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics); Graphics2D g=(Graphics2D)graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int w=getWidth(), h=getHeight();
                g.setPaint(new GradientPaint(0,0,new Color(245,151,198),w,h,new Color(116,91,214))); g.fillRoundRect(5,5,w-10,h-10,26,26);
                g.setColor(new Color(255,255,255,35)); g.fillOval(w/2, -h/3, h, h);
                g.setColor(new Color(33,18,51,190)); g.fillOval(w/3, h/3, h*2/3, h*2/3);
                g.setColor(new Color(255,255,255,190)); g.setFont(new Font("Segoe UI Symbol",Font.BOLD,42)); g.drawString("♫",w/2-18,h/2+14);
                g.setFont(new Font("Segoe UI",Font.BOLD,10)); g.drawString("YOUR DAILY MIX",w/2-43,h-22); g.dispose();
            }
        };
        art.setOpaque(false); art.setPreferredSize(new Dimension(210, 155));
        hero.add(words, BorderLayout.CENTER); hero.add(art, BorderLayout.EAST);
        page.add(hero); page.add(Box.createVerticalStrut(24));

        JPanel sectionHeader = new JPanel(new BorderLayout()); sectionHeader.setOpaque(false);
        JLabel section = new JLabel("Explore your library"); section.setForeground(white); section.setFont(new Font("Segoe UI", Font.BOLD, 21));
        JLabel hint = new JLabel("PICK A CATEGORY  ↗"); hint.setForeground(new Color(155, 132, 177)); hint.setFont(new Font("Segoe UI", Font.BOLD, 10));
        sectionHeader.add(section, BorderLayout.WEST); sectionHeader.add(hint, BorderLayout.EAST); sectionHeader.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        page.add(sectionHeader); page.add(Box.createVerticalStrut(14));
        JPanel cards = new JPanel(new GridLayout(2, 3, 15, 15)); cards.setBackground(bg); cards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 330));
        addFeatureCard(cards, "♫", "Songs", "Your complete track collection", new Color(127, 77, 190), () -> showTable("SONGS"));
        addFeatureCard(cards, "♬", "Artists", "Meet the voices behind the music", new Color(47, 135, 145), () -> showTable("ARTIST"));
        addFeatureCard(cards, "▧", "Albums", "Browse albums and releases", new Color(191, 91, 133), () -> showTable("ALBUM"));
        addFeatureCard(cards, "▤", "Playlists", "Collections for every mood", new Color(194, 133, 61), () -> showTable("PLAYLIST"));
        addFeatureCard(cards, "♙", "Listeners", "Explore registered users", new Color(68, 145, 107), () -> showTable("USER"));
        addFeatureCard(cards, "✦", "Memberships", "Subscription plans and benefits", new Color(91, 109, 194), () -> showTable("SUBSCRIPTION_PLAN"));
        page.add(cards); page.add(Box.createVerticalStrut(18));
        JLabel foot = new JLabel("●  LIVE DATABASE VIEW     •     Your existing MySQL records, presented beautifully");
        foot.setForeground(new Color(135, 126, 151)); foot.setFont(new Font("Segoe UI", Font.PLAIN, 10)); foot.setAlignmentX(Component.LEFT_ALIGNMENT); page.add(foot);
        JScrollPane scroll = new JScrollPane(page); scroll.setBorder(null); scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getViewport().setBackground(bg); scroll.getVerticalScrollBar().setUnitIncrement(18);
        content.add(scroll, BorderLayout.CENTER); content.revalidate(); content.repaint(); setStatus("MelodyStream | Home • Browse your music universe");
    }

    void addFeatureCard(JPanel parent, String symbol, String title, String description, Color accent, Runnable action) {
        JPanel panel = new JPanel(new BorderLayout(0, 0)); panel.setBackground(new Color(28, 24, 38));
        panel.setBorder(BorderFactory.createLineBorder(new Color(54, 43, 68)));
        JPanel art = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics); Graphics2D g=(Graphics2D)graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setPaint(new GradientPaint(0,0,accent.brighter(),getWidth(),getHeight(),new Color(28,23,42))); g.fillRect(0,0,getWidth(),getHeight());
                g.setColor(new Color(255,255,255,22)); g.fillOval(getWidth()-90,-28,105,105); g.fillOval(-22,getHeight()-72,95,95);
                g.setColor(new Color(255,255,255,38)); g.fillRoundRect(18,16,54,54,15,15);
                g.setColor(Color.WHITE); g.setFont(new Font("Segoe UI Symbol",Font.BOLD,31)); g.drawString(symbol,29,53);
                g.dispose();
            }
        };
        art.setPreferredSize(new Dimension(100, 88));
        JLabel pill = new JLabel("  OPEN  ↗  "); pill.setForeground(new Color(233, 216, 255)); pill.setFont(new Font("Segoe UI", Font.BOLD, 9));
        pill.setOpaque(true); pill.setBackground(new Color(45, 32, 59)); pill.setBorder(BorderFactory.createEmptyBorder(6, 5, 6, 5));
        art.add(pill, BorderLayout.EAST);
        JPanel info = new JPanel(); info.setOpaque(false); info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS)); info.setBorder(BorderFactory.createEmptyBorder(13, 14, 14, 14));
        JLabel name = new JLabel(title); name.setForeground(white); name.setFont(new Font("Segoe UI", Font.BOLD, 16)); name.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel desc = new JLabel("<html>"+description+"</html>"); desc.setForeground(new Color(166, 155, 181)); desc.setFont(new Font("Segoe UI", Font.PLAIN, 11)); desc.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton open = new JButton("Browse collection  →"); open.setForeground(new Color(223, 193, 255)); open.setBackground(new Color(43, 31, 56));
        open.setFont(new Font("Segoe UI", Font.BOLD, 10)); open.setBorder(BorderFactory.createEmptyBorder(9, 10, 9, 10)); open.setFocusPainted(false); open.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); open.setAlignmentX(Component.LEFT_ALIGNMENT);
        open.addActionListener(e -> action.run());
        info.add(name); info.add(Box.createVerticalStrut(5)); info.add(desc); info.add(Box.createVerticalStrut(12)); info.add(open);
        panel.add(art, BorderLayout.NORTH); panel.add(info, BorderLayout.CENTER);
        panel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { panel.setBorder(BorderFactory.createLineBorder(new Color(148, 91, 195), 2)); }
            public void mouseExited(java.awt.event.MouseEvent e) { panel.setBorder(BorderFactory.createLineBorder(new Color(54, 43, 68))); }
            public void mouseClicked(java.awt.event.MouseEvent e) { if (e.getSource()==panel) action.run(); }
        });
        parent.add(panel);
    }

    // CREATE A TABLE VIEW

    JScrollPane buildTablePanel() {
        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setBackground(cardColor);
        table.setForeground(new Color(240, 235, 248));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setFillsViewportHeight(true);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(new Color(65, 65, 76));
        table.setSelectionBackground(purple);
        table.setSelectionForeground(Color.WHITE);
        table.setRowHeight(34);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean selected, boolean focus, int row, int column) {
                Component c = super.getTableCellRendererComponent(t, value, selected, focus, row, column);
                c.setForeground(selected ? Color.WHITE : new Color(235, 229, 244));
                c.setBackground(selected ? purpleDark : (row % 2 == 0 ? new Color(35, 31, 46) : new Color(29, 27, 39)));
                setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 10));
                return c;
            }
        });
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        table.getTableHeader().setBackground(new Color(49, 39, 65));
        table.getTableHeader().setForeground(new Color(225, 207, 250));
        table.getTableHeader().setPreferredSize(new Dimension(0, 40));
        table.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, purple));
        table.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 12));

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(cardColor);
        scroll.setBorder(BorderFactory.createLineBorder(borderColor));
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        return scroll;
    }

    void showTable(String tableName) {
        currentTable = tableName;
        content.removeAll();
        content.setLayout(new BorderLayout(0, 14));
        content.setBorder(BorderFactory.createEmptyBorder(4, 2, 8, 2));

        JPanel page = new JPanel(new BorderLayout(0, 14));
        page.setBackground(bg);

        JPanel headingRow = new JPanel(new BorderLayout(12, 0));
        headingRow.setOpaque(false);
        JPanel titleBlock = new JPanel();
        titleBlock.setOpaque(false);
        titleBlock.setLayout(new BoxLayout(titleBlock, BoxLayout.Y_AXIS));
        JLabel eyebrow = new JLabel("YOUR COLLECTION  /  DATABASE LIBRARY");
        eyebrow.setForeground(new Color(177, 133, 225));
        eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 10));
        JLabel heading = new JLabel(prettyTableName(tableName));
        heading.setForeground(white);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 27));
        JLabel subtitle = new JLabel(tableDescription(tableName));
        subtitle.setForeground(muted);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        titleBlock.add(eyebrow); titleBlock.add(Box.createVerticalStrut(5));
        titleBlock.add(heading); titleBlock.add(Box.createVerticalStrut(4)); titleBlock.add(subtitle);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 5));
        actions.setOpaque(false);
        JButton refresh = new JButton("↻  Refresh");
        styleButton(refresh, new Color(48, 40, 63));
        refresh.addActionListener(e -> showTableDataOnly(tableName));
        JButton add = new JButton("＋  Add Record");
        styleButton(add, new Color(105, 62, 151));
        add.addActionListener(e -> addRecord());
        JButton edit = new JButton("✎  Edit Selected");
        styleButton(edit, new Color(65, 91, 133));
        edit.addActionListener(e -> updateRecord());
        JButton delete = new JButton("✕  Delete Selected");
        styleButton(delete, new Color(126, 49, 78));
        delete.addActionListener(e -> deleteRecord());
        actions.add(refresh); actions.add(add); actions.add(edit); actions.add(delete);
        headingRow.add(titleBlock, BorderLayout.WEST); headingRow.add(actions, BorderLayout.EAST);

        JPanel stats = new JPanel(new GridLayout(1, 3, 12, 0));
        stats.setOpaque(false);
        stats.add(makeInfoCard("LIVE DATA", "Connected to MySQL", "●", new Color(89, 194, 151)));
        stats.add(makeInfoCard("CURRENT VIEW", prettyTableName(tableName), "▤", new Color(185, 135, 255)));
        stats.add(makeInfoCard("ACTIONS", "Add · Refresh · Delete", "✦", new Color(239, 151, 195)));

        JPanel toolbar = new JPanel(new BorderLayout(12, 0));
        toolbar.setOpaque(false);
        JTextField filter = new JTextField();
        filter.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        filter.setForeground(white); filter.setCaretColor(purple); filter.setBackground(fieldColor);
        filter.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(borderColor),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)));
        filter.setToolTipText("Type to filter the records shown in this table");
        JLabel searchIcon = new JLabel("⌕  FILTER RECORDS");
        searchIcon.setForeground(new Color(194, 164, 224)); searchIcon.setFont(new Font("Segoe UI", Font.BOLD, 10));
        JPanel filterWrap = new JPanel(new BorderLayout(10, 0)); filterWrap.setOpaque(false);
        filterWrap.add(searchIcon, BorderLayout.WEST); filterWrap.add(filter, BorderLayout.CENTER);
        JLabel live = new JLabel("  ●  LIVE TABLE VIEW  ");
        live.setForeground(new Color(124, 211, 170)); live.setFont(new Font("Segoe UI", Font.BOLD, 10));
        toolbar.add(filterWrap, BorderLayout.CENTER); toolbar.add(live, BorderLayout.EAST);

        JScrollPane data = buildTablePanel();
        JPanel tableCard = new JPanel(new BorderLayout());
        tableCard.setBackground(cardColor);
        tableCard.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(borderColor),
            BorderFactory.createEmptyBorder(1, 1, 1, 1)));
        tableCard.add(data, BorderLayout.CENTER);
        filter.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            void apply() {
                String q = filter.getText().trim().toLowerCase();
                if (table == null) return;
                javax.swing.table.TableRowSorter<DefaultTableModel> sorter =
                    new javax.swing.table.TableRowSorter<>(model);
                table.setRowSorter(sorter);
                if (q.isEmpty()) sorter.setRowFilter(null);
                else sorter.setRowFilter(javax.swing.RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(q)));
            }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { apply(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { apply(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { apply(); }
        });

        JPanel center = new JPanel(new BorderLayout(0, 12)); center.setOpaque(false);
        center.add(stats, BorderLayout.NORTH); center.add(toolbar, BorderLayout.CENTER);
        page.add(headingRow, BorderLayout.NORTH);
        JPanel body = new JPanel(new BorderLayout(0, 14)); body.setOpaque(false);
        JPanel upperContent = new JPanel();
        upperContent.setOpaque(false);
        upperContent.setLayout(new BoxLayout(upperContent, BoxLayout.Y_AXIS));
        upperContent.add(buildCollectionHero(tableName));
        upperContent.add(Box.createVerticalStrut(12));
        upperContent.add(buildCollectionTiles(tableName));
        upperContent.add(Box.createVerticalStrut(12));
        upperContent.add(center);
        body.add(upperContent, BorderLayout.NORTH);
        body.add(tableCard, BorderLayout.CENTER);
        page.add(body, BorderLayout.CENTER);
        JScrollPane pageScroll = new JScrollPane(page);
        pageScroll.setBorder(null);
        pageScroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        pageScroll.getViewport().setBackground(bg);
        pageScroll.getVerticalScrollBar().setUnitIncrement(16);
        content.add(pageScroll, BorderLayout.CENTER);
        content.revalidate(); content.repaint();
        showTableDataOnly(tableName);
    }


    // Decorative collection banner inspired by modern music-streaming interfaces.
    JPanel buildCollectionHero(String tableName) {
        Color a = new Color(91, 43, 128);
        Color b = new Color(39, 42, 78);
        String title = "Your music, your universe";
        String subtitle = "Explore your collection, discover details and manage records in one place.";
        String symbol = "♫";
        if (tableName.equalsIgnoreCase("ARTIST")) {
            a = new Color(32, 111, 128); b = new Color(35, 49, 77);
            title = "Meet the artists behind the sound"; subtitle = "Explore artist profiles and where their music comes from."; symbol = "♬";
        } else if (tableName.equalsIgnoreCase("ALBUM")) {
            a = new Color(148, 56, 105); b = new Color(57, 39, 84);
            title = "Albums worth another listen"; subtitle = "Browse releases and the artists connected to each album."; symbol = "▧";
        } else if (tableName.equalsIgnoreCase("PLAYLIST")) {
            a = new Color(177, 105, 42); b = new Color(75, 42, 73);
            title = "Every mood has a playlist"; subtitle = "Your collections, organised around every kind of moment."; symbol = "☷";
        } else if (tableName.equalsIgnoreCase("USER")) {
            a = new Color(42, 128, 96); b = new Color(33, 48, 73);
            title = "Your listening community"; subtitle = "A clean view of registered listeners and their membership details."; symbol = "♙";
        } else if (tableName.equalsIgnoreCase("SUBSCRIPTION_PLAN")) {
            a = new Color(87, 78, 173); b = new Color(42, 35, 73);
            title = "Choose the vibe that fits"; subtitle = "Review membership tiers and subscription benefits."; symbol = "✦";
        } else if (tableName.equalsIgnoreCase("PLAYLIST_SONG")) {
            a = new Color(75, 75, 95); b = new Color(34, 35, 54);
            title = "Playlist connections"; subtitle = "See how tracks are linked to playlists in your database."; symbol = "☷";
        } else {
            title = "Find your next favourite sound"; subtitle = "Explore tracks, genres, languages and the albums behind them.";
        }
        GradientPanel hero = new GradientPanel(a, b);
        hero.setLayout(new BorderLayout(18, 0));
        hero.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        hero.setPreferredSize(new Dimension(900, 112));
        hero.setMaximumSize(new Dimension(Integer.MAX_VALUE, 112));
        JPanel copy = new JPanel(); copy.setOpaque(false);
        copy.setLayout(new BoxLayout(copy, BoxLayout.Y_AXIS));
        JLabel badge = new JLabel("  ✦  MELODYSTREAM COLLECTION  ");
        badge.setOpaque(true); badge.setBackground(new Color(255,255,255,35));
        badge.setForeground(new Color(246,232,255)); badge.setFont(new Font("Segoe UI", Font.BOLD, 9));
        badge.setBorder(BorderFactory.createEmptyBorder(5, 7, 5, 7)); badge.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel titleLabel = new JLabel(title); titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22)); titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel desc = new JLabel(subtitle); desc.setForeground(new Color(231,220,244));
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 11)); desc.setAlignmentX(Component.LEFT_ALIGNMENT);
        copy.add(badge); copy.add(Box.createVerticalStrut(8)); copy.add(titleLabel); copy.add(Box.createVerticalStrut(4)); copy.add(desc);
        JPanel artwork = new JPanel(new GridBagLayout()); artwork.setOpaque(false); artwork.setPreferredSize(new Dimension(94, 76));
        JLabel icon = new JLabel(symbol, SwingConstants.CENTER); icon.setForeground(Color.WHITE);
        icon.setFont(new Font("Segoe UI Symbol", Font.BOLD, 40)); icon.setOpaque(true);
        icon.setBackground(new Color(255,255,255,35)); icon.setPreferredSize(new Dimension(76,76));
        icon.setBorder(BorderFactory.createLineBorder(new Color(255,255,255,70)));
        artwork.add(icon);
        hero.add(copy, BorderLayout.CENTER); hero.add(artwork, BorderLayout.EAST);
        return hero;
    }

    JPanel buildCollectionTiles(String tableName) {
        JPanel tiles = new JPanel(new GridLayout(1, 3, 10, 0)); tiles.setOpaque(false);
        String[][] info;
        Color[] accents;
        if (tableName.equalsIgnoreCase("ARTIST")) {
            info = new String[][]{{"✦  DISCOVER", "Artist profiles"}, {"◎  ORIGIN", "Country & background"}, {"♫  CREDITS", "Creators in your library"}};
            accents = new Color[]{new Color(67,145,155), new Color(90,111,183), new Color(128,84,170)};
        } else if (tableName.equalsIgnoreCase("ALBUM")) {
            info = new String[][]{{"▧  COLLECTION", "Album catalogue"}, {"♫  ARTISTS", "Linked performers"}, {"◷  RELEASES", "Browse your albums"}};
            accents = new Color[]{new Color(181,82,127), new Color(125,83,181), new Color(77,123,166)};
        } else if (tableName.equalsIgnoreCase("PLAYLIST")) {
            info = new String[][]{{"☷  CURATED", "Your playlists"}, {"♫  TRACKS", "Music for every mood"}, {"✦  PERSONAL", "Made to press play"}};
            accents = new Color[]{new Color(197,133,57), new Color(160,81,137), new Color(83,123,160)};
        } else if (tableName.equalsIgnoreCase("USER")) {
            info = new String[][]{{"♙  LISTENERS", "Registered accounts"}, {"✦  MEMBERSHIP", "Subscription details"}, {"●  COMMUNITY", "Your listener base"}};
            accents = new Color[]{new Color(68,151,117), new Color(106,91,177), new Color(71,128,160)};
        } else if (tableName.equalsIgnoreCase("SUBSCRIPTION_PLAN")) {
            info = new String[][]{{"✦  MEMBERSHIP", "Plan catalogue"}, {"✓  BENEFITS", "Compare plan details"}, {"♛  PREMIUM", "Find the right tier"}};
            accents = new Color[]{new Color(109,91,189), new Color(74,137,144), new Color(183,122,60)};
        } else if (tableName.equalsIgnoreCase("PLAYLIST_SONG")) {
            info = new String[][]{{"☷  PLAYLISTS", "Playlist mapping"}, {"♫  SONGS", "Track relationships"}, {"↔  LINKS", "Connected records"}};
            accents = new Color[]{new Color(91,85,151), new Color(73,127,146), new Color(130,87,156)};
        } else {
            info = new String[][]{{"♫  TRACKS", "Explore your songs"}, {"◉  GENRES", "Find your sound"}, {"✦  DISCOVER", "Your music library"}};
            accents = new Color[]{new Color(126,76,187), new Color(58,139,148), new Color(184,84,135)};
        }
        for (int i=0; i<info.length; i++) {
            JPanel tile = new JPanel(new BorderLayout(10, 0));
            tile.setBackground(new Color(29,25,39));
            tile.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(borderColor), BorderFactory.createEmptyBorder(10,12,10,12)));
            JLabel stripe = new JLabel("  "); stripe.setOpaque(true); stripe.setBackground(accents[i]); stripe.setPreferredSize(new Dimension(5, 34));
            JPanel text = new JPanel(); text.setOpaque(false); text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
            JLabel eyebrow = new JLabel(info[i][0]); eyebrow.setForeground(accents[i].brighter()); eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 9));
            JLabel main = new JLabel(info[i][1]); main.setForeground(white); main.setFont(new Font("Segoe UI", Font.BOLD, 12));
            text.add(eyebrow); text.add(Box.createVerticalStrut(5)); text.add(main);
            tile.add(stripe, BorderLayout.WEST); tile.add(text, BorderLayout.CENTER); tiles.add(tile);
        }
        tiles.setMaximumSize(new Dimension(Integer.MAX_VALUE, 66));
        tiles.setPreferredSize(new Dimension(800, 66));
        return tiles;
    }

    JPanel makeInfoCard(String eyebrowText, String valueText, String symbol, Color accent) {
        JPanel card = new JPanel(new BorderLayout(10, 0));
        card.setBackground(new Color(29, 25, 39));
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(borderColor),
            BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        JLabel icon = new JLabel(symbol, SwingConstants.CENTER);
        icon.setForeground(accent); icon.setFont(new Font("Segoe UI Symbol", Font.BOLD, 22));
        icon.setPreferredSize(new Dimension(32, 32));
        JPanel texts = new JPanel(); texts.setOpaque(false); texts.setLayout(new BoxLayout(texts, BoxLayout.Y_AXIS));
        JLabel eyebrow = new JLabel(eyebrowText); eyebrow.setForeground(new Color(147, 132, 166));
        eyebrow.setFont(new Font("Segoe UI", Font.BOLD, 9));
        JLabel value = new JLabel(valueText); value.setForeground(white);
        value.setFont(new Font("Segoe UI", Font.BOLD, 12));
        texts.add(eyebrow); texts.add(Box.createVerticalStrut(5)); texts.add(value);
        card.add(icon, BorderLayout.WEST); card.add(texts, BorderLayout.CENTER);
        return card;
    }

    String prettyTableName(String name) {
        String spaced = name.replace("_", " ").toLowerCase();
        String[] words = spaced.split(" "); StringBuilder out = new StringBuilder();
        for (String word : words) { if (out.length() > 0) out.append(" "); if (!word.isEmpty()) out.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)); }
        return out.toString();
    }

    String tableDescription(String name) {
        switch (name.toUpperCase()) {
            case "SONGS": return "Browse tracks, genres, languages and album details from your library.";
            case "ARTIST": return "Explore artist profiles and the creators behind your favourite songs.";
            case "ALBUM": return "View album releases and their linked artists.";
            case "PLAYLIST": return "Manage curated collections for every mood.";
            case "USER": return "Review registered listeners and their subscription details.";
            case "SUBSCRIPTION_PLAN": return "View available membership plans and pricing.";
            case "PLAYLIST_SONG": return "Explore the song-to-playlist relationships in your database.";
            default: return "Explore and manage records stored in your MelodyStream database.";
        }
    }

    // READ ACTUAL RECORDS FROM MYSQL

    void showTableDataOnly(String tableName) {
        currentTable = tableName;

        if (model == null) {
            return;
        }

        model.setRowCount(0);
        model.setColumnCount(0);

        try (Connection con = DBConnection.getConnection()) {
            DatabaseMetaData meta = con.getMetaData();
            String actualName = null;

            try (ResultSet rs = meta.getTables(
                    con.getCatalog(), null, "%",
                    new String[]{"TABLE"})) {

                while (rs.next()) {
                    String name = rs.getString("TABLE_NAME");

                    if (name.equalsIgnoreCase(tableName)) {
                        actualName = name;
                        break;
                    }
                }
            }

            if (actualName == null) {
                setStatus("Table not found: " + tableName);
                return;
            }

            String sql = "SELECT * FROM `"
                + actualName.replace("`", "``") + "`";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                ResultSetMetaData md = rs.getMetaData();
                int count = md.getColumnCount();

                ArrayList<Integer> visibleColumns = new ArrayList<>();
                for (int i = 1; i <= count; i++) {
                    // Never show stored passwords in the GUI.
                    if (tableName.equalsIgnoreCase("USER") && md.getColumnLabel(i).equalsIgnoreCase("Password")) continue;
                    visibleColumns.add(i);
                    model.addColumn(md.getColumnLabel(i));
                }

                while (rs.next()) {
                    Object[] row = new Object[visibleColumns.size()];
                    for (int j = 0; j < visibleColumns.size(); j++) row[j] = rs.getObject(visibleColumns.get(j));
                    model.addRow(row);
                }
            }

            setStatus(actualName + " | "
                + model.getRowCount() + " record(s)");

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // SEARCH SONGS

    void showSearch() {
        content.removeAll();
        content.setLayout(new BorderLayout(12, 12));

        JLabel heading = new JLabel("Search Songs");
        heading.setForeground(white);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 23));

        JTextField searchField = new JTextField(25);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        searchField.setForeground(white);
        searchField.setCaretColor(purple);
        searchField.setBackground(fieldColor);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(borderColor),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        JButton searchButton = new JButton("⌕   Search");
        styleButton(searchButton, purpleDark);
        JButton allButton = new JButton("Show all songs");
        styleButton(allButton, new Color(54, 46, 68));

        JPanel searchControls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchControls.setBackground(bg);
        searchControls.add(searchField);
        searchControls.add(searchButton);
        searchControls.add(allButton);

        JPanel top = new JPanel();
        top.setBackground(bg);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.add(heading);
        top.add(Box.createVerticalStrut(10));
        top.add(searchControls);

        JScrollPane data = buildTablePanel();

        content.add(top, BorderLayout.NORTH);
        content.add(data, BorderLayout.CENTER);

        searchButton.addActionListener(
            e -> searchSongs(searchField.getText().trim()));

        searchField.addActionListener(
            e -> searchSongs(searchField.getText().trim()));

        allButton.addActionListener(
            e -> showTable("SONGS"));

        content.revalidate();
        content.repaint();

        showTableDataOnly("SONGS");
    }

    void searchSongs(String keyword) {
        showTableDataOnly("SONGS");

        if (keyword.isEmpty()) {
            return;
        }

        for (int row = model.getRowCount() - 1; row >= 0; row--) {
            boolean match = false;

            for (int col = 0; col < model.getColumnCount(); col++) {
                Object value = model.getValueAt(row, col);

                if (value != null &&
                    value.toString().toLowerCase()
                        .contains(keyword.toLowerCase())) {
                    match = true;
                    break;
                }
            }

            if (!match) {
                model.removeRow(row);
            }
        }

        setStatus("Search results: " + model.getRowCount());
    }

    // ADD A RECORD

    void addRecord() {
        String selectedTable = currentTable;

        if (selectedTable == null) {
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            DatabaseMetaData meta = con.getMetaData();

            ArrayList<String> columns = new ArrayList<>();
            ArrayList<Boolean> autoIncrement = new ArrayList<>();

            try (ResultSet rs = meta.getColumns(
                    con.getCatalog(), null, selectedTable, "%")) {

                while (rs.next()) {
                    String column = rs.getString("COLUMN_NAME");
                    String auto = rs.getString("IS_AUTOINCREMENT");

                    columns.add(column);
                    autoIncrement.add("YES".equalsIgnoreCase(auto));
                }
            }

            ArrayList<String> insertColumns = new ArrayList<>();

            for (int i = 0; i < columns.size(); i++) {
                if (!autoIncrement.get(i)) {
                    insertColumns.add(columns.get(i));
                }
            }

            if (insertColumns.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "No insertable columns were found.");
                return;
            }

            JPanel form = new JPanel(new GridLayout(insertColumns.size(), 2, 10, 10));
            form.setBackground(cardColor);
            form.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

            ArrayList<JTextField> fields = new ArrayList<>();

            for (String column : insertColumns) {
                JLabel fieldLabel = new JLabel(column + ":");
                fieldLabel.setForeground(white);
                form.setBackground(cardColor);
                form.add(fieldLabel);

                JTextField field = new JTextField(18);
                field.setBackground(fieldColor);
                field.setForeground(white);
                field.setCaretColor(purple);
                field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(borderColor), BorderFactory.createEmptyBorder(7, 8, 7, 8)));
                fields.add(field);
                form.add(field);
            }

            int result = JOptionPane.showConfirmDialog(
                this, form, "Add to " + selectedTable,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            StringBuilder sql = new StringBuilder(
                "INSERT INTO `" + selectedTable + "` (");

            StringBuilder values = new StringBuilder(" VALUES (");

            for (int i = 0; i < insertColumns.size(); i++) {
                if (i > 0) {
                    sql.append(", ");
                    values.append(", ");
                }

                sql.append("`").append(
                    insertColumns.get(i).replace("`", "``"))
                    .append("`");

                values.append("?");
            }

            sql.append(")").append(values).append(")");

            try (PreparedStatement ps =
                    con.prepareStatement(sql.toString())) {

                for (int i = 0; i < fields.size(); i++) {
                    String value = fields.get(i).getText().trim();

                    if (value.isEmpty()) {
                        ps.setNull(i + 1, Types.VARCHAR);
                    } else {
                        ps.setString(i + 1, value);
                    }
                }

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                    "Record added successfully.");

                showTableDataOnly(selectedTable);
            }

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // UPDATE SELECTED RECORD. Uses database metadata to find the primary key.
    void updateRecord() {
        if (table == null || table.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Select a record to edit first.");
            return;
        }

        String selectedTable = currentTable;
        int viewRow = table.getSelectedRow();
        int selectedRow = table.convertRowIndexToModel(viewRow);

        try (Connection con = DBConnection.getConnection()) {
            DatabaseMetaData meta = con.getMetaData();
            ArrayList<String> columns = new ArrayList<>();
            ArrayList<String> keys = new ArrayList<>();
            ArrayList<Object> keyValues = new ArrayList<>();

            try (ResultSet rs = meta.getColumns(con.getCatalog(), null, selectedTable, "%")) {
                while (rs.next()) columns.add(rs.getString("COLUMN_NAME"));
            }
            try (ResultSet rs = meta.getPrimaryKeys(con.getCatalog(), null, selectedTable)) {
                while (rs.next()) keys.add(rs.getString("COLUMN_NAME"));
            }
            if (keys.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Cannot edit: no primary key found.");
                return;
            }

            // Capture primary-key values from the selected row before editing.
            for (String key : keys) {
                int index = -1;
                for (int c = 0; c < model.getColumnCount(); c++)
                    if (model.getColumnName(c).equalsIgnoreCase(key)) { index = c; break; }
                if (index < 0) {
                    JOptionPane.showMessageDialog(this, "Primary key column " + key + " is not visible, so editing is unavailable.");
                    return;
                }
                keyValues.add(model.getValueAt(selectedRow, index));
            }

            JPanel form = new JPanel(new GridLayout(0, 2, 10, 8));
            form.setBackground(cardColor);
            form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
            ArrayList<JTextField> fields = new ArrayList<>();
            ArrayList<String> editableColumns = new ArrayList<>();
            for (String column : columns) {
                if (keys.stream().anyMatch(k -> k.equalsIgnoreCase(column))) continue;
                if (selectedTable.equalsIgnoreCase("USER") && column.equalsIgnoreCase("Password")) continue;
                int colIndex = -1;
                for (int c = 0; c < model.getColumnCount(); c++)
                    if (model.getColumnName(c).equalsIgnoreCase(column)) { colIndex = c; break; }
                if (colIndex < 0) continue;
                JLabel label = new JLabel(column);
                label.setForeground(white);
                JTextField field = new JTextField(String.valueOf(model.getValueAt(selectedRow, colIndex) == null ? "" : model.getValueAt(selectedRow, colIndex)), 18);
                field.setBackground(fieldColor); field.setForeground(white); field.setCaretColor(purple);
                field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(borderColor), BorderFactory.createEmptyBorder(7, 8, 7, 8)));
                form.add(label); form.add(field); fields.add(field); editableColumns.add(column);
            }
            JScrollPane formScroll = new JScrollPane(form);
            formScroll.setPreferredSize(new Dimension(520, Math.min(430, Math.max(180, editableColumns.size() * 43))));
            formScroll.setBorder(BorderFactory.createLineBorder(borderColor));
            if (JOptionPane.showConfirmDialog(this, formScroll, "Edit " + prettyTableName(selectedTable), JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) return;

            StringBuilder sql = new StringBuilder("UPDATE `" + selectedTable + "` SET ");
            for (int i = 0; i < editableColumns.size(); i++) {
                if (i > 0) sql.append(", ");
                sql.append("`").append(editableColumns.get(i).replace("`", "``")).append("`=?");
            }
            sql.append(" WHERE ");
            for (int i = 0; i < keys.size(); i++) {
                if (i > 0) sql.append(" AND ");
                sql.append("`").append(keys.get(i).replace("`", "``")).append("` <=> ?");
            }
            try (PreparedStatement ps = con.prepareStatement(sql.toString())) {
                int pos = 1;
                for (JTextField field : fields) {
                    String value = field.getText().trim();
                    if (value.isEmpty()) ps.setNull(pos++, Types.VARCHAR); else ps.setString(pos++, value);
                }
                for (Object keyValue : keyValues) ps.setObject(pos++, keyValue);
                int updated = ps.executeUpdate();
                JOptionPane.showMessageDialog(this, updated > 0 ? "Record updated successfully." : "No changes were saved.");
            }
            showTableDataOnly(selectedTable);
        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // DELETE SELECTED RECORD USING ITS PRIMARY KEY

    void deleteRecord() {
        if (table == null || table.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this,
                "Select a row first.");
            return;
        }

        String selectedTable = currentTable;
        int selectedRow = table.convertRowIndexToModel(table.getSelectedRow());

        try (Connection con = DBConnection.getConnection()) {
            DatabaseMetaData meta = con.getMetaData();
            ArrayList<String> keys = new ArrayList<>();

            try (ResultSet rs = meta.getPrimaryKeys(
                    con.getCatalog(), null, selectedTable)) {

                while (rs.next()) {
                    keys.add(rs.getString("COLUMN_NAME"));
                }
            }

            if (keys.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "This table has no primary key. Delete cancelled.");
                return;
            }

            StringBuilder sql = new StringBuilder(
                "DELETE FROM `" + selectedTable + "` WHERE ");

            for (int i = 0; i < keys.size(); i++) {
                if (i > 0) {
                    sql.append(" AND ");
                }

                sql.append("`")
                    .append(keys.get(i).replace("`", "``"))
                    .append("` <=> ?");
            }

            int answer = JOptionPane.showConfirmDialog(
                this, "Delete this record permanently?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

            if (answer != JOptionPane.YES_OPTION) {
                return;
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sql.toString())) {

                for (int i = 0; i < keys.size(); i++) {
                    int columnIndex = model.findColumn(keys.get(i));
                    Object value = model.getValueAt(
                        selectedRow, columnIndex - 1);

                    ps.setObject(i + 1, value);
                }

                int changed = ps.executeUpdate();

                JOptionPane.showMessageDialog(this,
                    changed > 0 ? "Record deleted successfully."
                                : "No record was deleted.");
            }

            showTableDataOnly(selectedTable);

        } catch (SQLException ex) {
            showError(ex);
        }
    }

    // ERROR HANDLING

    void showError(Exception ex) {
        ex.printStackTrace();

        setStatus("Operation failed");

        JOptionPane.showMessageDialog(
            this, ex.getMessage(),
            "Database Error", JOptionPane.ERROR_MESSAGE);
    }

    // CONSISTENT PREMIUM BUTTON STYLE
    void styleButton(JButton button, Color color) {
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        button.setForeground(Color.WHITE); button.setBackground(color);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12)); button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.brighter()), BorderFactory.createEmptyBorder(9, 15, 9, 15)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); button.setOpaque(true);
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { button.setBackground(color.brighter()); }
            public void mouseExited(java.awt.event.MouseEvent e) { button.setBackground(color); }
        });
    }

    java.awt.Image createLogoImage() {
        java.awt.image.BufferedImage image = new java.awt.image.BufferedImage(64, 64, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(74, 42, 108));
        g.fillRoundRect(2, 2, 60, 60, 18, 18);
        g.setColor(new Color(210, 168, 255));
        g.setFont(new Font("Segoe UI Symbol", Font.BOLD, 38));
        g.drawString("♫", 11, 45);
        g.dispose();
        return image;
    }


    static class GradientPanel extends JPanel {
        Color start, end;
        GradientPanel(Color start, Color end) { this.start=start; this.end=end; setOpaque(false); }
        protected void paintComponent(Graphics graphics) {
            Graphics2D g=(Graphics2D)graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setPaint(new GradientPaint(0,0,start,getWidth(),getHeight(),end));
            g.fillRoundRect(0,0,getWidth(),getHeight(),24,24);
            g.setColor(new Color(255,255,255,18)); g.fillOval(getWidth()-180,-90,240,240);
            g.setColor(new Color(255,255,255,10)); g.fillOval(getWidth()-280,80,190,190);
            g.dispose();
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(
                    UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignored) {
            }

            UIManager.put("Button.foreground", new Color(35, 27, 45));
            UIManager.put("Button.background", new Color(230, 218, 244));
            UIManager.put("OptionPane.background", new Color(31, 28, 42));
            UIManager.put("Panel.background", new Color(31, 28, 42));
            UIManager.put("OptionPane.messageForeground", new Color(245, 243, 250));
            new MelodyStreamGUI();
        });
    }
}

package lostfound.gui;

import lostfound.AppContext;
import lostfound.model.User;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseDashboard extends JFrame {
    protected final AppContext ctx;
    protected final User user;
    protected final JTabbedPane tabs = new JTabbedPane();
    private final List<Refreshable> refreshables = new ArrayList<>();

    public BaseDashboard(AppContext ctx, User user) {
        this.ctx = ctx;
        this.user = user;
        setTitle("Campus Lost & Found — " + user.getDashboardTitle());
        setSize(1000, 640);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(buildHeader(), BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
        add(buildStatusBar(), BorderLayout.SOUTH);
        buildTabs(tabs);
    }

    protected abstract void buildTabs(JTabbedPane tabs);
    protected void register(Refreshable r) { refreshables.add(r); }
    protected void refreshAll() { refreshables.forEach(Refreshable::refresh); }

    private JPanel buildHeader() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(new Color(20, 40, 70));
        p.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        JLabel title = new JLabel("Campus Lost & Found");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        JLabel sub = new JLabel(user.getDashboardTitle() + " — " + user.getName());
        sub.setForeground(new Color(200, 220, 245));
        JPanel left = new JPanel(new GridLayout(2, 1));
        left.setOpaque(false);
        left.add(title); left.add(sub);
        JButton logout = new JButton("Logout");
        logout.addActionListener(e -> {
            ctx.setCurrentUser(null);
            new LoginFrame(ctx).setVisible(true);
            dispose();
        });
        p.add(left, BorderLayout.WEST);
        p.add(logout, BorderLayout.EAST);
        return p;
    }

    private JPanel buildStatusBar() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));
        p.add(new JLabel("Logged in as " + user.getName() + " (" + user.getRole() + ")"));
        return p;
    }
}
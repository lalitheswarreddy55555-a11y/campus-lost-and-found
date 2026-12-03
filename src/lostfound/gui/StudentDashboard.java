package lostfound.gui;

import lostfound.AppContext;
import lostfound.model.User;
import javax.swing.*;

public class StudentDashboard extends BaseDashboard {
    public StudentDashboard(AppContext ctx, User user) { super(ctx, user); }

    @Override
    protected void buildTabs(JTabbedPane tabs) {
        ItemBrowserPanel browse = new ItemBrowserPanel(ctx, false);
        ReportItemPanel report = new ReportItemPanel(ctx, this::refreshAll);
        MyReportsPanel mine = new MyReportsPanel(ctx);
        tabs.addTab("Browse & Search", browse);
        tabs.addTab("Report an item", report);
        tabs.addTab("My Reports & Claims", mine);
        register(browse); register(mine);
    }
}
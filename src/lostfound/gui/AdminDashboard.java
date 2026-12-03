package lostfound.gui;

import lostfound.AppContext;
import lostfound.model.User;
import javax.swing.*;

public class AdminDashboard extends BaseDashboard {
    public AdminDashboard(AppContext ctx, User user) { super(ctx, user); }

    @Override
    protected void buildTabs(JTabbedPane tabs) {
        ItemBrowserPanel browse = new ItemBrowserPanel(ctx, true);
        ClaimsReviewPanel review = new ClaimsReviewPanel(ctx, this::refreshAll);
        AdminOverviewPanel overview = new AdminOverviewPanel(ctx);
        UsersPanel users = new UsersPanel(ctx);
        tabs.addTab("Browse & Search", browse);
        tabs.addTab("Verify claims", review);
        tabs.addTab("Overview & Stats", overview);
        tabs.addTab("Registered users", users);
        register(browse); register(overview);
    }
}

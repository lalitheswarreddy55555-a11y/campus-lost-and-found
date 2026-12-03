package lostfound.gui;

import lostfound.AppContext;
import lostfound.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ClaimsReviewPanel extends JPanel implements Refreshable {
    private final AppContext ctx;
    private final Runnable onRefresh;
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Claim ID","Item","Claimant","Proof","Date"}, 0);
    private final JTable table = new JTable(model);

    public ClaimsReviewPanel(AppContext ctx, Runnable onRefresh) {
        this.ctx = ctx; this.onRefresh = onRefresh;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton approve = new JButton("Approve");
        JButton reject = new JButton("Reject");
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btns.add(approve); btns.add(reject);
        add(btns, BorderLayout.SOUTH);

        approve.addActionListener(e -> act(true));
        reject.addActionListener(e -> act(false));
    }

    private void act(boolean approve) {
        int r = table.getSelectedRow();
        if (r < 0) return;
        String claimId = (String) model.getValueAt(r, 0);
        String remark = JOptionPane.showInputDialog(this, approve ? "Remark (optional):" : "Reason (required):");
        if (!approve && (remark == null || remark.isBlank())) return;
        try {
            if (approve) ctx.claims().approve(claimId, remark == null ? "" : remark);
            else ctx.claims().reject(claimId, remark);
            refresh(); onRefresh.run();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    @Override public void refresh() {
        model.setRowCount(0);
        for (Claim c : ctx.claims().pending()) {
            String item = ctx.dataStore().findItemById(c.getItemId()).map(Item::getName).orElse("?");
            String claimant = ctx.dataStore().getAllUsers().stream()
                    .filter(u -> u.getId().equals(c.getClaimantId()))
                    .map(User::getName).findFirst().orElse("?");
            model.addRow(new Object[]{c.getId(), item, claimant, c.getProof(), c.getClaimDate()});
        }
    }
}
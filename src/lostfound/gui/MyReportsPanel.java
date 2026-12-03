package lostfound.gui;

import lostfound.AppContext;
import lostfound.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MyReportsPanel extends JPanel implements Refreshable {
    private final AppContext ctx;
    private final DefaultTableModel itemModel = new DefaultTableModel(
            new String[]{"ID","Type","Item","Status"}, 0);
    private final DefaultTableModel claimModel = new DefaultTableModel(
            new String[]{"Claim ID","Item","Status","Remark"}, 0);
    private final JTable items = new JTable(itemModel);
    private final JTable claims = new JTable(claimModel);

    public MyReportsPanel(AppContext ctx) {
        this.ctx = ctx;
        setLayout(new GridLayout(2, 1, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel top = new JPanel(new BorderLayout());
        top.add(new JLabel("My reports"), BorderLayout.NORTH);
        top.add(new JScrollPane(items), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(new JLabel("My claims"), BorderLayout.NORTH);
        bottom.add(new JScrollPane(claims), BorderLayout.CENTER);

        JButton close = new JButton("Close selected item");
        close.addActionListener(e -> {
            int r = items.getSelectedRow();
            if (r < 0) return;
            ctx.items().closeItem((String) itemModel.getValueAt(r, 0));
            refresh();
        });
        JPanel south = new JPanel(new FlowLayout(FlowLayout.LEFT));
        south.add(close);
        bottom.add(south, BorderLayout.SOUTH);

        add(top); add(bottom);
    }

    @Override public void refresh() {
        itemModel.setRowCount(0);
        claimModel.setRowCount(0);
        String uid = ctx.getCurrentUser().getId();
        for (Item i : ctx.items().itemsOf(uid))
            itemModel.addRow(new Object[]{i.getId(), i.getType(), i.getName(), i.getStatus()});
        for (Claim c : ctx.claims().claimsOf(uid)) {
            String itemName = ctx.dataStore().findItemById(c.getItemId()).map(Item::getName).orElse("?");
            claimModel.addRow(new Object[]{c.getId(), itemName, c.getStatus(), c.getAdminRemark()});
        }
    }
}
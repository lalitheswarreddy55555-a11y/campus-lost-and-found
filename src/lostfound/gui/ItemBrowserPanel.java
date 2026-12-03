package lostfound.gui;

import lostfound.AppContext;
import lostfound.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ItemBrowserPanel extends JPanel implements Refreshable {
    private final AppContext ctx;
    private final boolean adminMode;
    private final JTextField search = new JTextField(15);
    private final JComboBox<String> typeFilter = new JComboBox<>(new String[]{"All","LOST","FOUND"});
    private final JComboBox<String> catFilter = new JComboBox<>();
    private final JComboBox<String> statusFilter = new JComboBox<>();
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID","Type","Item","Category","Location","Date","Status"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);
    private final JTextArea details = new JTextArea();

    public ItemBrowserPanel(AppContext ctx, boolean adminMode) {
        this.ctx = ctx; this.adminMode = adminMode;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Search:"));
        top.add(search);
        top.add(new JLabel("Type:")); top.add(typeFilter);
        catFilter.addItem("All");
        for (Category c : Category.values()) catFilter.addItem(c.getLabel());
        statusFilter.addItem("All");
        for (ItemStatus s : ItemStatus.values()) statusFilter.addItem(s.getLabel());
        top.add(new JLabel("Category:")); top.add(catFilter);
        top.add(new JLabel("Status:")); top.add(statusFilter);
        JButton clear = new JButton("Clear");
        clear.addActionListener(e -> {
            search.setText(""); typeFilter.setSelectedIndex(0);
            catFilter.setSelectedIndex(0); statusFilter.setSelectedIndex(0); refresh();
        });
        top.add(clear);
        add(top, BorderLayout.NORTH);

        details.setEditable(false);
        JScrollPane tableScroll = new JScrollPane(table);
        JScrollPane detailScroll = new JScrollPane(details);
        detailScroll.setPreferredSize(new Dimension(280, 0));
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, tableScroll, detailScroll);
        split.setDividerLocation(620);
        add(split, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton matches = new JButton("Find possible matches");
        JButton claim = new JButton("Claim this item");
        JButton deleteBtn = new JButton("Delete (admin)");
        actions.add(matches);
        if (!adminMode) actions.add(claim);
        if (adminMode) actions.add(deleteBtn);
        add(actions, BorderLayout.SOUTH);

        search.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { refresh(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { refresh(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { refresh(); }
        });
        typeFilter.addActionListener(e -> refresh());
        catFilter.addActionListener(e -> refresh());
        statusFilter.addActionListener(e -> refresh());
        table.getSelectionModel().addListSelectionListener(e -> showDetails());
        claim.addActionListener(e -> doClaim());
        matches.addActionListener(e -> doMatches());
        deleteBtn.addActionListener(e -> doDelete());
        refresh();
    }

    private Item selected() {
        int r = table.getSelectedRow();
        if (r < 0) return null;
        String id = (String) model.getValueAt(r, 0);
        return ctx.dataStore().findItemById(id).orElse(null);
    }

    private void showDetails() {
        Item i = selected();
        if (i == null) { details.setText(""); return; }
        details.setText(i.getName() + " (" + i.getId() + ")\n" +
                i.getType() + " ITEM\n\n" +
                "Category: " + i.getCategory() + "\n" +
                "Location: " + i.getLocation() + "\n" +
                "Date: " + i.getDate() + "\n" +
                "Status: " + i.getStatus() + "\n" +
                i.getExtraDetail() + "\n\n" +
                "Description:\n" + i.getDescription());
    }

    private void doClaim() {
        Item i = selected();
        if (i == null) { JOptionPane.showMessageDialog(this, "Select an item first."); return; }
        new ClaimDialog(SwingUtilities.getWindowAncestor(this), ctx, i, this::refresh).setVisible(true);
    }

    private void doMatches() {
        Item i = selected();
        if (!(i instanceof LostItem)) {
            JOptionPane.showMessageDialog(this, "Select a LOST item first."); return;
        }
        List<Item> m = ctx.items().findMatches(i);
        StringBuilder sb = new StringBuilder(m.size() + " possible match(es):\n\n");
        m.forEach(x -> sb.append(x.toReportLine()).append("\n"));
        if (m.isEmpty()) sb.append("(none)");
        JTextArea ta = new JTextArea(sb.toString());
        ta.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(ta), "Matches", JOptionPane.INFORMATION_MESSAGE);
    }

    private void doDelete() {
        Item i = selected();
        if (i == null) return;
        int ok = JOptionPane.showConfirmDialog(this, "Delete " + i.getId() + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) { ctx.dataStore().deleteItem(i.getId()); refresh(); }
    }

    @Override public void refresh() {
        model.setRowCount(0);
        String kw = search.getText().trim();
        String type = (String) typeFilter.getSelectedItem();
        Category catEnum = catFilter.getSelectedIndex() <= 0 ? null
                : Category.values()[catFilter.getSelectedIndex() - 1];
        ItemStatus statEnum = statusFilter.getSelectedIndex() <= 0 ? null
                : ItemStatus.values()[statusFilter.getSelectedIndex() - 1];
        for (Item i : ctx.items().search(kw, type, catEnum, statEnum)) {
            model.addRow(new Object[]{i.getId(), i.getType(), i.getName(),
                    i.getCategory(), i.getLocation(), i.getDate(), i.getStatus()});
        }
    }
}
package lostfound.gui;

import lostfound.AppContext;
import lostfound.model.*;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;

public class AdminOverviewPanel extends JPanel implements Refreshable {
    private final AppContext ctx;
    private final JLabel stats = new JLabel();
    private final JTextArea log = new JTextArea();

    public AdminOverviewPanel(AppContext ctx) {
        this.ctx = ctx;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        stats.setFont(new Font("SansSerif", Font.BOLD, 14));
        add(stats, BorderLayout.NORTH);
        log.setEditable(false);
        add(new JScrollPane(log), BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton txt = new JButton("Export items to TXT");
        JButton csv = new JButton("Export claims to CSV");
        btns.add(txt); btns.add(csv);
        add(btns, BorderLayout.SOUTH);

        txt.addActionListener(e -> export(true));
        csv.addActionListener(e -> export(false));
    }

    @Override public void refresh() {
        long total = ctx.dataStore().getAllItems().size();
        long lost = ctx.dataStore().getAllItems().stream().filter(i -> i instanceof LostItem).count();
        long found = total - lost;
        long users = ctx.dataStore().getAllUsers().size();
        long pending = ctx.claims().pending().size();
        long returned = ctx.dataStore().getAllItems().stream()
                .filter(i -> i.getStatus() == ItemStatus.RETURNED).count();
        stats.setText(String.format(
                "Users: %d   |   Items: %d (Lost: %d, Found: %d)   |   Pending claims: %d   |   Returned: %d",
                users, total, lost, found, pending, returned));

        try {
            File f = new File("data/activity_log.txt");
            if (f.exists()) {
                String[] lines = new String(Files.readAllBytes(f.toPath())).split("\n");
                int start = Math.max(0, lines.length - 60);
                StringBuilder sb = new StringBuilder();
                for (int i = start; i < lines.length; i++) sb.append(lines[i]).append("\n");
                log.setText(sb.toString());
            } else log.setText("(no activity yet)");
        } catch (Exception ignored) { }
    }

    private void export(boolean txt) {
        try {
            File f = new File(txt ? "data/items_report.txt" : "data/claims_report.csv");
            if (txt) lostfound.util.ReportExporter.exportText(f, "All items", ctx.dataStore().getAllItems());
            else lostfound.util.ReportExporter.exportCsv(f, ctx.dataStore().getAllClaims());
            JOptionPane.showMessageDialog(this, "Saved " + f.getAbsolutePath());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
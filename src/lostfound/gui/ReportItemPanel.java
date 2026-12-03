package lostfound.gui;

import lostfound.AppContext;
import lostfound.model.Category;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class ReportItemPanel extends JPanel {
    private final AppContext ctx;
    private final Runnable onRefresh;
    private final JRadioButton lost = new JRadioButton("LOST", true);
    private final JRadioButton found = new JRadioButton("FOUND");
    private final JTextField name = new JTextField();
    private final JTextArea desc = new JTextArea(3, 20);
    private final JComboBox<Category> cat = new JComboBox<>(Category.values());
    private final JTextField loc = new JTextField();
    private final JTextField date = new JTextField(LocalDate.now().toString());
    private final JTextField extra = new JTextField();

    public ReportItemPanel(AppContext ctx, Runnable onRefresh) {
        this.ctx = ctx; this.onRefresh = onRefresh;
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6); g.fill = GridBagConstraints.HORIZONTAL;

        ButtonGroup bg = new ButtonGroup(); bg.add(lost); bg.add(found);
        JPanel type = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        type.add(lost); type.add(found);

        int r = 0;
        addField(g, r++, "Report type:", type);
        addField(g, r++, "Item name:", name);
        addField(g, r++, "Category:", cat);
        addField(g, r++, "Description:", new JScrollPane(desc));
        addField(g, r++, "Where:", loc);
        addField(g, r++, "Date (YYYY-MM-DD):", date);
        addField(g, r++, "Reward / Kept at:", extra);

        JButton submit = new JButton("Submit report");
        JButton clear = new JButton("Clear form");
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btns.add(submit); btns.add(clear);
        g.gridx = 0; g.gridy = r; g.gridwidth = 2; add(btns, g);

        submit.addActionListener(e -> submit());
        clear.addActionListener(e -> {
            name.setText(""); desc.setText(""); loc.setText("");
            extra.setText(""); date.setText(LocalDate.now().toString());
        });
    }

    private void addField(GridBagConstraints g, int row, String label, JComponent field) {
        g.gridwidth = 1;
        g.gridx = 0; g.gridy = row; add(new JLabel(label), g);
        g.gridx = 1; add(field, g);
    }

    private void submit() {
        try {
            if (lost.isSelected()) {
                double reward = 0;
                if (!extra.getText().isBlank()) reward = Double.parseDouble(extra.getText());
                ctx.items().reportLost(name.getText(), desc.getText(),
                        (Category) cat.getSelectedItem(), loc.getText(),
                        date.getText(), ctx.getCurrentUser().getId(), reward);
            } else {
                ctx.items().reportFound(name.getText(), desc.getText(),
                        (Category) cat.getSelectedItem(), loc.getText(),
                        date.getText(), ctx.getCurrentUser().getId(), extra.getText());
            }
            JOptionPane.showMessageDialog(this, "Report submitted.");
            onRefresh.run();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
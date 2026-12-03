package lostfound.gui;

import lostfound.AppContext;
import lostfound.model.Item;
import javax.swing.*;
import java.awt.*;

public class ClaimDialog extends JDialog {
    public ClaimDialog(Window parent, AppContext ctx, Item item, Runnable onDone) {
        super(parent, "Claim item", ModalityType.APPLICATION_MODAL);
        setSize(520, 400);
        setLocationRelativeTo(parent);

        JTextArea proof = new JTextArea(6, 40);
        proof.setLineWrap(true);
        proof.setText("Describe something only the real owner would know " +
                "(contents, marks, serial number, etc.). Minimum 15 characters.");

        JButton cancel = new JButton("Cancel");
        JButton submit = new JButton("Submit claim");

        JPanel top = new JPanel(new GridLayout(3, 1));
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        top.add(new JLabel(item.getName() + " (" + item.getType() + ", " + item.getCategory() + ")"));
        top.add(new JLabel("Found at: " + item.getLocation() + " on " + item.getDate()));
        top.add(new JLabel(item.getExtraDetail()));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancel); buttons.add(submit);

        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(proof), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        cancel.addActionListener(e -> dispose());
        submit.addActionListener(e -> {
            try {
                ctx.claims().submit(item.getId(), ctx.getCurrentUser().getId(), proof.getText());
                JOptionPane.showMessageDialog(this, "Claim submitted for admin review.");
                onDone.run();
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
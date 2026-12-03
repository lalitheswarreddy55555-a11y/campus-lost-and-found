package lostfound.gui;

import lostfound.AppContext;
import lostfound.model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UsersPanel extends JPanel {
    public UsersPanel(AppContext ctx) {
        setLayout(new BorderLayout());
        DefaultTableModel m = new DefaultTableModel(
                new String[]{"ID","Name","Email","Role","Phone","Extra"}, 0);
        for (User u : ctx.dataStore().getAllUsers())
            m.addRow(new Object[]{u.getId(), u.getName(), u.getEmail(),
                    u.getRole(), u.getPhone(), u.getExtraInfo()});
        add(new JScrollPane(new JTable(m)), BorderLayout.CENTER);
    }
}
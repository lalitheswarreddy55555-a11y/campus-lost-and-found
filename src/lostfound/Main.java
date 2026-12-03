package lostfound;

import lostfound.gui.LoginFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppContext ctx = new AppContext();
            new LoginFrame(ctx).setVisible(true);
        });
    }
}
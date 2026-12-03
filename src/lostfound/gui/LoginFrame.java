package lostfound.gui;

import lostfound.AppContext;
import lostfound.model.Admin;
import lostfound.model.User;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final AppContext ctx;
    private final JTextField emailField = new JTextField(20);
    private final JPasswordField passField = new JPasswordField(20);

    public LoginFrame(AppContext ctx) {
        this.ctx = ctx;
        setTitle("Campus Lost & Found - Sign in");
        setSize(760, 440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel left = new JPanel();
        left.setBackground(new Color(20, 40, 70));
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(BorderFactory.createEmptyBorder(70, 35, 70, 35));
        JLabel t1 = new JLabel("Campus Lost & Found");
        t1.setForeground(Color.WHITE);
        t1.setFont(new Font("SansSerif", Font.BOLD, 26));
        JLabel t2 = new JLabel("<html>Report it. Find it. Claim it.<br><br>One place for every lost item on campus.</html>");
        t2.setForeground(new Color(180, 210, 240));
        left.add(t1); left.add(Box.createVerticalStrut(20)); left.add(t2);

        JPanel right = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 8, 8, 8); g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        JLabel signin = new JLabel("Sign in");
        signin.setFont(new Font("SansSerif", Font.BOLD, 20));
        right.add(signin, g);

        g.gridy++; g.gridwidth = 2;
        right.add(new JLabel("Use your campus e-mail address"), g);

        g.gridy++; g.gridwidth = 1; g.gridx = 0;
        right.add(new JLabel("E-mail"), g);
        g.gridx = 1; right.add(emailField, g);

        g.gridy++; g.gridx = 0;
        right.add(new JLabel("Password"), g);
        g.gridx = 1; right.add(passField, g);

        g.gridy++; g.gridx = 0; g.gridwidth = 2;
        JButton login = new JButton("Login");
        login.setBackground(new Color(20, 40, 70));
        login.setForeground(Color.WHITE);
        login.setOpaque(true);
        right.add(login, g);

        g.gridy++;
        JButton register = new JButton("New student? Create an account");
        right.add(register, g);

        g.gridy++;
        right.add(new JLabel("<html><small>Demo:<br>admin@campus.edu / Admin@123<br>rachit@campus.edu / Student@123</small></html>"), g);

        login.addActionListener(e -> doLogin());
        passField.addActionListener(e -> doLogin());
        register.addActionListener(e -> new RegisterDialog(this, ctx).setVisible(true));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setDividerLocation(340);
        split.setDividerSize(0);
        add(split);
    }

    private void doLogin() {
        try {
            User u = ctx.auth().login(emailField.getText().trim(), new String(passField.getPassword()));
            ctx.setCurrentUser(u);
            BaseDashboard dash = (u instanceof Admin)
                    ? new AdminDashboard(ctx, u)
                    : new StudentDashboard(ctx, u);
            dash.setVisible(true);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Login failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
package lostfound.gui;

import lostfound.AppContext;
import javax.swing.*;
import java.awt.*;

public class RegisterDialog extends JDialog {
    public RegisterDialog(JFrame parent, AppContext ctx) {
        super(parent, "Register as a student", true);
        setSize(440, 400);
        setLocationRelativeTo(parent);
        JPanel p = new JPanel(new GridLayout(0, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JTextField name = new JTextField(), email = new JTextField(),
                phone = new JTextField(), roll = new JTextField();
        JPasswordField pass = new JPasswordField(), confirm = new JPasswordField();

        p.add(new JLabel("Full name"));        p.add(name);
        p.add(new JLabel("Campus e-mail"));    p.add(email);
        p.add(new JLabel("Phone"));            p.add(phone);
        p.add(new JLabel("Roll number"));      p.add(roll);
        p.add(new JLabel("Password"));         p.add(pass);
        p.add(new JLabel("Confirm password")); p.add(confirm);

        JButton create = new JButton("Create account");
        JButton cancel = new JButton("Cancel");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancel); buttons.add(create);

        setLayout(new BorderLayout());
        add(p, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        cancel.addActionListener(e -> dispose());
        create.addActionListener(e -> {
            try {
                if (!new String(pass.getPassword()).equals(new String(confirm.getPassword())))
                    throw new Exception("Passwords do not match.");
                ctx.auth().registerStudent(name.getText(), email.getText(), phone.getText(),
                        roll.getText(), new String(pass.getPassword()));
                JOptionPane.showMessageDialog(this, "Account created. You can now log in.");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ForgetPassword extends JFrame implements ActionListener {

    JTextField usernameField;
    JPasswordField newPasswordField, confirmPasswordField;
    JButton continueButton, cancelButton;

    ForgetPassword () {

        super("Forget Password");

        GradientPanel background = new GradientPanel();
        background.setLayout(null);
        this.setContentPane(background);
        this.setBounds(450, 200, 900, 400);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("travel/management/system/icons/forgotpassword1.png"));
        Image i2 = i1.getImage().getScaledInstance(160, 160, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l6 = new JLabel(i3);
        l6.setBounds(640, 100, 160, 160);
        this.add(l6);

        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBounds(40, 40, 520, 300);
        p.setOpaque(false);
        this.add(p);

        JLabel header = new JLabel("Reset Password");
        header.setBounds(240, 10, 200, 30);
        header.setFont(new Font("Tahoma", Font.BOLD, 18));
        p.add(header);

        JLabel l1 = new JLabel("Username");
        l1.setBounds(40, 60, 150, 25);
        l1.setFont(new Font("Tahoma", Font.BOLD, 14));
        p.add(l1);

        usernameField = new JTextField();
        usernameField.setBounds(210, 60, 210, 30);
        usernameField.setBorder(BorderFactory.createEmptyBorder());
        p.add(usernameField);

        JLabel l2 = new JLabel("New Password");
        l2.setBounds(40, 110, 150, 25);
        l2.setFont(new Font("Tahoma", Font.BOLD, 14));
        p.add(l2);

        newPasswordField = new JPasswordField();
        newPasswordField.setBounds(210, 110, 210, 30);
        newPasswordField.setBorder(BorderFactory.createEmptyBorder());
        p.add(newPasswordField);

        JLabel l3 = new JLabel("Confirm Password");
        l3.setBounds(40, 160, 150, 25);
        l3.setFont(new Font("Tahoma", Font.BOLD, 14));
        p.add(l3);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(210, 160, 210, 30);
        confirmPasswordField.setBorder(BorderFactory.createEmptyBorder());
        p.add(confirmPasswordField);

        continueButton = new JButton("Continue");
        continueButton.setBounds(150, 215, 110, 30);
        continueButton.setBackground(Color.DARK_GRAY);
        continueButton.setForeground(Color.WHITE);
        continueButton.addActionListener(this);
        p.add(continueButton);

        cancelButton = new JButton("Cancel");
        cancelButton.setBounds(280, 215, 110, 30);
        cancelButton.setBackground(Color.WHITE);
        cancelButton.setForeground(Color.DARK_GRAY);
        cancelButton.addActionListener(this);
        p.add(cancelButton);
    }

    public void actionPerformed (ActionEvent ae) {

        if (ae.getSource() == continueButton) {
            Conn c = new Conn();
            String username = usernameField.getText().trim();
            String newPassword = new String(newPasswordField.getPassword()).trim();
            String confirmPassword = new String(confirmPasswordField.getPassword()).trim();

            if (username.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            if (!newPassword.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, "Passwords do not match.");
                return;
            }

            try {
                String findUserSql = "SELECT username FROM account WHERE username = '" + username + "'";
                ResultSet rs = c.s.executeQuery(findUserSql);

                if (!rs.next()) {
                    JOptionPane.showMessageDialog(this, "Username not found.");
                    return;
                }

                String updateSql = "UPDATE account SET password = '" + newPassword + "' WHERE username = '" + username + "'";
                int updated = c.s.executeUpdate(updateSql);

                if (updated > 0) {
                    JOptionPane.showMessageDialog(this, "Password updated. Please login again.");
                    this.setVisible(false);
                    new Login().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Unable to update password. Try again.");
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Something Went Wrong: " + e.getMessage());
            }

        } else if (ae.getSource() == cancelButton) {
            this.setVisible(false);
            new Login().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new ForgetPassword().setVisible(true);
    }

    // Gradient background matching loading theme.
    static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color start = new Color(102, 124, 255);
            Color end = new Color(146, 97, 205);
            GradientPaint gp = new GradientPaint(0, 0, start, getWidth(), getHeight(), end);
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}

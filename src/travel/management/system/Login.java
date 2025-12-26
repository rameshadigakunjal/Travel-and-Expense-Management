package travel.management.system;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JButton b1, b2, b3;
    JTextField t1;
    JPasswordField t2;

    Login () {

        super("Login");

        GradientPanel background = new GradientPanel();
        background.setLayout(null);
        this.setContentPane(background);
        this.setBounds(450, 200, 900, 400);

        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBounds(0, 0, 400, 400);
        p1.setOpaque(false);
        this.add(p1);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("travel/management/system/icons/login.png"));
        Image i2 = i1.getImage().getScaledInstance(200, 200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l1 = new JLabel(i3);
        l1.setBounds(90, 80, 200, 200);
        p1.add(l1);

        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBounds(400, 30, 450, 300);
        this.add(p2);

        JLabel l2 = new JLabel("Username");
        l2.setBounds(60, 20, 100, 25);
        l2.setFont(new Font("SAN_SERIF", Font.PLAIN, 20));
        p2.add(l2);

        t1 = new JTextField();
        t1.setBounds(60, 50, 300, 30);
        t1.setBorder(BorderFactory.createEmptyBorder());
        p2.add(t1);

        JLabel l3 = new JLabel("Password");
        l3.setBounds(60, 110, 100, 25);
        l3.setFont(new Font("SAN_SERIF", Font.PLAIN, 20));
        p2.add(l3);

        t2 = new JPasswordField();
        t2.setBounds(60, 150, 300, 30);
        t2.setBorder(BorderFactory.createEmptyBorder());
        p2.add(t2);

        b1 = new JButton("Login");
        b1.setBounds(60, 200, 130, 30);
        b1.setBackground(new Color(133, 193, 233));
        b1.setBorder(BorderFactory.createEmptyBorder());
        b1.addActionListener(this);
        p2.add(b1);

        b2 = new JButton("Sign Up");
        b2.setBounds(230, 200, 130, 30);
        b2.setBackground(Color.WHITE);
        b2.setForeground(new Color(133, 193, 233));
        b2.setBorder(new LineBorder(new Color(133, 193, 233)));
        b2.addActionListener(this);
        p2.add(b2);

        b3 = new JButton("Forget Password");
        b3.setBounds(130, 250, 160, 30);
        b3.setBackground(Color.WHITE);
        b3.setForeground(new Color(133, 193, 233));
        b3.setBorder(new LineBorder(new Color(133, 193, 233)));
        b3.addActionListener(this);
        p2.add(b3);

        // Allow pressing Enter to trigger Login
        this.getRootPane().setDefaultButton(b1);

        JLabel l4 = new JLabel("Trouble Logging...");
        l4.setBounds(300, 250, 120, 20);
        l4.setForeground(Color.RED);
        p2.add(l4);

        this.setVisible(true);
    }

    public void actionPerformed (ActionEvent ae) {

        if (ae.getSource() == b1) {
            try {
                String username = t1.getText().trim();
                String password = String.valueOf(t2.getPassword());

                if (username.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter username");
                    return;
                }
                if (password.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter password");
                    return;
                }

                String sql = "SELECT * FROM account WHERE username = '"+username+"' AND password = '"+password+"'";
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(sql);
                if (rs.next()) {
                    this.setVisible(false);
                    new Loading(username).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Login");
                }

            } catch (Exception e) {
                e.getMessage();
            }
        } else if (ae.getSource() == b2) {
            this.setVisible(false);
            new SignUp().setVisible(true);
        } else if (ae.getSource() == b3) {
            this.setVisible(false);
            new ForgetPassword().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Login();
    }

    // Shared gradient background similar to loading screen.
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

package travel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Logout extends JFrame implements ActionListener {

    private final JFrame parent;
    private final JButton confirm;
    private final JButton cancel;

    public Logout(JFrame parent) {
        this.parent = parent;

        setTitle("Logout");
        setBounds(600, 300, 300, 180);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setResizable(false);

        JLabel prompt = new JLabel("Are you sure you want to logout?");
        prompt.setBounds(30, 20, 240, 25);
        add(prompt);

        confirm = new JButton("Logout");
        confirm.setBackground(Color.BLACK);
        confirm.setForeground(Color.WHITE);
        confirm.setBounds(40, 70, 90, 30);
        confirm.addActionListener(this);
        add(confirm);

        cancel = new JButton("Cancel");
        cancel.setBackground(Color.GRAY);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(160, 70, 90, 30);
        cancel.addActionListener(this);
        add(cancel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == confirm) {
            if (parent != null) {
                parent.setVisible(false);
                parent.dispose();
            }
            this.setVisible(false);
            this.dispose();
            new Login().setVisible(true);
        } else if (e.getSource() == cancel) {
            this.setVisible(false);
            this.dispose();
        }
    }

    public static void main(String[] args) {
        new Logout(null).setVisible(true);
    }
}

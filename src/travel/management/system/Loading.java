package travel.management.system;

import javax.swing.*;
import java.awt.*;

public class Loading extends JFrame implements Runnable {

    JProgressBar progressBar;
    Thread t;
    String username;
    RingIndicator ringIndicator;

    public void run () {
        try {
            for (int i = 1; i <= 101; i++) {
                int max = progressBar.getMaximum();
                int curr = progressBar.getValue();
                if (curr < max) {
                    int next = progressBar.getValue() + 1;
                    progressBar.setValue(next);
                    ringIndicator.setProgress(next);
                } else {
                    i = 101;
                    this.setVisible(false);
                    new Dashboard(username).setVisible(true);
                }
                Thread.sleep(50);
            }

        } catch (Exception e) {
            e.getMessage();
        }
    }

    Loading (String user) {

        this.username = user;
        t = new Thread(this);

        this.setSize(720, 460);
        this.setUndecorated(true);
        this.setLocationRelativeTo(null);

        GradientPanel background = new GradientPanel();
        background.setLayout(null);
        this.setContentPane(background);

        ringIndicator = new RingIndicator();
        ringIndicator.setBounds(310, 40, 100, 100);
        background.add(ringIndicator);

        JLabel title = new JLabel("Welcome Back!");
        title.setBounds(0, 150, 720, 40);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        background.add(title);

        JLabel subtitle = new JLabel("Setting up your workspace");
        subtitle.setBounds(0, 190, 720, 25);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        subtitle.setForeground(new Color(225, 225, 240));
        background.add(subtitle);

        JLabel dots = new JLabel(".   .   .");
        dots.setBounds(0, 225, 720, 25);
        dots.setHorizontalAlignment(SwingConstants.CENTER);
        dots.setFont(new Font("SansSerif", Font.BOLD, 18));
        dots.setForeground(new Color(225, 225, 240));
        background.add(dots);

        progressBar = new JProgressBar();
        progressBar.setBounds(110, 280, 500, 8);
        progressBar.setForeground(new Color(230, 230, 255));
        progressBar.setBackground(new Color(140, 120, 200));
        progressBar.setBorderPainted(false);
        progressBar.setStringPainted(false);
        background.add(progressBar);

        JLabel welcomeUser = new JLabel("Welcome " + username);
        welcomeUser.setBounds(0, 320, 720, 25);
        welcomeUser.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeUser.setFont(new Font("SansSerif", Font.PLAIN, 14));
        welcomeUser.setForeground(new Color(225, 225, 240));
        background.add(welcomeUser);

        t.start();
    }

    public static void main(String[] args) {
        new Loading("Anonymous").setVisible(true);
    }

    // Simple gradient background panel for the loading screen.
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

    // Circular progress indicator synchronized with the bar.
    static class RingIndicator extends JComponent {
        private int progress;

        void setProgress(int progress) {
            this.progress = progress;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int size = Math.min(getWidth(), getHeight()) - 8;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;

            g2.setStroke(new BasicStroke(6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(255, 255, 255, 60));
            g2.drawOval(x, y, size, size);

            g2.setColor(new Color(255, 255, 255, 200));
            float angle = (progress % 100) * 3.6f;
            g2.drawArc(x, y, size, size, 90, -Math.round(angle));
        }
    }
}

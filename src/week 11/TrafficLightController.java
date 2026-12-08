import java.awt.*;
import javax.swing.*;

public class TrafficLightController extends JPanel {
    private final Color[] colors = {Color.RED, Color.YELLOW, Color.GREEN};
    private final int[] durations = {10, 3, 7};
    private int active;
    private int elapsed;
    private final Timer timer = new Timer(1000, event -> tick());

    private void tick() {
        elapsed++;
        if (elapsed == durations[active]) {
            active = (active + 1) % colors.length;
            elapsed = 0;
            repaint();
        }
    }

    private void restart() {
        active = 0;
        elapsed = 0;
        timer.restart();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int x = (getWidth() - 80) / 2;
        int y = (getHeight() - 200) / 2;
        g.setColor(Color.BLACK);
        g.fillRoundRect(x, y, 80, 200, 16, 16);
        for (int i = 0; i < colors.length; i++) {
            g.setColor(i == active ? colors[i] : Color.DARK_GRAY);
            g.fillOval(x + 15, y + 15 + i * 60, 50, 50);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Traffic Light Controller");
            TrafficLightController signal = new TrafficLightController();
            signal.setPreferredSize(new Dimension(260, 240));
            JButton restart = new JButton("Restart");
            restart.addActionListener(event -> signal.restart());
            frame.add(signal, BorderLayout.CENTER);
            frame.add(restart, BorderLayout.SOUTH);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            signal.restart();
        });
    }
}

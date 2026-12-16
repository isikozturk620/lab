import javax.swing.*;
import java.awt.*;

public class Stopwatch extends JFrame {
    int seconds = 0, count = 0;
    JLabel time = new JLabel("00:00", JLabel.CENTER);
    JTextArea records = new JTextArea();
    JButton start = new JButton("Start"), stop = new JButton("Stop"),
            record = new JButton("Record"), restart = new JButton("Restart");
    Timer timer = new Timer(1000, e -> {
        seconds++;
        time.setText(String.format("%02d:%02d", seconds / 60, seconds % 60));
    });
    public Stopwatch() {
        setTitle("Stopwatch");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        time.setFont(new Font("Arial", Font.BOLD, 40));
        JPanel buttons = new JPanel(new GridLayout(2, 2));
        buttons.add(start); buttons.add(stop);
        buttons.add(record); buttons.add(restart);
        JPanel top = new JPanel(new BorderLayout());
        top.add(time, BorderLayout.NORTH);
        top.add(buttons, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(records), BorderLayout.CENTER);
        records.setEditable(false);
        start.addActionListener(e -> timer.start());
        stop.addActionListener(e -> timer.stop());
        record.addActionListener(e -> records.append(++count + " " + time.getText() + "\n"));
        restart.addActionListener(e -> {
            seconds = 0;
            count = 0;
            time.setText("00:00");
            records.setText("");
            timer.restart();
        });
        setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Stopwatch::new);
    }
}

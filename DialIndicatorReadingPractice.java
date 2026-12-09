import javax.swing.*;
import java.awt.*;

public class DialIndicatorReadingPractice extends JFrame {
    private double targetMeasurement = 4.25; // mm
    private JTextField inputField;
    private JLabel statusLabel;

    public DialIndicatorReadingPractice() {
        setTitle("Dial Indicator Reading Practice [Java Swing]");
        setSize(840, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(new Color(240, 244, 248));
        setLayout(new BorderLayout());

        buildUI();
    }

    private void buildUI() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(240, 244, 248));
        header.setBorder(BorderFactory.createEmptyBorder(16, 20, 10, 20));

        JLabel title = new JLabel("Dial Indicator Reading Practice");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(new Color(30, 41, 59));

        JLabel subtitle = new JLabel("Inspect the mechanical gauge reading and enter the corresponding measurement.");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(100, 116, 139));

        JPanel box = new JPanel(new GridLayout(2, 1, 0, 2));
        box.setBackground(new Color(240, 244, 248));
        box.add(title);
        box.add(subtitle);
        header.add(box, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(3, 1, 12, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel gaugeView = new JLabel("[Simulated Dial Gauge Face: Pointer at 4.25mm]", JLabel.CENTER);
        gaugeView.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gaugeView.setForeground(new Color(30, 41, 59));
        panel.add(gaugeView);

        JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        inputRow.setBackground(Color.WHITE);
        inputRow.add(new JLabel("Enter Reading (mm):"));
        inputField = new JTextField(8);
        inputRow.add(inputField);

        JButton checkBtn = new JButton("Verify Measurement");
        checkBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        checkBtn.setBackground(new Color(59, 130, 246));
        checkBtn.setForeground(Color.WHITE);
        checkBtn.setFocusPainted(false);
        checkBtn.addActionListener(e -> checkReading());
        inputRow.add(checkBtn);

        panel.add(inputRow);

        statusLabel = new JLabel("Status: Enter gauge reading.", JLabel.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        statusLabel.setForeground(new Color(59, 130, 246));
        panel.add(statusLabel);

        add(panel, BorderLayout.CENTER);
    }

    private void checkReading() {
        try {
            double val = Double.parseDouble(inputField.getText().trim());
            if (Math.abs(val - targetMeasurement) <= 0.01) {
                statusLabel.setText("Correct measurement reading verified!");
                statusLabel.setForeground(new Color(16, 185, 129));
            } else {
                statusLabel.setText("Incorrect reading. Check dial scale.");
                statusLabel.setForeground(new Color(220, 38, 38));
            }
        } catch (NumberFormatException ex) {
            statusLabel.setText("Enter a valid number.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DialIndicatorReadingPractice().setVisible(true));
    }
}

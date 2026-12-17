import javax.swing.*;

public class OsobaGui {
    private JPanel glownyPanel;
    private JLabel idLabel;
    private JLabel imieLabel;
    private JLabel nazwiskoLabel;
    private JLabel peselLabel;
    private JLabel plecLabel;
    private JButton leftLeft;
    private JButton left;
    private JButton right;
    private JButton rightRight;
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JTextField textField4;
    private JTextField textField5;

    public static void main(String[] args) {
        JFrame frame = new JFrame("OsobaGui");
        frame.setContentPane(new OsobaGui().glownyPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(500,500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

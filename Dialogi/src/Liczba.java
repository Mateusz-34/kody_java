import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Liczba {
    private JPanel main;
    private JButton wczytajLiczbeButton;
    private JLabel liczbaLabel;
    private JLabel wartoscLiczby;

    public Liczba() {
        wczytajLiczbeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                WprowadzLiczbe dialog = new WprowadzLiczbe();
                dialog.pack();
                dialog.setLocationRelativeTo(main);
                dialog.setVisible(true);

                wartoscLiczby.setText(String.valueOf(dialog.getLiczba()));
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("DialogiForm");
        frame.setContentPane(new Liczba().main);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

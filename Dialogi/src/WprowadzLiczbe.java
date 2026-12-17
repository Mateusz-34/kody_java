import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WprowadzLiczbe extends JDialog {
    private JPanel contentPane;
    private JButton buttonOK;
    private JTextField textField1;
    private JLabel wprowadzLiczbeLabel;

    private int liczba = 0;

    public WprowadzLiczbe() {
        setContentPane(contentPane);
        setModal(true);
        getRootPane().setDefaultButton(buttonOK);

        buttonOK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onOK();
            }
        });
    }

    private void onOK() {
        liczba = Integer.parseInt(textField1.getText());
        dispose();
    }

    public int getLiczba() {
        return liczba;
    }
}

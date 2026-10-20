import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.Image;

public class PeselGui {
    private JLabel peselLabel;
    private JTextField textField1;
    private JPanel root;
    private JRadioButton kobietaRadioButton;
    private JRadioButton mezczyznaRadioButton;
    private JLabel dataUrodzenia;
    private JLabel ikonaPlci;

    public PeselGui() {
        ButtonGroup plecGroup = new ButtonGroup();
        plecGroup.add(kobietaRadioButton);
        plecGroup.add(mezczyznaRadioButton);

        textField1.getDocument().addDocumentListener(new DocumentListener() {
            private void sprawdzPesel() {
                String tekst = textField1.getText().trim();

                if (tekst.length() == 11) {
                    try {
                        Pesel p = new Pesel(tekst);
                        dataUrodzenia.setText("Data urodzenia: " + p.dataUrodzenia());

                        String plecResult = String.valueOf(p.plec()).toLowerCase().trim();

                        if (plecResult.startsWith("m")) {
                            mezczyznaRadioButton.setSelected(true);
                            ikonaPlci.setIcon(wczytajZmniejszonaIkonke("src/M.png", 150, 150));
                        } else if (plecResult.startsWith("k")) {
                            kobietaRadioButton.setSelected(true);
                            ikonaPlci.setIcon(wczytajZmniejszonaIkonke("src/K.png", 150, 150));
                        }

                    } catch (RuntimeException ex) {
                        dataUrodzenia.setText(ex.getMessage());
                        plecGroup.clearSelection();
                        ikonaPlci.setIcon(null);
                    }
                } else {
                    dataUrodzenia.setText("Wpisz 11 cyfr numeru PESEL");
                    plecGroup.clearSelection();
                    ikonaPlci.setIcon(null);
                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) { sprawdzPesel(); }
            @Override
            public void removeUpdate(DocumentEvent e) { sprawdzPesel(); }
            @Override
            public void changedUpdate(DocumentEvent e) { sprawdzPesel(); }
        });
    }

    private ImageIcon wczytajZmniejszonaIkonke(String sciezka, int szerokosc, int wysokosc) {
        ImageIcon icon = new ImageIcon(sciezka);
        Image image = icon.getImage();
        Image scaledImage = image.getScaledInstance(szerokosc, wysokosc, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Sprawdzanie PESEL");
        frame.setContentPane(new PeselGui().root);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(500, 300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
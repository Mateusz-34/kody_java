import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class LosowanieObrazkow {

    private JPanel glowny;
    private JPanel panelGorny;
    private JButton b11;
    private JButton b12;
    private JButton b13;
    private JButton b14;
    private JPanel panelSrodkowy1;
    private JButton b21;
    private JButton b22;
    private JButton b23;
    private JButton b24;
    private JPanel panelSrodkowy2;
    private JButton b31;
    private JButton b32;
    private JButton b33;
    private JButton b34;
    private JPanel panelDolny;
    private JButton b41;
    private JButton b42;
    private JButton b43;
    private JButton b44;

    public static void main(String[] args) {
        JFrame frame = new JFrame("LosowanieObrazkow");
        frame.setContentPane(new LosowanieObrazkow().glowny);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(1000, 1000);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public LosowanieObrazkow() {
        b11.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b11.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b12.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b12.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b13.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b13.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b14.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b14.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b21.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b21.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b22.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b22.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b23.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b23.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b24.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b24.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b31.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b31.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b32.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b32.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b33.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b33.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b34.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b34.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b41.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b41.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b42.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b42.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b43.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b43.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
        b44.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();

                int losowaLiczba = random.nextInt(1, 9);
                String nazwaObrazka = "src/" + losowaLiczba + ".png";
                b44.setIcon(new ImageIcon(nazwaObrazka));
            }
        });
    }
}

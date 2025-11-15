import javax.swing.*;

public class FormaOcijena {
    private JPanel Prozor;
    private JTextField Imestudenta;
    private JButton izracunajButton;
    private JButton pregledStudentaButton;
    private JTextField projekatJedan;
    private JTextField projekatDva;
    private JTextField zavrsniTest;
    private JTextField Ukupno;
    private JTextField PolozioDaNe;
    private JProgressBar progressBar1;

    public FormaOcijena() {

        // OTVORI PROZOR PREGLED
        pregledStudentaButton.addActionListener(e -> otvoriPregled());

        // IZRAČUNAJ
        izracunajButton.addActionListener(e -> {

            try {
                int p1 = Integer.parseInt(projekatJedan.getText().trim());

                int p2 = Integer.parseInt(projekatDva.getText().trim());
                int zt = Integer.parseInt(zavrsniTest.getText().trim());

                if (p1 < 0 || p1 > 100 || p2 < 0 || p2 > 100 || zt < 0 || zt > 100) {
                    JOptionPane.showMessageDialog(null,
                            "Unesite bodove od 0 do 100!",
                            "Greška", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // START PROGRESS ANIMACIJE
                pokreniProgress();

                // --- RAČUNANJE ---
                int ukupno = p1 + p2 + zt;
                Ukupno.setText(String.valueOf(ukupno));

                int ocjena;
                if (ukupno <= 54) ocjena = 5;
                else if (ukupno <= 64) ocjena = 6;
                else if (ukupno <= 74) ocjena = 7;
                else if (ukupno <= 84) ocjena = 8;
                else if (ukupno <= 94) ocjena = 9;
                else ocjena = 10;

                String polozen = (ocjena == 5) ? "NE" : "DA (" + ocjena + ")";
                PolozioDaNe.setText(polozen);

                // DODAVANJE U TABELU
                Main.pregled.dodajStudenta(
                        Imestudenta.getText(),
                        p1,
                        p2,
                        zt,
                        ukupno,
                        polozen
                );

                // PORUKA O USPJEŠNOM DODAVANJU
                SwingUtilities.invokeLater(() ->
                        JOptionPane.showMessageDialog(null,
                                "Uspješno dodato!",
                                "Info",
                                JOptionPane.INFORMATION_MESSAGE)
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Molimo unesite ispravne podatke!",
                        "Greška", JOptionPane.ERROR_MESSAGE);
            }
        });

    }

    // ➤ ANIMACIJA PROGRESS BARA
    private void pokreniProgress() {
        progressBar1.setValue(0);

        new Thread(() -> {
            for (int i = 1; i <= 100; i++) {
                progressBar1.setValue(i);
                try {
                    Thread.sleep(10); // brzina animacije
                } catch (Exception ignored) {}
            }
        }).start();
    }

    // PRIKAZ PREGLED TABELA PROZORA
    private void otvoriPregled() {
        JFrame prozor = new JFrame("Pregled studenata");
        prozor.setContentPane(Main.pregled.getVratitprozor());
        prozor.setSize(700, 450);
        prozor.setLocationRelativeTo(null);
        prozor.setVisible(true);
    }

    public JPanel getMainPanel() {
        return Prozor;
    }
}

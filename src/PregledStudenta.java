import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class PregledStudenta {
    private JPanel PregledStudneta;
    private JTable Tabela;
    private JTextField Pretrazivanje;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;

    public PregledStudenta() {

        // Kolone tabele
        model = new DefaultTableModel(
                new String[]{"Ime", "Projekat 1", "Projekat 2", "Završni", "Ukupno", "Položio"},
                0
        );

        Tabela.setModel(model);

        // SORTER omogućava filtriranje i sortiranje
        sorter = new TableRowSorter<>(model);
        Tabela.setRowSorter(sorter);

        // --- PRETRAGA ---
        Pretrazivanje.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                search();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                search();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                search();
            }
        });
    }

    // Metoda za pretragu
    private void search() {
        String text = Pretrazivanje.getText().trim();

        if (text.length() == 0) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
        }
    }

    // Dodavanje studenta u tabelu
    public void dodajStudenta(String ime, int p1, int p2, int zt, int ukupno, String polozen) {
        model.addRow(new Object[]{ime, p1, p2, zt, ukupno, polozen});
    }

    public JPanel getVratitprozor() {
        return PregledStudneta;
    }
}

import javax.swing.*;

public class Main {

    // GLOBALNI OBJEKAT -> svi koriste istu tabelu
    public static PregledStudenta pregled = new PregledStudenta();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ocijena ErminHam");
        frame.setContentPane(new FormaOcijena().getMainPanel());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

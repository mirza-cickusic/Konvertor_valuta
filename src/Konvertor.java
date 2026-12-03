
import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Konvertor extends JFrame {

    private JTextField unosIznosa;
    private JComboBox<String> izborIzvorneValute;
    private JComboBox<String> izborCiljneValute;
    private JLabel ispisIznosa;

    public Konvertor() {

        setTitle("Konvertor valuta");
        setSize(480, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 244, 248));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 12, 10, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel naslov = new JLabel("KONVERTOR VALUTA");
        naslov.setFont(new Font("Arial", Font.BOLD, 23));
        naslov.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(naslov, gbc);

        gbc.gridwidth = 1;

        JLabel unosLabel = new JLabel("Iznos za konverziju:");
        unosLabel.setFont(new Font("Arial", Font.PLAIN, 15));

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(unosLabel, gbc);

        unosIznosa = new JTextField();
        unosIznosa.setFont(new Font("Arial", Font.PLAIN, 16));

        gbc.gridx = 1;
        gbc.gridy = 1;
        panel.add(unosIznosa, gbc);

        JLabel izvorLabel = new JLabel("Izvorna valuta:");
        izvorLabel.setFont(new Font("Arial", Font.PLAIN, 15));

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(izvorLabel, gbc);

        String[] valute = {"KM", "EUR", "USD", "GBP"};

        izborIzvorneValute = new JComboBox<>(valute);
        izborIzvorneValute.setFont(new Font("Arial", Font.PLAIN, 15));

        gbc.gridx = 1;
        gbc.gridy = 2;
        panel.add(izborIzvorneValute, gbc);

        JLabel ciljLabel = new JLabel("Ciljna valuta:");
        ciljLabel.setFont(new Font("Arial", Font.PLAIN, 15));

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(ciljLabel, gbc);

        izborCiljneValute = new JComboBox<>(valute);
        izborCiljneValute.setSelectedItem("EUR");
        izborCiljneValute.setFont(new Font("Arial", Font.PLAIN, 15));

        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(izborCiljneValute, gbc);

        JButton konvertDugme = new JButton("Konvertuj");
        konvertDugme.setFont(new Font("Arial", Font.BOLD, 16));
        konvertDugme.setBackground(new Color(45, 110, 180));
        konvertDugme.setForeground(Color.WHITE);
        konvertDugme.setFocusPainted(false);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panel.add(konvertDugme, gbc);

        ispisIznosa = new JLabel("Rezultat konverzije će biti prikazan ovdje.");
        ispisIznosa.setFont(new Font("Arial", Font.BOLD, 17));
        ispisIznosa.setHorizontalAlignment(SwingConstants.CENTER);
        ispisIznosa.setForeground(new Color(20, 100, 70));

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(ispisIznosa, gbc);

        konvertDugme.addActionListener(e -> konvertujValutu());

        add(panel);
    }

    private void konvertujValutu() {

        String tekst = unosIznosa.getText().trim();

        tekst = tekst.replace(',', '.');

        if (tekst.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Unesite ispravan pozitivan iznos!"
            );
            return;
        }

        try {

            double iznos = Double.parseDouble(tekst);

            if (!Double.isFinite(iznos) || iznos < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Unesite ispravan pozitivan iznos!"
                );
                return;
            }

            String izvornaValuta =
                    (String) izborIzvorneValute.getSelectedItem();

            String ciljnaValuta =
                    (String) izborCiljneValute.getSelectedItem();

            // Kurs izrazen u KM za jednu jedinicu valute
            double izvorniKurs = dohvatiKurs(izvornaValuta);
            double ciljniKurs = dohvatiKurs(ciljnaValuta);

            // Prvo pretvaranje u KM, zatim u ciljnu valutu
            double iznosUKM = iznos / izvorniKurs;
            double rezultat = iznosUKM * ciljniKurs;

            DecimalFormatSymbols simboli =
                    new DecimalFormatSymbols(Locale.US);

            simboli.setDecimalSeparator(',');

            DecimalFormat format =
                    new DecimalFormat("#,##0.00", simboli);

            ispisIznosa.setText(
                    format.format(rezultat) + " " + ciljnaValuta
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unesite ispravan numerički iznos!"
            );
        }
    }

    private double dohvatiKurs(String valuta) {

        switch (valuta) {
            case "KM":
                return 1.0;

            case "EUR":
                return 1.95583;

            case "USD":
                return 1.82;

            case "GBP":
                return 2.28;

            default:
                return 1.0;
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Konvertor aplikacija = new Konvertor();
            aplikacija.setVisible(true);
        });
    }
}

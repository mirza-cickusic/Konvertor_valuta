import javax.swing.*; // Uvozi Swing komponente koje koristimo za pravljenje prozora, dugmadi, polja i poruka.
import java.awt.*; // Uvozi klase za raspored elemenata, boje, fontove i izgled aplikacije.
import java.text.DecimalFormat; // Omogućava pravilno formatiranje decimalnih brojeva.
import java.text.DecimalFormatSymbols; // Omogućava podešavanje decimalnog separatora.
import java.util.Locale; // Koristi se za određivanje načina formatiranja brojeva.

public class Konvertor extends JFrame { // Klasa Konvertor predstavlja glavni prozor aplikacije za konverziju valuta.

    private JTextField unosIznosa; // Polje u koje korisnik unosi iznos koji želi konvertovati.
    private JComboBox<String> izborIzvorneValute; // Padajuća lista za izbor valute iz koje se vrši konverzija.
    private JComboBox<String> izborCiljneValute; // Padajuća lista za izbor valute u koju se vrši konverzija.
    private JLabel ispisIznosa; // Oznaka na kojoj se prikazuje rezultat konverzije.

    public Konvertor() { // Konstruktor koji postavlja izgled i elemente aplikacije.

        setTitle("Konvertor valuta"); // Postavlja naziv prozora aplikacije.
        setSize(480, 380); // Određuje širinu i visinu prozora.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Zatvara aplikaciju kada korisnik zatvori prozor.
        setLocationRelativeTo(null); // Postavlja prozor na sredinu ekrana.
        setResizable(false); // Onemogućava promjenu veličine prozora.

        JPanel panel = new JPanel(new GridBagLayout()); // Kreira panel koji omogućava precizno raspoređivanje elemenata.
        panel.setBackground(new Color(240, 244, 248)); // Postavlja svijetlu boju pozadine panela.

        GridBagConstraints gbc = new GridBagConstraints(); // Kreira objekat koji određuje položaj i veličinu elemenata na panelu.
        gbc.insets = new Insets(10, 12, 10, 12); // Postavlja razmak oko svakog elementa.
        gbc.fill = GridBagConstraints.HORIZONTAL; // Omogućava da se elementi šire horizontalno.

        JLabel naslov = new JLabel("KONVERTOR VALUTA"); // Kreira naslov koji se prikazuje na vrhu aplikacije.
        naslov.setFont(new Font("Arial", Font.BOLD, 23)); // Postavlja font, debljinu i veličinu naslova.
        naslov.setHorizontalAlignment(SwingConstants.CENTER); // Poravnava naslov na sredinu.

        gbc.gridx = 0; // Postavlja element u prvu kolonu.
        gbc.gridy = 0; // Postavlja element u prvi red.
        gbc.gridwidth = 2; // Omogućava da naslov zauzima dvije kolone.
        panel.add(naslov, gbc); // Dodaje naslov na panel prema postavljenim pravilima.

        gbc.gridwidth = 1; // Vraća širinu elemenata na jednu kolonu.

        JLabel unosLabel = new JLabel("Iznos za konverziju:"); // Kreira tekst koji objašnjava gdje se unosi iznos.
        unosLabel.setFont(new Font("Arial", Font.PLAIN, 15)); // Postavlja izgled i veličinu teksta.

        gbc.gridx = 0; // Postavlja oznaku u prvu kolonu.
        gbc.gridy = 1; // Postavlja oznaku u drugi red.
        panel.add(unosLabel, gbc); // Dodaje oznaku za unos iznosa na panel.

        unosIznosa = new JTextField(); // Kreira prazno polje za unos iznosa.
        unosIznosa.setFont(new Font("Arial", Font.PLAIN, 16)); // Postavlja font i veličinu teksta u polju.

        gbc.gridx = 1; // Postavlja polje za unos u drugu kolonu.
        gbc.gridy = 1; // Postavlja polje za unos u drugi red.
        panel.add(unosIznosa, gbc); // Dodaje polje za unos iznosa na panel.

        JLabel izvorLabel = new JLabel("Izvorna valuta:"); // Kreira oznaku za izbor početne valute.
        izvorLabel.setFont(new Font("Arial", Font.PLAIN, 15)); // Postavlja font i veličinu oznake.

        gbc.gridx = 0; // Postavlja oznaku u prvu kolonu.
        gbc.gridy = 2; // Postavlja oznaku u treći red.
        panel.add(izvorLabel, gbc); // Dodaje oznaku za izvornu valutu na panel.

        String[] valute = {"KM", "EUR", "USD", "GBP"}; // Niz sadrži valute koje korisnik može izabrati.

        izborIzvorneValute = new JComboBox<>(valute); // Kreira padajuću listu za izbor izvorne valute.
        izborIzvorneValute.setFont(new Font("Arial", Font.PLAIN, 15)); // Postavlja font i veličinu teksta u listi.

        gbc.gridx = 1; // Postavlja padajuću listu u drugu kolonu.
        gbc.gridy = 2; // Postavlja listu u treći red.
        panel.add(izborIzvorneValute, gbc); // Dodaje izbor izvorne valute na panel.

        JLabel ciljLabel = new JLabel("Ciljna valuta:"); // Kreira oznaku za izbor valute u koju se vrši konverzija.
        ciljLabel.setFont(new Font("Arial", Font.PLAIN, 15)); // Postavlja font i veličinu oznake.

        gbc.gridx = 0; // Postavlja oznaku u prvu kolonu.
        gbc.gridy = 3; // Postavlja oznaku u četvrti red.
        panel.add(ciljLabel, gbc); // Dodaje oznaku za ciljnu valutu na panel.

        izborCiljneValute = new JComboBox<>(valute); // Kreira padajuću listu za izbor ciljne valute.
        izborCiljneValute.setSelectedItem("EUR"); // Postavlja EUR kao početno odabranu ciljnu valutu.
        izborCiljneValute.setFont(new Font("Arial", Font.PLAIN, 15)); // Postavlja font i veličinu teksta u listi.

        gbc.gridx = 1; // Postavlja padajuću listu u drugu kolonu.
        gbc.gridy = 3; // Postavlja listu u četvrti red.
        panel.add(izborCiljneValute, gbc); // Dodaje izbor ciljne valute na panel.

        JButton konvertDugme = new JButton("Konvertuj"); // Kreira dugme koje pokreće konverziju.
        konvertDugme.setFont(new Font("Arial", Font.BOLD, 16)); // Postavlja font i veličinu teksta na dugmetu.
        konvertDugme.setBackground(new Color(45, 110, 180)); // Postavlja plavu boju pozadine dugmeta.
        konvertDugme.setForeground(Color.WHITE); // Postavlja bijelu boju teksta na dugmetu.
        konvertDugme.setFocusPainted(false); // Uklanja okvir koji se prikazuje kada dugme dobije fokus.

        gbc.gridx = 0; // Postavlja dugme u prvu kolonu.
        gbc.gridy = 4; // Postavlja dugme u peti red.
        gbc.gridwidth = 2; // Omogućava da dugme zauzima obje kolone.
        panel.add(konvertDugme, gbc); // Dodaje dugme za konverziju na panel.

        ispisIznosa = new JLabel("Rezultat konverzije će biti prikazan ovdje."); // Kreira tekst na kojem će se prikazivati rezultat.
        ispisIznosa.setFont(new Font("Arial", Font.BOLD, 17)); // Postavlja font i veličinu teksta rezultata.
        ispisIznosa.setHorizontalAlignment(SwingConstants.CENTER); // Poravnava rezultat na sredinu.
        ispisIznosa.setForeground(new Color(20, 100, 70)); // Postavlja zelenu boju teksta rezultata.

        gbc.gridx = 0; // Postavlja rezultat u prvu kolonu.
        gbc.gridy = 5; // Postavlja rezultat u šesti red.
        gbc.gridwidth = 2; // Omogućava da rezultat zauzima obje kolone.
        panel.add(ispisIznosa, gbc); // Dodaje prikaz rezultata na panel.

        konvertDugme.addActionListener(e -> konvertujValutu()); // Poziva metodu za konverziju kada korisnik klikne na dugme.

        add(panel); // Dodaje kompletan panel u glavni prozor aplikacije.
    }

    private void konvertujValutu() { // Metoda obavlja konverziju iz jedne valute u drugu.

        String tekst = unosIznosa.getText().trim(); // Preuzima uneseni iznos i uklanja praznine s početka i kraja teksta.

        tekst = tekst.replace(',', '.'); // Zamjenjuje decimalni zarez tačkom kako bi Java mogla prepoznati broj.

        if (tekst.isEmpty()) { // Provjerava da li je polje za unos ostalo prazno.
            JOptionPane.showMessageDialog( // Prikazuje poruku korisniku.
                    this, // Određuje da se poruka prikazuje u okviru ovog prozora.
                    "Unesite ispravan pozitivan iznos!" // Tekst poruke koji objašnjava šta korisnik treba unijeti.
            );
            return; // Prekida metodu jer iznos nije unesen.
        }

        try { // Pokreće dio koda u kojem može doći do greške prilikom pretvaranja teksta u broj.

            double iznos = Double.parseDouble(tekst); // Pretvara uneseni tekst u decimalni broj.

            if (!Double.isFinite(iznos) || iznos < 0) { // Provjerava da li je broj konačan i da li je negativan.
                JOptionPane.showMessageDialog( // Prikazuje poruku o neispravnom iznosu.
                        this, // Poruku povezuje sa glavnim prozorom aplikacije.
                        "Unesite ispravan pozitivan iznos!" // Objašnjava korisniku da mora unijeti ispravan iznos.
                );
                return; // Prekida metodu ako uneseni iznos nije ispravan.
            }

            String izvornaValuta = // Priprema promjenljivu za čuvanje izvorne valute.
                    (String) izborIzvorneValute.getSelectedItem(); // Preuzima valutu koju je korisnik odabrao u prvoj listi.

            String ciljnaValuta = // Priprema promjenljivu za čuvanje ciljne valute.
                    (String) izborCiljneValute.getSelectedItem(); // Preuzima valutu koju je korisnik odabrao u drugoj listi.

            // Kurs je izražen u KM za jednu jedinicu odabrane valute.
            double izvorniKurs = dohvatiKurs(izvornaValuta); // Preuzima kurs izvorne valute u odnosu na KM.
            double ciljniKurs = dohvatiKurs(ciljnaValuta); // Preuzima kurs ciljne valute u odnosu na KM.

            // Prvo se iznos pretvara u KM, a zatim iz KM u ciljnu valutu.
            double iznosUKM = iznos / izvorniKurs; // Pretvara uneseni iznos u KM.
            double rezultat = iznosUKM * ciljniKurs; // Pretvara iznos iz KM u odabranu ciljnu valutu.

            DecimalFormatSymbols simboli = // Kreira postavke za prikaz decimalnih brojeva.
                    new DecimalFormatSymbols(Locale.US); // Koristi američke postavke kao osnovu za formatiranje.

            simboli.setDecimalSeparator(','); // Postavlja zarez kao decimalni separator.

            DecimalFormat format = // Priprema format za prikaz konačnog iznosa.
                    new DecimalFormat("#,##0.00", simboli); // Postavlja prikaz broja sa dvije decimale.

            ispisIznosa.setText( // Postavlja tekst koji će se prikazati korisniku.
                    format.format(rezultat) + " " + ciljnaValuta // Prikazuje formatirani rezultat i oznaku ciljne valute.
            );

        } catch (NumberFormatException ex) { // Hvata grešku ako uneseni tekst nije moguće pretvoriti u broj.

            JOptionPane.showMessageDialog( // Prikazuje poruku o grešci korisniku.
                    this, // Poruku povezuje sa glavnim prozorom aplikacije.
                    "Unesite ispravan numerički iznos!" // Objašnjava da unos mora biti broj.
            );
        }
    }

    private double dohvatiKurs(String valuta) { // Metoda vraća kurs za valutu koju je korisnik odabrao.

        switch (valuta) { // Provjerava koja je valuta proslijeđena metodi.
            case "KM": // Ako je odabrana konvertibilna marka.
                return 1.0; // Vraća vrijednost jedan jer je osnovna valuta KM.

            case "EUR": // Ako je odabran euro.
                return 1.95583; // Vraća kurs jednog eura izražen u KM.

            case "USD": // Ako je odabran američki dolar.
                return 1.82; // Vraća kurs jednog dolara izražen u KM.

            case "GBP": // Ako je odabrana britanska funta.
                return 2.28; // Vraća kurs jedne funte izražen u KM.

            default: // Izvršava se ako valuta nije prepoznata.
                return 1.0; // Vraća osnovnu vrijednost KM.
        }
    }

    public static void main(String[] args) { // Glavna metoda od koje počinje pokretanje programa.

        SwingUtilities.invokeLater(() -> { // Pokreće kreiranje prozora na odgovarajućoj Swing niti.
            Konvertor aplikacija = new Konvertor(); // Kreira novi objekat aplikacije za konverziju valuta.
            aplikacija.setVisible(true); // Prikazuje prozor aplikacije na ekranu.
        });
    }
}

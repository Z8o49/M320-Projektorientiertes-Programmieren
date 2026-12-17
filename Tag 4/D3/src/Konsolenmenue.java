import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Liest Benutzereingaben und zeigt Ausgaben oder Fehlermeldungen an. */
public class Konsolenmenue {
    private final Zeitplan zeitplan;

    public Konsolenmenue(Zeitplan zeitplan) {
        this.zeitplan = zeitplan;
    }

    public void starte() {
        System.out.println("Flugverwaltung Zürich");
        try (Scanner scanner = new Scanner(System.in)) {
            boolean laeuft = true;
            while (laeuft) {
                System.out.println("\n1  Zeitplan anzeigen       2  Abflugzeit suchen");
                System.out.println("3  Passagierliste zeigen   4  Passagier buchen");
                System.out.println("5  Buchung stornieren      6  Flug aus Zeitplan nehmen");
                System.out.println("7  Flug wieder aufnehmen   8  Wetter am Zielflughafen");
                System.out.println("0  Beenden");
                try {
                    laeuft = auswahlAusfuehren(scanner);
                } catch (EingabeException fehler) {
                    System.out.println("Ungültige Eingabe: " + fehler.getMessage());
                } catch (IOException fehler) {
                    String detail = fehler.getMessage();
                    System.out.println("Wetterabruf fehlgeschlagen. "
                            + (detail == null ? "Bitte die Verbindung prüfen." : detail));
                }
            }
        } catch (NoSuchElementException ende) {
            System.out.println("Eingabe beendet.");
        } catch (InterruptedException abbruch) {
            Thread.currentThread().interrupt();
            System.out.println("Wetterabruf unterbrochen. Programm beendet.");
        }
    }

    private boolean auswahlAusfuehren(Scanner scanner)
            throws EingabeException, IOException, InterruptedException {
        switch (frage(scanner, "Auswahl")) {
            case "0" -> { return false; }
            case "1" -> zeigeListe(zeitplan.getFluege(), "Der Zeitplan ist leer.");
            case "2" -> System.out.println(zeitplan.findeFlug(frage(scanner, "Flugnummer")));
            case "3" -> {
                Flug flug = zeitplan.findeFlug(frage(scanner, "Flugnummer"));
                System.out.println(flug);
                zeigeListe(flug.gibPassagierliste(), "Keine Buchungen für diesen Flug.");
            }
            case "4" -> {
                String nummer = frage(scanner, "Flugnummer");
                zeigeListe(zeitplan.getPersonen(), "Keine Personen registriert.");
                String id = frage(scanner, "Passagier-ID");
                zeitplan.buche(nummer, id);
                System.out.println("Passagier gebucht.");
            }
            case "5" -> {
                String nummer = frage(scanner, "Flugnummer");
                String id = frage(scanner, "Passagier-ID");
                zeitplan.storniere(nummer, id);
                System.out.println("Buchung storniert.");
            }
            case "6" -> {
                zeitplan.entferne(frage(scanner, "Flugnummer"));
                System.out.println("Flug aus Zeitplan entfernt.");
            }
            case "7" -> {
                zeigeListe(zeitplan.getKatalog(), "Der Katalog ist leer.");
                zeitplan.nimmAuf(frage(scanner, "Flugnummer"));
                System.out.println("Flug aufgenommen.");
            }
            case "8" -> System.out.println(zeitplan.wetterFuer(frage(scanner, "Flugnummer")));
            default -> throw new EingabeException("Bitte eine Menüzahl von 0 bis 8 eingeben.");
        }
        return true;
    }

    private String frage(Scanner scanner, String feld) {
        System.out.print(feld + ": ");
        return scanner.nextLine().strip();
    }

    private void zeigeListe(List<?> eintraege, String leererText) {
        if (eintraege.isEmpty()) {
            System.out.println(leererText);
        }
        for (Object eintrag : eintraege) {
            System.out.println(eintrag);
        }
    }
}

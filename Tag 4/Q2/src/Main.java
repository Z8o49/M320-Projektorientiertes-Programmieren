import java.time.LocalTime;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Stellt das Konsolenmenü für den Tagesplan ab Zürich bereit. Zur Auswahl stehen
 * Flüge aus dem Katalog und Personen aus dem Passagierverzeichnis.
 */
public class Main {
    /** Zeitplan, den das Menü anzeigt und bearbeitet. */
    private final Zeitplan zeitplan = new Zeitplan();
    /** Flüge, die auch nach dem Entfernen aus dem Zeitplan verfügbar sind. */
    private final List<Flug> flugkatalog = List.of(
            new Flug("LX100", "Berlin", LocalTime.of(9, 15)),
            new Flug("LX200", "Rom", LocalTime.of(13, 40)));
    /** Im Menü buchbare Personen. */
    private final List<Passagier> personen = List.of(
            new Passagier("P01", "Lea Meier"),
            new Passagier("P02", "Noah Keller"),
            new Passagier("P03", "Mina Rossi"));

    /** Erstellt das Konsolenmenü mit dem Flugkatalog und den registrierten Personen. */
    public Main() {
    }

    /**
     * Öffnet die Standardeingabe und startet die Flugverwaltung.
     *
     * @param args Kommandozeilenargumente, die das Programm ignoriert
     */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new Main().starte(scanner);
        }
    }

    /**
     * Füllt den Zeitplan mit den Beispieldaten und startet den Menüdialog.
     *
     * @param scanner Eingabeleser für die Menüsitzung
     */
    private void starte(Scanner scanner) {
        for (Flug flug : flugkatalog) {
            zeitplan.nimmAuf(flug);
        }
        zeitplan.buche("LX100", personen.get(0));
        System.out.println("Flugverwaltung Zürich");

        boolean laeuft = true;
        while (laeuft) {
            laeuft = menueSchritt(scanner);
        }
    }

    /**
     * Zeigt das Menü an und bearbeitet eine Auswahl.
     *
     * @param scanner Eingabeleser für Menüauswahl und Rückfragen
     * @return {@code false} bei Auswahl von 0 oder am Ende der Eingabe,
     *         sonst {@code true} für den nächsten Menüschritt
     */
    private boolean menueSchritt(Scanner scanner) {
        System.out.println("\n1  Zeitplan anzeigen       2  Abflugzeit suchen");
        System.out.println("3  Passagierliste zeigen   4  Passagier buchen");
        System.out.println("5  Buchung stornieren      6  Flug aus Zeitplan nehmen");
        System.out.println("7  Flug wieder aufnehmen   0  Beenden");
        try {
            switch (eingabe(scanner, "Auswahl")) {
                case "1" -> zeigeListe(zeitplan.getFluege(), "Der Zeitplan ist leer.");
                case "2" -> System.out.println(zeitplan.findeFlug(eingabe(scanner, "Flugnummer")));
                case "3" -> {
                    Flug flug = zeitplan.findeFlug(eingabe(scanner, "Flugnummer"));
                    System.out.println(flug);
                    zeigeListe(flug.gibPassagierliste(), "Keine Buchungen für diesen Flug.");
                }
                case "4" -> {
                    String flugnummer = eingabe(scanner, "Flugnummer");
                    zeigeListe(personen, "Keine Personen registriert.");
                    Passagier person = findePerson(eingabe(scanner, "Passagier-ID"));
                    boolean gebucht = zeitplan.buche(flugnummer, person);
                    System.out.println(gebucht ? "Passagier gebucht." : "Person ist auf diesem Flug bereits gebucht.");
                }
                case "5" -> {
                    String flugnummer = eingabe(scanner, "Flugnummer");
                    boolean storniert = zeitplan.storniere(flugnummer, eingabe(scanner, "Passagier-ID"));
                    System.out.println(storniert ? "Buchung storniert." : "Keine passende Buchung gefunden.");
                }
                case "6" -> {
                    boolean entfernt = zeitplan.entferne(eingabe(scanner, "Flugnummer"));
                    System.out.println(entfernt ? "Flug aus Zeitplan entfernt." : "Flug steht nicht im Zeitplan.");
                }
                case "7" -> {
                    zeigeListe(flugkatalog, "Der Flugkatalog ist leer.");
                    Flug flug = katalogFlug(eingabe(scanner, "Flugnummer"));
                    System.out.println(zeitplan.nimmAuf(flug) ? "Flug aufgenommen." : "Flug steht bereits im Zeitplan.");
                }
                case "0" -> {
                    return false;
                }
                default -> System.out.println("Bitte eine der angezeigten Zahlen eingeben.");
            }
        } catch (IllegalArgumentException fehler) {
            System.out.println(fehler.getMessage());
        } catch (NoSuchElementException endeDerEingabe) {
            return false;
        }
        return true;
    }

    /**
     * Liest eine Eingabe und vereinheitlicht sie für die Suche nach Kennungen.
     *
     * @param scanner Eingabeleser für die nächste Zeile
     * @param frage Bezeichnung für die Eingabeaufforderung
     * @return Eingabe in Grossbuchstaben ohne umgebende Leerzeichen
     * @throws NoSuchElementException wenn die Eingabe beendet wurde
     */
    private static String eingabe(Scanner scanner, String frage) {
        System.out.print(frage + ": ");
        return scanner.nextLine().strip().toUpperCase(Locale.ROOT);
    }

    /**
     * Gibt pro Eintrag eine Zeile aus. Bei einer leeren Liste erscheint der Hinweistext.
     *
     * @param liste anzuzeigende Einträge
     * @param leererText Hinweis für eine leere Liste
     */
    private static void zeigeListe(List<?> liste, String leererText) {
        if (liste.isEmpty()) {
            System.out.println(leererText);
        }
        for (Object eintrag : liste) {
            System.out.println(eintrag);
        }
    }

    /**
     * Sucht im vollständigen Katalog, auch wenn der Flug gerade im Zeitplan fehlt.
     *
     * @param nummer gesuchte Flugnummer
     * @return der Flug aus dem Katalog
     * @throws IllegalArgumentException wenn die Nummer im Katalog fehlt
     */
    private Flug katalogFlug(String nummer) {
        for (Flug flug : flugkatalog) {
            if (flug.getNummer().equals(nummer)) {
                return flug;
            }
        }
        throw new IllegalArgumentException("Unbekannte Flugnummer im Katalog.");
    }

    /**
     * Sucht eine registrierte Person anhand ihrer Kennung.
     *
     * @param id gesuchte Passagier-ID
     * @return die registrierte Person
     * @throws IllegalArgumentException wenn die ID im Verzeichnis fehlt
     */
    private Passagier findePerson(String id) {
        for (Passagier person : personen) {
            if (person.getId().equals(id)) {
                return person;
            }
        }
        throw new IllegalArgumentException("Diese Passagier-ID ist nicht registriert.");
    }
}

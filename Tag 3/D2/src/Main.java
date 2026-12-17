import java.time.LocalTime;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private final Zeitplan zeitplan = new Zeitplan();
    private final List<Flug> flugkatalog = List.of(
            new Flug("LX100", "Berlin", LocalTime.of(9, 15)),
            new Flug("LX200", "Rom", LocalTime.of(13, 40)));
    private final List<Passagier> personen = List.of(
            new Passagier("P01", "Lea Meier"),
            new Passagier("P02", "Noah Keller"),
            new Passagier("P03", "Mina Rossi"));

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new Main().starte(scanner);
        }
    }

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

    private static String eingabe(Scanner scanner, String frage) {
        System.out.print(frage + ": ");
        return scanner.nextLine().strip().toUpperCase(Locale.ROOT);
    }

    private static void zeigeListe(List<?> liste, String leererText) {
        if (liste.isEmpty()) {
            System.out.println(leererText);
        }
        for (Object eintrag : liste) {
            System.out.println(eintrag);
        }
    }

    private Flug katalogFlug(String nummer) {
        for (Flug flug : flugkatalog) {
            if (flug.getNummer().equals(nummer)) {
                return flug;
            }
        }
        throw new IllegalArgumentException("Unbekannte Flugnummer im Katalog.");
    }

    private Passagier findePerson(String id) {
        for (Passagier person : personen) {
            if (person.getId().equals(id)) {
                return person;
            }
        }
        throw new IllegalArgumentException("Diese Passagier-ID ist nicht registriert.");
    }
}

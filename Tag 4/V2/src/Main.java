import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Fuhrpark fuhrpark = new Fuhrpark();

    public static void main(String[] args) {
        erstelleTestfahrzeuge();
        boolean laeuft = true;

        while (laeuft) {
            System.out.println("\n--- FUHRPARK ---");
            System.out.println("1. Fahrzeug hinzufügen");
            System.out.println("2. Alle Fahrzeuge anzeigen");
            System.out.println("3. Fahrzeug suchen");
            System.out.println("4. Geeignete Fahrzeuge für Distanz anzeigen");
            System.out.println("5. Lieferkosten eines Fahrzeugs berechnen");
            System.out.println("6. Fahrzeug reservieren / freigeben");
            System.out.println("7. Lieferkosten geeigneter Fahrzeuge vergleichen");
            System.out.println("8. Fahrzeug löschen");
            System.out.println("9. Beenden");

            if (!scanner.hasNextLine()) {
                break;
            }

            try {
                switch (liesText("Auswahl: ")) {
                    case "1" -> fahrzeugHinzufuegen();
                    case "2" -> fuhrpark.printAlle();
                    case "3" -> System.out.println(sucheFahrzeug().printOut());
                    case "4" -> geeigneteAnzeigen();
                    case "5" -> einzelkostenAnzeigen();
                    case "6" -> reservierungAendern();
                    case "7" -> kostenVergleichen();
                    case "8" -> System.out.println(
                            fuhrpark.removeById(liesText("ID: "))
                            ? "Fahrzeug gelöscht." : "Fahrzeug nicht gefunden.");
                    case "9" -> laeuft = false;
                    default -> System.out.println("Ungültige Auswahl.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Fehler: " + e.getMessage());
            } catch (java.util.NoSuchElementException e) {
                laeuft = false;
            }
        }
        scanner.close();
    }

    private static void erstelleTestfahrzeuge() {
        fuhrpark.add(new Transporter("T1", "ZH 1001", 1.00, 20000, 1000, 500));
        fuhrpark.add(new Transporter("T2", "ZH 1002", 1.10, 35000, 1000, 1200));

        fuhrpark.add(new Kuehlfahrzeug("K1", "ZH 2001", 1.20, 15000, 4, true));
        fuhrpark.add(new Kuehlfahrzeug("K2", "ZH 2002", 1.20, 18000, 12, false));

        fuhrpark.add(new ElektroVan("E1", "ZH 3001", 0.80, 10000, 80, 250));
        fuhrpark.add(new ElektroVan("E2", "ZH 3002", 0.90, 12000, 20, 200));

        fuhrpark.add(new Lastenvelo("L1", "LV-1", 0.30, 500, 30));
        fuhrpark.add(new Lastenvelo("L2", "LV-2", 0.40, 1000, 60));
    }

    private static void fahrzeugHinzufuegen() {
        System.out.println("1 = Transporter, 2 = Kuehlfahrzeug, 3 = ElektroVan, 4 = Lastenvelo");
        String typ = liesText("Fahrzeugtyp: ");
        String id = liesText("ID: ");
        String kennzeichen = liesText("Kennzeichen: ");
        double basis = liesZahl("Basiskosten pro km: ");
        double kilometer = liesZahl("Kilometerstand: ");

        // Nur bei der Erzeugung muss der gewünschte konkrete Typ bekannt sein.
        Lieferfahrzeug fahrzeug = switch (typ) {
            case "1" -> new Transporter(id, kennzeichen, basis, kilometer,
                    liesZahl("Maximale Nutzlast (kg): "), liesZahl("Aktuelle Ladung (kg): "));
            case "2" -> new Kuehlfahrzeug(id, kennzeichen, basis, kilometer,
                    liesZahl("Temperatur: "), liesBoolean("Kühlung aktiv (ja/nein): "));
            case "3" -> new ElektroVan(id, kennzeichen, basis, kilometer,
                    liesZahl("Akkustand (%): "), liesZahl("Reichweite bei vollem Akku (km): "));
            case "4" -> new Lastenvelo(id, kennzeichen, basis, kilometer,
                    liesZahl("Maximale Distanz (km): "));
            default -> throw new IllegalArgumentException("Unbekannter Fahrzeugtyp.");
        };
        fuhrpark.add(fahrzeug);
        System.out.println("Fahrzeug hinzugefügt.");
    }

    private static Lieferfahrzeug sucheFahrzeug() {
        Lieferfahrzeug fahrzeug = fuhrpark.findById(liesText("ID: "));
        if (fahrzeug == null) {
            throw new IllegalArgumentException("Fahrzeug nicht gefunden.");
        }
        return fahrzeug;
    }

    private static void geeigneteAnzeigen() {
        double distanz = liesZahl("Distanz (km): ");
        List<Lieferfahrzeug> geeignet = fuhrpark.findeGeeigneteFahrzeuge(distanz);
        if (geeignet.isEmpty()) {
            System.out.println("Keine geeigneten Fahrzeuge.");
        }
        for (Lieferfahrzeug fahrzeug : geeignet) {
            System.out.println(fahrzeug.printOut());
        }
    }

    private static void einzelkostenAnzeigen() {
        Lieferfahrzeug fahrzeug = sucheFahrzeug();
        double distanz = liesZahl("Distanz (km): ");
        System.out.printf("Rechnerische Kosten: %.2f CHF%n", fahrzeug.berechneKosten(distanz));
        System.out.println(fahrzeug.kannLiefern(distanz)
                ? "Lieferung möglich." : "Lieferung nicht möglich.");
    }

    private static void reservierungAendern() {
        Lieferfahrzeug fahrzeug = sucheFahrzeug();
        switch (liesText("1 = Reservieren, 2 = Freigeben: ")) {
            case "1" -> {
                fahrzeug.reservieren();
                System.out.println("Fahrzeug reserviert.");
            }
            case "2" -> {
                fahrzeug.freigeben();
                System.out.println("Fahrzeug freigegeben.");
            }
            default -> throw new IllegalArgumentException("Ungültige Auswahl.");
        }
    }

    private static void kostenVergleichen() {
        double distanz = liesZahl("Distanz (km): ");
        List<Lieferfahrzeug> geeignet = fuhrpark.findeGeeigneteFahrzeuge(distanz);
        if (geeignet.isEmpty()) {
            System.out.println("Keine geeigneten Fahrzeuge.");
            return;
        }
        for (Lieferfahrzeug fahrzeug : geeignet) {
            System.out.printf("%s: %.2f CHF%n",
                    fahrzeug.getId(), fahrzeug.berechneKosten(distanz));
        }
        System.out.printf("Gesamtkosten: %.2f CHF%n", fuhrpark.berechneGesamtkosten(distanz));
    }

    private static String liesText(String frage) {
        System.out.print(frage);
        return scanner.nextLine().trim();
    }

    private static double liesZahl(String frage) {
        return Double.parseDouble(liesText(frage).replace(',', '.'));
    }

    private static boolean liesBoolean(String frage) {
        return switch (liesText(frage).toLowerCase()) {
            case "ja" -> true;
            case "nein" -> false;
            default -> throw new IllegalArgumentException("Bitte ja oder nein eingeben.");
        };
    }
}

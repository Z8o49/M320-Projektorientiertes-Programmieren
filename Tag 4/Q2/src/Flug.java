import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Verwaltet die Buchungen für einen einzelnen Abflug ab Zürich.
 * Jeder Flug vergibt seine eigenen Buchungsnummern. Ein {@link Passagier} kann
 * auf mehreren Flügen reisen, pro Flug aber nur eine aktive Buchung haben.
 */
public class Flug {
    /** Flugnummer, unter der der Zeitplan diesen Flug führt. */
    private final String nummer;
    /** Zielort des Flugs. */
    private final String ziel;
    /** Planmässige Abflugzeit. */
    private final LocalTime abflug;
    /** Aktive Buchungen nach Passagier-ID, in Reihenfolge der Aufnahme. */
    private final Map<String, Buchung> buchungen = new LinkedHashMap<>();
    /** Nummer für die nächste erfolgreiche Buchung auf diesem Flug. */
    private int naechsteBuchungsnummer = 1;

    /**
     * Legt einen Flug ohne Buchungen an.
     *
     * @param nummer Flugnummer im Zeitplan, zum Beispiel {@code LX100}
     * @param ziel Zielort des Flugs
     * @param abflug planmässige Abflugzeit
     */
    public Flug(String nummer, String ziel, LocalTime abflug) {
        this.nummer = nummer;
        this.ziel = ziel;
        this.abflug = abflug;
    }

    /**
     * Liefert die Flugnummer, mit der dieser Flug im Zeitplan gesucht wird.
     *
     * @return die Flugnummer
     */
    public String getNummer() {
        return nummer;
    }

    /**
     * Bucht einen Passagier auf diesem Flug. Eine bereits gebuchte Passagier-ID
     * kann nach einer Stornierung erneut gebucht werden.
     *
     * @param passagier die zu buchende Person
     * @return {@code true}, wenn eine neue Buchung angelegt wurde, oder
     *         {@code false}, wenn diese ID auf diesem Flug bereits gebucht ist
     * @see #storniere(String)
     */
    public boolean buche(Passagier passagier) {
        // Die Prüfung gilt pro Flug, weil dieselbe Person auf mehreren Flügen reisen darf.
        if (buchungen.containsKey(passagier.getId())) {
            return false;
        }
        Buchung buchung = new Buchung(naechsteBuchungsnummer, passagier);
        buchungen.put(passagier.getId(), buchung);
        naechsteBuchungsnummer++;
        return true;
    }

    /**
     * Entfernt die aktive Buchung der angegebenen Person auf diesem Flug.
     *
     * @param passagierId ID der Person, deren Buchung storniert werden soll
     * @return {@code true}, wenn die Buchung entfernt wurde, sonst {@code false}
     */
    public boolean storniere(String passagierId) {
        return buchungen.remove(passagierId) != null;
    }

    /**
     * Erstellt die Anzeigezeilen der aktiven Buchungen in Buchungsreihenfolge.
     *
     * @return eine neue Liste mit Buchungsnummer, Passagier-ID und Name je Zeile
     */
    public List<String> gibPassagierliste() {
        List<String> zeilen = new ArrayList<>();
        for (Buchung buchung : buchungen.values()) {
            zeilen.add(buchung.toString());
        }
        return zeilen;
    }

    /**
     * Fasst die Flugdaten für die Konsolenausgabe zusammen.
     *
     * @return Flugnummer, Strecke und Abflugzeit
     */
    @Override
    public String toString() {
        return nummer + " | Zürich → " + ziel + " | Abflug " + abflug;
    }

    /** Verknüpft eine fluginterne Buchungsnummer mit einem {@link Passagier}. */
    private static class Buchung {
        /** Fortlaufende Nummer innerhalb dieses Flugs. */
        private final int nummer;
        /** Person, für die diese Buchung gilt. */
        private final Passagier passagier;

        /**
         * Ordnet die Buchungsnummer der reisenden Person zu.
         *
         * @param nummer die vom Flug vergebene Nummer
         * @param passagier die gebuchte Person
         */
        private Buchung(int nummer, Passagier passagier) {
            this.nummer = nummer;
            this.passagier = passagier;
        }

        /**
         * Formatiert einen Eintrag der Passagierliste.
         *
         * @return Buchungsnummer sowie ID und Name der Person
         */
        @Override
        public String toString() {
            return "Buchung " + nummer + " | " + passagier;
        }
    }
}

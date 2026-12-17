import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Gruppiert Flüge aus dem Katalog nach Flugnummer. Buchungen und Stornierungen
 * leitet der Zeitplan an den jeweils zuständigen {@link Flug} weiter.
 */
public class Zeitplan {
    /** Aufgenommene Flüge nach Flugnummer in der Reihenfolge ihrer Aufnahme. */
    private final Map<String, Flug> fluege = new LinkedHashMap<>();

    /** Erstellt einen leeren Zeitplan. */
    public Zeitplan() {
    }

    /**
     * Nimmt einen bestehenden Flug aus dem Katalog in den Zeitplan auf.
     *
     * @param flug der aufzunehmende Flug
     * @return {@code true} bei Aufnahme, {@code false} bei bereits geführter Flugnummer
     */
    public boolean nimmAuf(Flug flug) {
        return fluege.putIfAbsent(flug.getNummer(), flug) == null;
    }

    /**
     * Entfernt den Eintrag aus dem Zeitplan. Der Flug im Katalog behält seine Buchungen.
     *
     * @param flugnummer Nummer des zu entfernenden Flugs
     * @return {@code true}, wenn der Flug im Zeitplan stand, sonst {@code false}
     */
    public boolean entferne(String flugnummer) {
        return fluege.remove(flugnummer) != null;
    }

    /**
     * Liefert die aktuell im Zeitplan geführten Flüge in Aufnahmereihenfolge.
     *
     * @return eine unveränderbare Liste mit Referenzen auf die Flugobjekte
     */
    public List<Flug> getFluege() {
        return List.copyOf(fluege.values());
    }

    /**
     * Sucht einen Flug anhand seiner Nummer im Zeitplan.
     *
     * @param flugnummer gesuchte Flugnummer
     * @return der eingetragene Flug
     * @throws IllegalArgumentException wenn die Flugnummer im Zeitplan fehlt
     */
    public Flug findeFlug(String flugnummer) {
        Flug flug = fluege.get(flugnummer);
        if (flug == null) {
            throw new IllegalArgumentException("Dieser Flug steht nicht im Zeitplan.");
        }
        return flug;
    }

    /**
     * Sucht den Flug und delegiert die Buchung an {@link Flug#buche(Passagier)}.
     *
     * @param flugnummer Nummer des gewünschten Flugs
     * @param passagier zu buchende Person
     * @return {@code true} bei erfolgreicher Buchung, {@code false} bei Doppelbuchung
     * @throws IllegalArgumentException wenn die Flugnummer im Zeitplan fehlt
     */
    public boolean buche(String flugnummer, Passagier passagier) {
        Flug flug = findeFlug(flugnummer);
        return flug.buche(passagier);
    }

    /**
     * Sucht den Flug und delegiert die Stornierung an {@link Flug#storniere(String)}.
     *
     * @param flugnummer Nummer des gebuchten Flugs
     * @param passagierId ID der Person, deren Buchung storniert werden soll
     * @return {@code true} nach dem Entfernen einer Buchung, sonst {@code false}
     * @throws IllegalArgumentException wenn die Flugnummer im Zeitplan fehlt
     */
    public boolean storniere(String flugnummer, String passagierId) {
        Flug flug = findeFlug(flugnummer);
        return flug.storniere(passagierId);
    }
}

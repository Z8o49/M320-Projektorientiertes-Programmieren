import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Zeitplan {
    private final Map<String, Flug> fluege = new LinkedHashMap<>();

    // Der Aufrufer übergibt einen bereits existierenden Flug aus dem Katalog.
    public boolean nimmAuf(Flug flug) {
        return fluege.putIfAbsent(flug.getNummer(), flug) == null;
    }

    public boolean entferne(String flugnummer) {
        return fluege.remove(flugnummer) != null;
    }

    public List<Flug> getFluege() {
        return List.copyOf(fluege.values());
    }

    public Flug findeFlug(String flugnummer) {
        Flug flug = fluege.get(flugnummer);
        if (flug == null) {
            throw new IllegalArgumentException("Dieser Flug steht nicht im Zeitplan.");
        }
        return flug;
    }

    public boolean buche(String flugnummer, Passagier passagier) {
        Flug flug = findeFlug(flugnummer);
        return flug.buche(passagier);
    }

    public boolean storniere(String flugnummer, String passagierId) {
        Flug flug = findeFlug(flugnummer);
        return flug.storniere(passagierId);
    }
}

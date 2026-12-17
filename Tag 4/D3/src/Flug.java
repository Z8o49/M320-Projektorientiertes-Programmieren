import java.time.LocalTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Flug {
    private final String nummer;
    private final String ziel;
    private final String zielcode;
    private final LocalTime abflug;
    private final Map<String, Buchung> buchungen = new LinkedHashMap<>();
    private int naechsteBuchungsnummer = 1;

    public Flug(String nummer, String ziel, String zielcode, LocalTime abflug) {
        this.nummer = nummer;
        this.ziel = ziel;
        this.zielcode = zielcode;
        this.abflug = abflug;
    }

    public String getNummer() {
        return nummer;
    }

    /** Vierstellige ICAO-Kennung der Wetterstation am Zielflughafen. */
    public String getZielcode() {
        return zielcode;
    }

    public boolean buche(Passagier passagier) {
        if (buchungen.containsKey(passagier.getId())) {
            return false;
        }
        // Jede Buchung gehört genau zu diesem Flug und bekommt dort ihre Nummer.
        Buchung buchung = new Buchung(naechsteBuchungsnummer, passagier);
        buchungen.put(passagier.getId(), buchung);
        naechsteBuchungsnummer++;
        return true;
    }

    public boolean storniere(String passagierId) {
        return buchungen.remove(passagierId) != null;
    }

    public List<String> gibPassagierliste() {
        List<String> zeilen = new ArrayList<>();
        for (Buchung buchung : buchungen.values()) {
            zeilen.add(buchung.toString());
        }
        return zeilen;
    }

    @Override
    public String toString() {
        return nummer + " | Zürich → " + ziel + " | Abflug " + abflug;
    }

    // Nur ein Flug kann seine Buchungen erzeugen und verwalten.
    private static class Buchung {
        private final int nummer;
        private final Passagier passagier;

        private Buchung(int nummer, Passagier passagier) {
            this.nummer = nummer;
            this.passagier = passagier;
        }

        @Override
        public String toString() {
            return "Buchung " + nummer + " | " + passagier;
        }
    }
}

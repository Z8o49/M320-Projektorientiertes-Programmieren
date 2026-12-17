import java.io.IOException;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Verwaltet die Tagesplanung und vermittelt zwischen Menü, Flügen und Wetterdienst. */
public class Zeitplan {
    private final List<Flug> katalog = List.of(
            new Flug("LX100", "Berlin", "EDDB", LocalTime.of(9, 15)),
            new Flug("LX200", "Rom", "LIRF", LocalTime.of(13, 40)));
    private final List<Passagier> personen = List.of(
            new Passagier("P01", "Lea Meier"),
            new Passagier("P02", "Noah Keller"),
            new Passagier("P03", "Mina Rossi"));
    private final Map<String, Flug> fluege = new LinkedHashMap<>();
    private final Wetterdienst wetterdienst;

    public Zeitplan(Wetterdienst wetterdienst) {
        this.wetterdienst = wetterdienst;
        for (Flug flug : katalog) {
            fluege.put(flug.getNummer(), flug);
        }
        fluege.get("LX100").buche(personen.get(0));
    }

    public List<Flug> getFluege() {
        return List.copyOf(fluege.values());
    }

    public List<Flug> getKatalog() {
        return katalog;
    }

    public List<Passagier> getPersonen() {
        return personen;
    }

    public Flug findeFlug(String eingabe) throws EingabeException {
        String nummer = flugnummer(eingabe);
        Flug flug = fluege.get(nummer);
        if (flug == null) {
            throw new EingabeException("Flug " + nummer + " steht nicht im Zeitplan.");
        }
        return flug;
    }

    public void buche(String flugnummer, String passagierId) throws EingabeException {
        Flug flug = findeFlug(flugnummer);
        Passagier person = findePerson(passagierId);
        if (!flug.buche(person)) {
            throw new EingabeException(person.getId() + " ist auf " + flug.getNummer() + " bereits gebucht.");
        }
    }

    public void storniere(String flugnummer, String passagierId) throws EingabeException {
        Flug flug = findeFlug(flugnummer);
        Passagier person = findePerson(passagierId);
        if (!flug.storniere(person.getId())) {
            throw new EingabeException("Für diese Person besteht auf diesem Flug keine Buchung.");
        }
    }

    public void entferne(String eingabe) throws EingabeException {
        Flug flug = findeFlug(eingabe);
        fluege.remove(flug.getNummer());
    }

    public void nimmAuf(String eingabe) throws EingabeException {
        String nummer = flugnummer(eingabe);
        for (Flug flug : katalog) {
            if (flug.getNummer().equals(nummer)) {
                if (fluege.putIfAbsent(nummer, flug) != null) {
                    throw new EingabeException(nummer + " steht bereits im Zeitplan.");
                }
                return;
            }
        }
        throw new EingabeException("Im Flugkatalog fehlt der Flug " + nummer + ".");
    }

    /** Übergibt die Stationskennung an den externen Dienst. */
    public String wetterFuer(String flugnummer) throws EingabeException, IOException, InterruptedException {
        Flug flug = findeFlug(flugnummer);
        return wetterdienst.holeBericht(flug.getZielcode());
    }

    private Passagier findePerson(String eingabe) throws EingabeException {
        String id = eingabe.strip().toUpperCase(Locale.ROOT);
        if (!id.matches("P[0-9]{2}")) {
            throw new EingabeException("Eine Passagier-ID besteht aus P und zwei Ziffern, zum Beispiel P01.");
        }
        for (Passagier person : personen) {
            if (person.getId().equals(id)) {
                return person;
            }
        }
        throw new EingabeException("Die Passagier-ID " + id + " ist nicht registriert.");
    }

    private String flugnummer(String eingabe) throws EingabeException {
        String nummer = eingabe.strip().toUpperCase(Locale.ROOT);
        if (!nummer.matches("LX[0-9]{3}")) {
            throw new EingabeException("Eine Flugnummer im Tagesplan hat das Format LX100.");
        }
        return nummer;
    }
}

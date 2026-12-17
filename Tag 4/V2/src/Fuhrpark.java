import java.util.ArrayList;
import java.util.List;

public class Fuhrpark {
    private final List<Lieferfahrzeug> fahrzeuge = new ArrayList<>();

    public void add(Lieferfahrzeug fahrzeug) {
        if (fahrzeug == null) {
            throw new IllegalArgumentException("Fahrzeug fehlt.");
        }
        if (findById(fahrzeug.getId()) != null) {
            throw new IllegalArgumentException("Diese ID existiert bereits.");
        }
        fahrzeuge.add(fahrzeug);
    }

    public Lieferfahrzeug findById(String id) {
        for (Lieferfahrzeug fahrzeug : fahrzeuge) {
            if (fahrzeug.getId().equals(id)) {
                return fahrzeug;
            }
        }
        return null;
    }

    public boolean removeById(String id) {
        Lieferfahrzeug fahrzeug = findById(id);
        return fahrzeug != null && fahrzeuge.remove(fahrzeug);
    }

    public void printAlle() {
        if (fahrzeuge.isEmpty()) {
            System.out.println("Keine Fahrzeuge vorhanden.");
        }
        for (Lieferfahrzeug fahrzeug : fahrzeuge) {
            System.out.println(fahrzeug.printOut());
        }
    }

    public List<Lieferfahrzeug> findeGeeigneteFahrzeuge(double distanzKm) {
        Lieferfahrzeug.pruefeNichtNegativ(distanzKm);
        List<Lieferfahrzeug> geeigneteFahrzeuge = new ArrayList<>();
        for (Lieferfahrzeug fahrzeug : fahrzeuge) {
            if (fahrzeug.kannLiefern(distanzKm)) {
                geeigneteFahrzeuge.add(fahrzeug);
            }
        }
        return geeigneteFahrzeuge;
    }

    public double berechneGesamtkosten(double distanzKm) {
        double gesamtkosten = 0;
        for (Lieferfahrzeug fahrzeug : findeGeeigneteFahrzeuge(distanzKm)) {
            gesamtkosten += fahrzeug.berechneKosten(distanzKm);
        }
        return gesamtkosten;
    }
}

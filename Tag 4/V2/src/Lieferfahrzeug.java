public abstract class Lieferfahrzeug {
    private final String id;
    private final String kennzeichen;
    private final double basisKostenProKm;
    private final double aktuellerKilometerstand;
    private boolean verfuegbar = true;

    protected Lieferfahrzeug(String id, String kennzeichen,
                             double basisKostenProKm, double aktuellerKilometerstand) {
        if (id == null || id.isBlank() || kennzeichen == null || kennzeichen.isBlank()) {
            throw new IllegalArgumentException("ID und Kennzeichen dürfen nicht leer sein.");
        }
        pruefeNichtNegativ(basisKostenProKm);
        pruefeNichtNegativ(aktuellerKilometerstand);
        this.id = id;
        this.kennzeichen = kennzeichen;
        this.basisKostenProKm = basisKostenProKm;
        this.aktuellerKilometerstand = aktuellerKilometerstand;
    }

    public String getId() {
        return id;
    }

    public boolean isVerfuegbar() {
        return verfuegbar;
    }

    protected double getBasisKostenProKm() {
        return basisKostenProKm;
    }

    protected static void pruefeNichtNegativ(double wert) {
        if (!Double.isFinite(wert) || wert < 0) {
            throw new IllegalArgumentException("Der Wert muss endlich und nicht negativ sein.");
        }
    }

    protected static boolean istGueltigeDistanz(double distanzKm) {
        return Double.isFinite(distanzKm) && distanzKm >= 0;
    }

    public abstract double berechneKosten(double distanzKm);

    public abstract boolean kannLiefern(double distanzKm);

    public void reservieren() {
        if (!verfuegbar) {
            throw new IllegalStateException("Das Fahrzeug ist bereits reserviert.");
        }
        verfuegbar = false;
    }

    public void freigeben() {
        if (verfuegbar) {
            throw new IllegalStateException("Das Fahrzeug ist bereits verfügbar.");
        }
        verfuegbar = true;
    }

    public String info() {
        return String.format("ID: %s | Kennzeichen: %s | Basis: %.2f CHF/km | Kilometerstand: %.1f km | %s",
                id, kennzeichen, basisKostenProKm, aktuellerKilometerstand,
                verfuegbar ? "Verfügbar" : "Reserviert");
    }

    public String printOut() {
        return info();
    }
}

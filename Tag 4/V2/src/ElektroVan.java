public class ElektroVan extends Lieferfahrzeug {
    private final double akkuProzent;
    private final double reichweiteKm;

    public ElektroVan(String id, String kennzeichen, double basisKostenProKm,
                      double aktuellerKilometerstand, double akkuProzent,
                      double reichweiteKm) {
        super(id, kennzeichen, basisKostenProKm, aktuellerKilometerstand);
        if (!Double.isFinite(akkuProzent) || akkuProzent < 0 || akkuProzent > 100) {
            throw new IllegalArgumentException("Akkustand muss zwischen 0 und 100 liegen.");
        }
        pruefeNichtNegativ(reichweiteKm);
        this.akkuProzent = akkuProzent;
        this.reichweiteKm = reichweiteKm;
    }

    public double getAktuelleReichweiteKm() {
        return reichweiteKm * akkuProzent / 100.0;
    }

    @Override
    public double berechneKosten(double distanzKm) {
        pruefeNichtNegativ(distanzKm);
        return distanzKm * getBasisKostenProKm() * 0.7;
    }

    @Override
    public boolean kannLiefern(double distanzKm) {
        return isVerfuegbar() && istGueltigeDistanz(distanzKm)
                && distanzKm <= getAktuelleReichweiteKm();
    }

    @Override
    public String printOut() {
        return "ElektroVan | " + super.printOut() + " | Akku: " + akkuProzent
                + "% | Aktuelle Reichweite: " + getAktuelleReichweiteKm() + " km";
    }
}

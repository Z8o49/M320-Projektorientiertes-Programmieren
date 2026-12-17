public class Lastenvelo extends Lieferfahrzeug {
    private final double maxDistanzKm;

    public Lastenvelo(String id, String kennzeichen, double basisKostenProKm,
                       double aktuellerKilometerstand, double maxDistanzKm) {
        super(id, kennzeichen, basisKostenProKm, aktuellerKilometerstand);
        pruefeNichtNegativ(maxDistanzKm);
        this.maxDistanzKm = maxDistanzKm;
    }

    @Override
    public double berechneKosten(double distanzKm) {
        pruefeNichtNegativ(distanzKm);
        return distanzKm * getBasisKostenProKm();
    }

    @Override
    public boolean kannLiefern(double distanzKm) {
        return isVerfuegbar() && istGueltigeDistanz(distanzKm)
                && distanzKm <= maxDistanzKm;
    }

    @Override
    public String printOut() {
        return "Lastenvelo | " + super.printOut() + " | Max. Distanz: " + maxDistanzKm + " km";
    }
}

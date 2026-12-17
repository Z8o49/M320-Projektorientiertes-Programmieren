public class Transporter extends Lieferfahrzeug {
    private final double maxNutzlastKg;
    private final double aktuelleLadungKg;

    public Transporter(String id, String kennzeichen, double basisKostenProKm,
                       double aktuellerKilometerstand, double maxNutzlastKg,
                       double aktuelleLadungKg) {
        super(id, kennzeichen, basisKostenProKm, aktuellerKilometerstand);
        if (!Double.isFinite(maxNutzlastKg) || maxNutzlastKg <= 0) {
            throw new IllegalArgumentException("Die maximale Nutzlast muss positiv sein.");
        }
        pruefeNichtNegativ(aktuelleLadungKg);
        this.maxNutzlastKg = maxNutzlastKg;
        this.aktuelleLadungKg = aktuelleLadungKg;
    }

    @Override
    public double berechneKosten(double distanzKm) {
        pruefeNichtNegativ(distanzKm);
        double ladungsfaktor = aktuelleLadungKg / maxNutzlastKg;
        return distanzKm * getBasisKostenProKm() * (1 + 0.2 * ladungsfaktor);
    }

    @Override
    public boolean kannLiefern(double distanzKm) {
        return isVerfuegbar() && istGueltigeDistanz(distanzKm)
                && aktuelleLadungKg <= maxNutzlastKg;
    }

    @Override
    public String printOut() {
        return "Transporter | " + super.printOut()
                + " | Ladung: " + aktuelleLadungKg + "/" + maxNutzlastKg + " kg";
    }
}

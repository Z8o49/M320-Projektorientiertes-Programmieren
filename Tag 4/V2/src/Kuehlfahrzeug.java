public class Kuehlfahrzeug extends Lieferfahrzeug {
    private final double temperatur;
    private final boolean kuehlungAktiv;

    public Kuehlfahrzeug(String id, String kennzeichen, double basisKostenProKm,
                         double aktuellerKilometerstand, double temperatur,
                         boolean kuehlungAktiv) {
        super(id, kennzeichen, basisKostenProKm, aktuellerKilometerstand);
        if (!Double.isFinite(temperatur)) {
            throw new IllegalArgumentException("Ungültige Temperatur.");
        }
        this.temperatur = temperatur;
        this.kuehlungAktiv = kuehlungAktiv;
    }

    @Override
    public double berechneKosten(double distanzKm) {
        pruefeNichtNegativ(distanzKm);
        double zuschlag = kuehlungAktiv ? 0.25 : 0.0;
        return distanzKm * (getBasisKostenProKm() + zuschlag);
    }

    @Override
    public boolean kannLiefern(double distanzKm) {
        return isVerfuegbar() && istGueltigeDistanz(distanzKm)
                && kuehlungAktiv && temperatur >= 0 && temperatur <= 8;
    }

    @Override
    public String printOut() {
        return "Kuehlfahrzeug | " + super.printOut()
                + " | Temperatur: " + temperatur + " °C | Kühlung aktiv: " + kuehlungAktiv;
    }
}

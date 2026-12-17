/** Meldet, dass eine Benutzereingabe oder eine gewünschte Buchung ungültig ist. */
public class EingabeException extends Exception {
    private static final long serialVersionUID = 1L;

    public EingabeException(String meldung) {
        super(meldung);
    }
}

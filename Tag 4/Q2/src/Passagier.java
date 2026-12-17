/** Beschreibt eine registrierte Person, die auf mehreren Flügen gebucht sein kann. */
public class Passagier {
    /** Kennung der Person im Passagierverzeichnis. */
    private final String id;
    /** Name für die Anzeige in der Passagierliste. */
    private final String name;

    /**
     * Legt eine Person mit der übergebenen Kennung an.
     *
     * @param id bereits vergebene Passagier-ID, zum Beispiel {@code P01}
     * @param name Name für die Anzeige
     */
    public Passagier(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Liefert den Schlüssel, unter dem ein Flug die Buchung dieser Person führt.
     *
     * @return die Passagier-ID
     */
    public String getId() {
        return id;
    }

    /**
     * Formatiert die Person für die Konsolenausgabe.
     *
     * @return Passagier-ID und Name, getrennt durch ein Leerzeichen
     */
    @Override
    public String toString() {
        return id + " " + name;
    }
}

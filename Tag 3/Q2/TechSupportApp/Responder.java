/**
 * Wählt anhand von Schlüsselwörtern eine Antwort auf eine Supportanfrage.
 */
public class Responder {
    /**
     * Erstellt einen Antwortgeber mit den vorgegebenen Supportantworten.
     */
    public Responder() {
    }

    /**
     * Sucht im Eingabetext nach einem bekannten Schlüsselwort. Die Suche beachtet
     * Gross- und Kleinschreibung. Eine leere Zeile führt zu einer Rückfrage, bei
     * einem unbekannten Thema wird die Standardantwort zurückgegeben.
     *
     * @param input vollständige Eingabezeile des Benutzers
     * @return Antwort zum ersten passenden Schlüsselwort in der Prüfreihenfolge,
     *         die Rückfrage oder die Standardantwort
     * @throws NullPointerException wenn {@code input} gleich {@code null} ist
     */
    public String generateResponse(String input) {
        if (input.isEmpty()) {
            return "Sie müssen mir schon eine Frage stellen das ich ihnen helfen kann :(";
        }

        // Die Reihenfolge bestimmt die Priorität: Bei "Drucker am PC" gewinnt "PC".
        if (input.contains("PC")) {
            return "Oh sieht nach einem PC Problem aus...";
        }
        if (input.contains("Hilfe")) {
            return "Haben sie versucht den PC aus und wieder an zu schalten?";
        }
        if (input.contains("Drucker")) {
            return "Haben sie dem Drucker alles gegeben was er braucht?";
        }
        if (input.contains("bug")) {
            return "Haben sie versucht das Programm neu zu installieren?";
        }
        if (input.contains("dankeschön")) {
            return "Kein Problem, ich helfe gerne :)";
        }
        if (input.contains("anrufen")) {
            return "Tut mir leid wir sind nicht per Telefon erreichbar";
        }
        if (input.contains("internet")) {
            return "Haben sie schon versucht ihren Router neu zu starten?";
        }
        if (input.contains("Bildschirm")) {
            return "Vielleicht haben sie ihn nicht eingesteckt.";
        }

        return "Das Problem ist nicht lösbar schmeissen sie den PC weg";
    }
}

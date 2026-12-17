/**
 * Steuert das Supportgespräch. Ein {@link InputReader} liest die Eingaben
 * und ein {@link Responder} wählt die Antworten aus.
 */
public class SupportSystem {
    private final InputReader reader;
    private final Responder responder;

    /**
     * Erstellt den Eingabeleser und den Antwortgeber für das Gespräch.
     */
    public SupportSystem() {
        reader = new InputReader();
        responder = new Responder();
    }

    /**
     * Begrüsst den Benutzer und beantwortet seine Eingaben. Beginnt eine
     * Zeile mit {@code exit}, gibt das System die Verabschiedung aus.
     * Das Präfix wird in Kleinschreibung erwartet.
     */
    public void start() {
        printWelcome();
        boolean finished = false;

        while (!finished) {
            String input = reader.getInput();
            if (input.startsWith("exit")) {
                finished = true;
            } else {
                String response = responder.generateResponse(input);
                System.out.println(response);
            }
        }

        printGoodbye();
    }

    /**
     * Gibt die Begrüssung und den Hinweis zum Beenden des Gesprächs aus.
     */
    public void printWelcome() {
        System.out.println("Willkommen zum IT Support");
        System.out.println();
        System.out.println("Bitte lassen sie uns wissen was ihr Problem ist");
        System.out.println("Wir werden ihnen versuchen so gut wie es geht zu helfen");
        System.out.println("Bitte schreiben sie 'exit' um den IT Support zu beenden");
    }

    /**
     * Gibt die Verabschiedung auf der Konsole aus.
     */
    public void printGoodbye() {
        System.out.println("Ich hoffe ich konnte helfen :) Tschüss...");
    }
}

/**
 * Startpunkt für den IT-Support auf der Konsole.
 */
public class Starter {
    private Starter() {
    }

    /**
     * Erstellt das Supportsystem und startet das Gespräch.
     *
     * @param args Kommandozeilenargumente, die beim Start unberücksichtigt bleiben
     */
    public static void main(String[] args) {
        SupportSystem supportSystem = new SupportSystem();
        supportSystem.start();
    }
}

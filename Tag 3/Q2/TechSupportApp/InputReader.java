import java.util.Scanner;

/**
 * Liest die Problembeschreibungen des Benutzers von der Konsole.
 */
public class InputReader {
    private final Scanner reader;

    /**
     * Verbindet den Leser mit der Standardeingabe.
     */
    public InputReader() {
        reader = new Scanner(System.in);
    }

    /**
     * Zeigt die Eingabeaufforderung an und liest eine ganze Zeile.
     *
     * @return der eingegebene Text ohne Zeilenumbruch, bei einer leeren Zeile {@code ""}
     * @throws java.util.NoSuchElementException wenn die Standardeingabe beendet ist
     */
    public String getInput() {
        System.out.print("> ");
        return reader.nextLine();
    }
}

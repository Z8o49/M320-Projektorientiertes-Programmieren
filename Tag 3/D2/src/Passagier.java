/** Eine registrierte Person kann auf mehreren Flügen gebucht sein. */
public class Passagier {
    private final String id;
    private final String name;

    public Passagier(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + " " + name;
    }
}

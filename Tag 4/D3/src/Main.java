public class Main {
    public static void main(String[] args) {
        new Konsolenmenue(new Zeitplan(new Wetterdienst())).starte();
    }
}

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;

/** Holt die letzte veröffentlichte METAR-Meldung einer NOAA-Station über HTTPS. */
public class Wetterdienst {
    private final URI stationsverzeichnis;
    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(4))
            .build();

    public Wetterdienst() {
        this(URI.create("https://tgftp.nws.noaa.gov/data/observations/metar/stations/"));
    }

    Wetterdienst(URI stationsverzeichnis) {
        this.stationsverzeichnis = stationsverzeichnis;
    }

    public String holeBericht(String stationscode) throws IOException, InterruptedException {
        URI adresse = stationsverzeichnis.resolve(stationscode + ".TXT");
        HttpRequest anfrage = HttpRequest.newBuilder(adresse)
                .timeout(Duration.ofSeconds(8))
                .header("User-Agent", "M320-Flugverwaltung/1.0")
                .GET()
                .build();
        HttpResponse<String> antwort = client.send(anfrage,
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        if (antwort.statusCode() != 200) {
            throw new IOException("Wetterdienst meldet HTTP " + antwort.statusCode() + ".");
        }

        List<String> zeilen = antwort.body().strip().lines().toList();
        if (zeilen.size() < 2 || !zeilen.get(0).matches("[0-9]{4}/[0-9]{2}/[0-9]{2} [0-9]{2}:[0-9]{2}")
                || !zeilen.get(1).startsWith(stationscode + " ")) {
            throw new IOException("Die Antwort enthält keinen gültigen Stationsbericht für " + stationscode + ".");
        }
        return "Wetterbeobachtung vom " + zeilen.get(0) + " UTC\n" + zeilen.get(1);
    }
}

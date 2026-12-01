package lt.vu.currencyrates;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;

import javax.net.ssl.HttpsURLConnection;

public class DataLoader {

    public ArrayList<Currency> loadCurrencies() throws Exception {

        URL url = new URL("https://open.er-api.com/v6/latest/USD");

        HttpsURLConnection connection =
                (HttpsURLConnection) url.openConnection();

        BufferedReader reader =
                new BufferedReader(
                        new InputStreamReader(connection.getInputStream()));

        StringBuilder json = new StringBuilder();

        String line;

        while ((line = reader.readLine()) != null) {
            json.append(line);
        }

        reader.close();

        Parser parser = new Parser();

        return parser.parse(json.toString());
    }
}
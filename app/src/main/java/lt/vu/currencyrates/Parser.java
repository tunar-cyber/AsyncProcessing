package lt.vu.currencyrates;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Iterator;

public class Parser {

    public ArrayList<Currency> parse(String json) {

        ArrayList<Currency> currencies = new ArrayList<>();

        try {

            JSONObject root = new JSONObject(json);

            JSONObject rates = root.getJSONObject("rates");

            Iterator<String> keys = rates.keys();

            while (keys.hasNext()) {

                String code = keys.next();
                String rate = rates.getString(code);

                currencies.add(new Currency(code, rate));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return currencies;
    }
}
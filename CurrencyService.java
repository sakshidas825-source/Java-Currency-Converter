import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;


public class CurrencyService {

    private static final String API_URL =
            "https://open.er-api.com/v6/latest/USD";

    private static Map<String, Double> rates = new HashMap<>();

    public static void fetchRates() {

        try {
            URI uri = URI.create(API_URL);
            URL url = uri.toURL();
            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    conn.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            parseRates(response.toString());

        } catch (Exception e) {
            System.out.println("Error fetching rates: " + e.getMessage());
        }
    }

    private static void parseRates(String json) {

        rates.clear();

        // Very simple parsing (no external library)
        String ratesPart =
                json.split("\"rates\":\\{")[1].split("}")[0];

        String[] entries = ratesPart.split(",");

        for (String entry : entries) {

            String[] pair = entry.replace("\"", "").split(":");

            if (pair.length == 2) {
                rates.put(pair[0].trim(),
                        Double.parseDouble(pair[1].trim()));
            }
        }
    }

    public static double getRate(String currency) {
        return rates.getOrDefault(currency.toUpperCase(), -1.0);
    }

    public static boolean isValid(String currency) {
        return rates.containsKey(currency.toUpperCase());
    }

    public static void displayAvailableCurrencies() {

        System.out.println("\nAvailable Currencies:");

        int count = 0;

        for (String key : rates.keySet()) {
            System.out.print(key + "  ");
            count++;

            if (count % 10 == 0) System.out.println();
        }

        System.out.println("\n");
    }
}
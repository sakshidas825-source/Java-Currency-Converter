public class CurrencyConverter {

    public double convert(String from,
                          String to,
                          double amount) {

        double fromRate = CurrencyService.getRate(from);
        double toRate = CurrencyService.getRate(to);

        double usdAmount = amount / fromRate;

        return usdAmount * toRate;
    }
}
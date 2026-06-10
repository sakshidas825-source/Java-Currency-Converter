import java.util.Scanner;

public class Live {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CurrencyConverter converter = new CurrencyConverter();

        System.out.println("==================================");
        System.out.println("   LIVE CURRENCY CONVERTER");
        System.out.println("==================================");

        System.out.println("Fetching live exchange rates...\n");
        CurrencyService.fetchRates();

        boolean running = true;

        while (running) {

            CurrencyService.displayAvailableCurrencies();

            System.out.print("From Currency: ");
            String from = sc.nextLine().toUpperCase();

            while (!CurrencyService.isValid(from)) {
                System.out.print("Invalid. Enter again: ");
                from = sc.nextLine().toUpperCase();
            }

            System.out.print("To Currency: ");
            String to = sc.nextLine().toUpperCase();

            while (!CurrencyService.isValid(to)) {
                System.out.print("Invalid. Enter again: ");
                to = sc.nextLine().toUpperCase();
            }

            System.out.print("Amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            double result = converter.convert(from, to, amount);

            System.out.printf(
                    "\n%.2f %s = %.2f %s%n",
                    amount, from, result, to
            );

            System.out.print("\nConvert again? (Y/N): ");
            String choice = sc.nextLine();

            running = choice.equalsIgnoreCase("Y");

            System.out.println();
        }

        System.out.println("Thank you for using the Live Currency Converter!");
        sc.close();
    }
}
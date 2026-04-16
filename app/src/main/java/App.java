import javafx.application.Application;
import yahoofinance.YahooFinance;
import yahoofinance.Stock;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Queue;

public class App {

    public static void main(String[] args) {

        // Queue to store stock data
        Queue<String> stockQueue = new LinkedList<>();

        int count = 0; // limit number of API calls

        while (count < 5) {
            try {
                // Get Dow Jones Industrial Average (^DJI)
                Stock stock = YahooFinance.get("^DJI");

                if (stock != null && stock.getQuote() != null) {

                    // Get current price
                    BigDecimal price = stock.getQuote().getPrice();

                    // Get current time
                    LocalDateTime time = LocalDateTime.now();

                    // Store data
                    String data = "Time: " + time + " | Price: " + price;

                    stockQueue.add(data);

                    // Print output
                    System.out.println(data);

                } else {
                    System.out.println("Failed to fetch stock data");
                }

                // Wait 15 seconds (to avoid 429 error)
                Thread.sleep(30000);

                count++;

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Finished fetching stock data.");
    }
}
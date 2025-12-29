import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.HashMap;

public class TransactionAggregator {

    /**
     * Groups transactions by product ID and then aggregates total amounts by currency for each product.
     *
     * @param transactions A list of Transaction objects.
     * @return A map where the outer key is product ID, and the inner map contains currency to total amount.
     */
    public static Map<String, Map<String, Double>> aggregateByProductAndCurrency(List<Transaction> transactions) {
        if (transactions == null || transactions.isEmpty()) {
            return new HashMap<>();
        }for (Map.Entry<String, Map<String, Double>> entry : resultMap.entrySet()) {
            String productId = entry.getKey();
            Map<String, Double> currencyMap = entry.getValue();
            for (Map.Entry<String, Double> currencyEntry : currencyMap.entrySet()) {
                String currency = currencyEntry.getKey();
                Double totalAmount = currencyEntry.getValue();
                System.out.println("Product: " + productId + ", Currency: " + currency + ", Total Amount: " + totalAmount);
            }
        }
    }
    }

import java.util.List;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        MerchantKeywordRule foodRule =  new MerchantKeywordRule(
                "Food Delivery", List.of("Glovo", "Wolt")
        );
        MerchantKeywordRule groceriesRule =  new MerchantKeywordRule(
                "Groceries", List.of("Carrefour", "Spar")
        );

        LocalDate date = LocalDate.now();
        Transaction tx = new Transaction(
                date,
                "Carrefour",
                25.50,
                "Uncategorized"
        );

        try {
            MerchantKeywordRule invalidRule = new MerchantKeywordRule(
                    "Food Delivery",
                    List.of()
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        try {
            MerchantKeywordRule invalidRule = new MerchantKeywordRule(
                    "",
                    List.of("Glovo", "Wolt")
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        try {
            foodRule.matches(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
    }
}

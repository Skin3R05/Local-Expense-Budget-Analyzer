import java.util.List;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        MerchantKeywordRule foodRule =  new MerchantKeywordRule(
                "Food Delivery", List.of("Glovo", "Wolt")
        );

        LocalDate date = LocalDate.now();
        Transaction tx = new Transaction(
                date,
                "Carrefour",
                25.50,
                "Uncategorized"
        );

        System.out.println(foodRule.matches(tx));
        System.out.println(foodRule.getCategoryName());
    }
}

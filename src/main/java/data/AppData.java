package data;

import rules.ICategoryRule;
import rules.MerchantKeywordRule;

import java.nio.file.Path;
import java.util.List;

public final class AppData {
    private AppData() {}

    public static final Path DATA = Path.of("src/main/resources/data");
    public static final Path CSV = DATA.resolve("transactions.csv");
    public static final Path TEMPLATE = DATA.resolve("report.html");
    public static final Path REPORT = Path.of("target/transactions.html");
    public static final List<String> HEADER = List.of("date", "merchant", "amount", "category");
    public static final int SCALE = 2;

    public static final String UNKNOWN = "Uncategorized";
    public static final String FOOD = "Food Delivery";
    public static final String GROCERIES = "Groceries";
    public static final String TRANSPORT = "Transport";
    public static final String SUBSCRIPTIONS = "Subscriptions";
    public static final String HEALTH = "Health";

    public static final List<ICategoryRule> RULES = List.of(
            new MerchantKeywordRule(FOOD, List.of("Glovo", "Wolt")),
            new MerchantKeywordRule(GROCERIES, List.of("Carrefour", "Spar", "Goodwill")),
            new MerchantKeywordRule(TRANSPORT, List.of("Bolt", "Yandex Taxi")),
            new MerchantKeywordRule(SUBSCRIPTIONS, List.of("Netflix")),
            new MerchantKeywordRule(HEALTH, List.of("Pharmacy"))
    );

    public static final String BAD_RULE = "Enter a category and at least one keyword.";
    public static final String BAD_TRANSACTION = "Check the date, merchant and amount.";
    public static final String BAD_HEADER = "Expected columns: " + String.join(",", HEADER);
    public static final String BAD_ROW = "Check CSV row %d.";
    public static final String SAVED = "Report saved to %s%n";
}

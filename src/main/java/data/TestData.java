package data;

import org.testng.annotations.DataProvider;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;

import static data.AppData.*;

public final class TestData {
    private TestData() {}

    public static final String SCREENSHOT = "Failed test";
    public static final String PNG = "image/png";
    public static final String EXTENSION = ".png";
    public static final Path TEST_REPORT = Path.of("target/test-report.html");
    public static final List<String> EXPECTED = List.of(FOOD, GROCERIES, TRANSPORT, FOOD,
            GROCERIES, TRANSPORT, FOOD, GROCERIES, SUBSCRIPTIONS, HEALTH);
    public static final String TOTAL = "344.34";
    public static final String CATEGORY_CASES = "categories";
    public static final String BAD_CASES = "invalidRows";
    public static final String SEARCH_TEXT = "  gLoVo ";
    public static final String GLOVO = "Glovo";
    public static final String GLOVO_TOTAL = "45.40";
    public static final String HIGHEST = "high";
    public static final String LOWEST = "low";
    public static final String LARGEST = "Carrefour";
    public static final String SMALLEST = "Bolt";
    public static final String ZERO = "0.00";
    public static final String NO_RESULTS = "No transactions found.";
    public static final String BLANK = " ";
    public static final String CUSTOM = "Work";
    public static final String SHOP = "Shop, East";
    public static final String EXAMPLE = """
            date,merchant,amount,category
            2026-12-01,"Shop, East",7.10,
            2026-12-02,Glovo,1.00,Work
            2026-12-03,GLOVO Tbilisi,2.00,
            """;
    public static final String WRONG_HEADER = "merchant,amount";
    public static final String PREFIX = "date,merchant,amount,category\n";
    public static final String ROW_ERROR = "Check CSV row 2.";
    public static final List<String> INVALID_ROWS = List.of(
            "2026-12-01,Glovo,2.00",
            "2026-02-30,Glovo,2.00,",
            "2026-12-01, ,2.00,",
            "2026-12-01,Glovo,abc,",
            "2026-12-01,Glovo,1.234,"
    );

    public static final List<List<Object>> FILTERS = List.of(
            List.of(FOOD, 3, "76.40"),
            List.of(GROCERIES, 3, "191.45"),
            List.of(TRANSPORT, 2, "30.00"),
            List.of(SUBSCRIPTIONS, 1, "17.99"),
            List.of(HEALTH, 1, "28.50")
    );

    @DataProvider(name = CATEGORY_CASES)
    public static Iterator<Object[]> categories() {
        return FILTERS.stream().map(List::toArray).iterator();
    }

    @DataProvider(name = BAD_CASES)
    public static Iterator<String> invalidRows() {
        return INVALID_ROWS.iterator();
    }
}

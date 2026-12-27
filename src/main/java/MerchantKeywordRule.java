import java.util.List;
import java.util.Locale;

public class MerchantKeywordRule implements ICategoryRule{
    private final String categoryName;
    private final List<String> keywords;

    public MerchantKeywordRule(String categoryName, List<String> keywords) {
        if (categoryName == null || categoryName.isBlank()) {
            throw new IllegalArgumentException("Category name cannot be null or empty");
        }
        if (keywords == null || keywords.isEmpty()) {
            throw new IllegalArgumentException("Keywords cannot be null or empty");
        }
        for (String keyword : keywords) {
            if (keyword == null || keyword.isBlank()) {
                throw new IllegalArgumentException("Keywords cannot contain null or blank values");
            }
        }
        this.keywords = List.copyOf(keywords);
        this.categoryName = categoryName.trim();
    }

    @Override
    public String getCategoryName() {
        return categoryName;
    }

    @Override
    public boolean matches(Transaction tx) {
        if (tx == null) {
            throw new IllegalArgumentException("Transaction cannot be null");
        }
        for (String keyword : keywords) {
            if (tx.getMerchant().toLowerCase(Locale.ROOT).contains(keyword.toLowerCase(Locale.ROOT))) {
                return true;
            }
        }
        return false;
    }
}

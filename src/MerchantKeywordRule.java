import java.util.List;
import java.util.Locale;

public class MerchantKeywordRule implements ICategoryRule{
    private final String categoryName;
    private final List<String> keywords;

    public MerchantKeywordRule(String categoryName, List<String> keywords) {
        this.categoryName = categoryName;
        this.keywords = List.copyOf(keywords);
    }

    @Override
    public String getCategoryName() {
        return categoryName;
    }

    @Override
    public boolean matches(Transaction tx) {
        for (String keyword : keywords) {
            if (tx.getMerchant().toLowerCase(Locale.ROOT).contains(keyword.toLowerCase(Locale.ROOT))) {
                return true;
            }
        }
        return false;
    }
}

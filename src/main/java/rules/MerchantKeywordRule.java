package rules;

import model.Transaction;
import java.util.List;
import java.util.Locale;

import static data.AppData.*;

public final class MerchantKeywordRule implements ICategoryRule {
    private final String category;
    private final List<String> keywords;

    public MerchantKeywordRule(String category, List<String> keywords) {
        if (category == null || category.isBlank() || keywords == null || keywords.isEmpty()
                || keywords.stream().anyMatch(k -> k == null || k.isBlank())) {
            throw new IllegalArgumentException(BAD_RULE);
        }
        this.category = category.strip();
        this.keywords = keywords.stream().map(k -> k.strip().toLowerCase(Locale.ROOT)).toList();
    }

    @Override
    public String getCategoryName() {
        return category;
    }

    @Override
    public boolean matches(Transaction tx) {
        if (tx == null) throw new IllegalArgumentException(BAD_TRANSACTION);
        String merchant = tx.merchant().toLowerCase(Locale.ROOT);
        return keywords.stream().anyMatch(merchant::contains);
    }
}

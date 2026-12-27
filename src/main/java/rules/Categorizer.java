package rules;

import model.Transaction;

import static data.AppData.*;

public final class Categorizer {
    public String categoryFor(Transaction tx) {
        if (!UNKNOWN.equalsIgnoreCase(tx.category())) return tx.category();
        return RULES.stream()
                .filter(rule -> rule.matches(tx))
                .map(ICategoryRule::getCategoryName)
                .findFirst()
                .orElse(UNKNOWN);
    }
}

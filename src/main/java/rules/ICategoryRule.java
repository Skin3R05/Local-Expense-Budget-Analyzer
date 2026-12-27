package rules;

import model.Transaction;

public interface ICategoryRule {
    String getCategoryName();
    boolean matches(Transaction tx);
}

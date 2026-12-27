public interface ICategoryRule {
    String getCategoryName();
    boolean matches(Transaction tx);
}

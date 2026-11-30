import java.time.LocalDate;

public class Transaction {
    //date merchant amount category
    private final LocalDate date;
    private final String merchant;
    private final double amount;
    private final String category;

    public Transaction(LocalDate date, String merchant, double amount, String category) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        if (merchant == null || merchant.isBlank()) {
            throw new IllegalArgumentException("Merchant cannot be null or blank");
        }
        if (!Double.isFinite(amount)) {
            throw new IllegalArgumentException("Invalid amount");
        }

        this.date = date;
        this.merchant = merchant.trim();
        this.amount = amount;
        this.category = (category == null || category.isBlank()) ? "Uncategorized" : category.trim();
    }

    public LocalDate getDate() {
        return date;
    }

    public String getMerchant() {
        return merchant;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString(){
        return date.toString() + " " + merchant + " " + amount + " " + category;
    }

}

import java.time.LocalDate;

public class Transaction {
    //date merchant amount category
    private LocalDate date;
    private String merchant;
    private double amount;
    private String category;

    public Transaction(LocalDate date, String merchant, double amount, String category) {
        if (merchant == null || merchant.isBlank()) {
            throw new IllegalArgumentException("Merchant cannot be null or blank");
        }
        if (!Double.isFinite(amount)) {
            throw new IllegalArgumentException("Invalid amount");
        }

        this.date = date;
        this.merchant = merchant;
        this.amount = amount;
        this.category = category;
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

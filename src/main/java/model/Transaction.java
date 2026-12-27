package model;

import java.math.BigDecimal;
import java.time.LocalDate;

import static data.AppData.*;

public record Transaction(LocalDate date, String merchant, BigDecimal amount, String category) {
    public Transaction {
        if (date == null || merchant == null || merchant.isBlank() || amount == null) {
            throw new IllegalArgumentException(BAD_TRANSACTION);
        }
        merchant = merchant.strip();
        amount = amount.setScale(SCALE);
        category = category == null || category.isBlank() ? UNKNOWN : category.strip();
    }
}

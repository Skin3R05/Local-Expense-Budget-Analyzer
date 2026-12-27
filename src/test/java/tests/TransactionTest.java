package tests;

import data.TestData;
import model.Transaction;
import org.testng.annotations.Test;
import report.CsvTransactionReader;
import rules.Categorizer;
import rules.MerchantKeywordRule;

import java.io.*;
import java.util.List;

import static data.AppData.*;
import static data.TestData.*;
import static org.testng.Assert.*;

public class TransactionTest {
    private final CsvTransactionReader reader = new CsvTransactionReader();
    private final Categorizer categorizer = new Categorizer();

    @Test
    public void readsQuotedNamesAndKeepsUnknownShops() throws IOException {
        Transaction tx = reader.readTransactions(new StringReader(EXAMPLE)).getFirst();
        assertEquals(tx.merchant(), SHOP);
        assertEquals(categorizer.categoryFor(tx), UNKNOWN);
    }

    @Test
    public void keepsManualCategories() throws IOException {
        var rows = reader.readTransactions(new StringReader(EXAMPLE));
        assertEquals(categorizer.categoryFor(rows.get(1)), CUSTOM);
    }

    @Test
    public void matchesPartOfTheNameInAnyCase() throws IOException {
        var rows = reader.readTransactions(new StringReader(EXAMPLE));
        assertEquals(categorizer.categoryFor(rows.getLast()), FOOD);
    }

    @Test
    public void rejectsWrongHeaders() {
        var error = expectThrows(IOException.class,
                () -> reader.readTransactions(new StringReader(WRONG_HEADER)));
        assertEquals(error.getMessage(), BAD_HEADER);
    }

    @Test(dataProvider = BAD_CASES, dataProviderClass = TestData.class)
    public void reportsBadRows(String row) {
        var error = expectThrows(IOException.class,
                () -> reader.readTransactions(new StringReader(PREFIX + row)));
        assertEquals(error.getMessage(), ROW_ERROR, row);
    }

    @Test
    public void rejectsBadRules() {
        expectThrows(IllegalArgumentException.class, () -> new MerchantKeywordRule(FOOD, List.of()));
        expectThrows(IllegalArgumentException.class, () -> new MerchantKeywordRule(BLANK, List.of(GLOVO)));
        expectThrows(IllegalArgumentException.class, () -> new MerchantKeywordRule(FOOD, List.of(BLANK)));
        expectThrows(IllegalArgumentException.class, () -> RULES.getFirst().matches(null));
    }
}

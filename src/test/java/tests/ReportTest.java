package tests;

import base.ReportSetup;
import data.TestData;
import org.testng.annotations.Test;
import java.util.Collections;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static data.AppData.*;
import static data.TestData.*;

public class ReportTest extends ReportSetup {
    @Test
    public void showsAllTransactions() {
        assertThat(report.rows).hasCount(EXPECTED.size());
        assertThat(report.count).hasText(String.valueOf(EXPECTED.size()));
        assertThat(report.total).hasText(TOTAL);
        assertThat(report.categories).hasText(EXPECTED.toArray(String[]::new));
    }

    @Test(dataProvider = CATEGORY_CASES, dataProviderClass = TestData.class)
    public void filtersByCategory(String category, int count, String amount) {
        steps.selectCategory(category);
        assertThat(report.count).hasText(String.valueOf(count));
        assertThat(report.categories).hasText(Collections.nCopies(count, category).toArray(String[]::new));
        assertThat(report.total).hasText(amount);
    }

    @Test
    public void searchesByMerchant() {
        steps.search(SEARCH_TEXT);
        assertThat(report.merchants).hasText(new String[]{GLOVO, GLOVO});
        assertThat(report.total).hasText(GLOVO_TOTAL);
    }

    @Test
    public void showsNoMatches() {
        steps.selectCategory(GROCERIES).search(GLOVO);
        assertThat(report.rows).hasCount(0);
        assertThat(report.empty).isVisible();
        assertThat(report.empty).hasText(NO_RESULTS);
        assertThat(report.total).hasText(ZERO);
    }

    @Test
    public void sortsByAmount() {
        steps.sortBy(HIGHEST);
        assertThat(report.merchants.first()).hasText(LARGEST);
        steps.sortBy(LOWEST);
        assertThat(report.merchants.first()).hasText(SMALLEST);
        assertThat(report.total).hasText(TOTAL);
    }

    @Test
    public void resetsTheReport() {
        steps.sortBy(HIGHEST).selectCategory(GROCERIES).search(GLOVO);
        assertThat(report.empty).isVisible();
        steps.reset();
        assertThat(report.rows).hasCount(EXPECTED.size());
        assertThat(report.merchants.first()).hasText(GLOVO);
        assertThat(report.total).hasText(TOTAL);
        assertThat(report.empty).isHidden();
    }
}

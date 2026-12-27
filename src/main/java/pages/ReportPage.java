package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static data.Ui.*;

public final class ReportPage {
    public final Locator search, category, sort, reset;
    public final Locator rows, merchants, categories, total, count, empty;

    public ReportPage(Page page) {
        search = page.locator(SEARCH);
        category = page.locator(CATEGORY);
        sort = page.locator(SORT);
        reset = page.locator(RESET);
        rows = page.locator(ROWS);
        merchants = page.locator(MERCHANTS);
        categories = page.locator(CATEGORIES);
        total = page.locator(TOTAL);
        count = page.locator(COUNT);
        empty = page.locator(EMPTY);
    }
}

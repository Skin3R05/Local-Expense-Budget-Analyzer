package steps;

import com.microsoft.playwright.Page;
import pages.ReportPage;
import java.nio.file.Path;

public final class ReportSteps {
    private final Page page;
    private final ReportPage report;

    public ReportSteps(Page page, ReportPage report) {
        this.page = page;
        this.report = report;
    }

    public ReportSteps open(Path file) {
        page.navigate(file.toUri().toString());
        return this;
    }

    public ReportSteps search(String merchant) {
        report.search.fill(merchant);
        return this;
    }

    public ReportSteps selectCategory(String category) {
        report.category.selectOption(category);
        return this;
    }

    public ReportSteps sortBy(String order) {
        report.sort.selectOption(order);
        return this;
    }

    public ReportSteps reset() {
        report.reset.click();
        return this;
    }
}

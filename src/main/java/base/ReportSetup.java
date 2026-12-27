package base;

import com.microsoft.playwright.*;
import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.ReportPage;
import report.CsvTransactionReader;
import report.ReportWriter;
import steps.ReportSteps;

import java.io.*;

import static data.AppData.*;
import static data.TestData.*;

public abstract class ReportSetup {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    protected ReportPage report;
    protected ReportSteps steps;

    @BeforeClass
    public void start() throws IOException {
        var transactions = new CsvTransactionReader().readTransactions(CSV);
        new ReportWriter().write(transactions, TEST_REPORT);
        playwright = Playwright.create();
        browser = playwright.chromium().launch();
    }

    @BeforeMethod
    public void openReport() {
        context = browser.newContext();
        page = context.newPage();
        report = new ReportPage(page);
        steps = new ReportSteps(page, report).open(TEST_REPORT);
    }

    @AfterMethod(alwaysRun = true)
    public void closeTab(ITestResult result) {
        try {
            if (!result.isSuccess() && page != null && !page.isClosed()) {
                byte[] image = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
                Allure.addAttachment(SCREENSHOT, PNG, new ByteArrayInputStream(image), EXTENSION);
            }
        } finally {
            if (context != null) context.close();
        }
    }

    @AfterClass(alwaysRun = true)
    public void stop() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}

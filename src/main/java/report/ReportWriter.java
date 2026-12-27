package report;

import model.Transaction;
import org.jsoup.Jsoup;
import rules.Categorizer;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.TreeSet;

import static data.AppData.TEMPLATE;
import static data.Ui.*;

public final class ReportWriter {
    private final Categorizer categorizer = new Categorizer();

    public void write(List<Transaction> transactions, Path output) throws IOException {
        var document = Jsoup.parse(Files.readString(TEMPLATE));
        var body = document.expectFirst(BODY);
        var select = document.expectFirst(CATEGORY);
        var categories = new TreeSet<String>();

        for (Transaction tx : transactions) {
            String category = categorizer.categoryFor(tx);
            categories.add(category);
            var row = body.appendElement(ROW).attr(CENTS, tx.amount().unscaledValue().toString());
            row.appendElement(CELL).text(tx.date().toString());
            row.appendElement(CELL).text(tx.merchant());
            row.appendElement(CELL).text(category);
            row.appendElement(CELL).text(tx.amount().toPlainString());
        }
        categories.forEach(name -> select.appendElement(OPTION).text(name));
        Files.createDirectories(output.toAbsolutePath().getParent());
        Files.writeString(output, document.outerHtml());
    }
}

package report;

import java.io.IOException;
import java.nio.file.Path;

import static data.AppData.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Path source = args.length == 0 ? CSV : Path.of(args[0]);
        var transactions = new CsvTransactionReader().readTransactions(source);
        new ReportWriter().write(transactions, REPORT);
        System.out.printf(SAVED, REPORT.toAbsolutePath());
    }
}

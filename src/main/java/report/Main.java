package report;

import rules.Categorizer;

import java.io.IOException;
import java.nio.file.Path;

import static data.AppData.CSV;

public class Main {
    public static void main(String[] args) throws IOException {
        Path source = args.length == 0 ? CSV : Path.of(args[0]);
        var transactions = new CsvTransactionReader().readTransactions(source);
        var categorizer = new Categorizer();
        for (var tx : transactions) {
            System.out.println(tx.merchant() + " - " + categorizer.categoryFor(tx));
        }
    }
}

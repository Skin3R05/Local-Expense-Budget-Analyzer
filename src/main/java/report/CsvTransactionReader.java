package report;

import model.Transaction;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.*;
import java.math.BigDecimal;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import static data.AppData.*;

public final class CsvTransactionReader {
    public List<Transaction> readTransactions(Path file) throws IOException {
        return readTransactions(Files.newBufferedReader(file));
    }

    public List<Transaction> readTransactions(Reader input) throws IOException {
        try (input; var csv = CSVFormat.DEFAULT.parse(input)) {
            var rows = csv.iterator();
            if (!rows.hasNext() || !rows.next().toList().equals(HEADER)) {
                throw new IOException(BAD_HEADER);
            }
            List<Transaction> result = new ArrayList<>();
            while (rows.hasNext()) {
                CSVRecord row = rows.next();
                String error = BAD_ROW.formatted(row.getRecordNumber());
                if (row.size() != HEADER.size()) throw new IOException(error);
                try {
                    result.add(new Transaction(LocalDate.parse(row.get(0).strip()),
                            row.get(1), new BigDecimal(row.get(2).strip()), row.get(3)));
                } catch (DateTimeParseException | IllegalArgumentException | ArithmeticException e) {
                    throw new IOException(error, e);
                }
            }
            return List.copyOf(result);
        } catch (UncheckedIOException e) {
            throw e.getCause();
        }
    }
}

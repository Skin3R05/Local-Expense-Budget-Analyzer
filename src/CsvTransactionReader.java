import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class CsvTransactionReader {
    public List<Transaction> readTransactions(String filePath) throws IOException{
        List<Transaction> transactions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String header = reader.readLine();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",", -1);
                if (fields.length != 4) {
                    System.out.println("Invalid CSV row: " + line);
                    continue;
                }
                LocalDate date = LocalDate.parse(fields[0]);
                double amount = Double.parseDouble(fields[2]);
                String category = fields[3];
                String merchant = fields[1];
                Transaction transaction = new Transaction(date, merchant, amount, category);
                transactions.add(transaction);
            }
        }
        return transactions;
    }
}

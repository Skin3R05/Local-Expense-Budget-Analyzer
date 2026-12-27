# Transaction Tracker

This Java app reads a CSV file and builds a report you can open in your browser.
Search by merchant, filter by category, or sort by amount. The total changes as you filter.

![Transaction report](report.png)

## Run the app

Use JDK 21. The Maven wrapper downloads Maven for you. Run these commands from the project root.

```sh
./mvnw compile exec:java -Dexec.mainClass=report.Main
```

Open `target/transactions.html`. The sample has 10 transactions and a total of 344.34.

Keep the sample file for tests. To try your own CSV, put it in the ignored
`private` folder and run the command below. The report contains all input rows.
Keep real data and reports out of public repositories.

```sh
./mvnw compile exec:java -Dexec.mainClass=report.Main "-Dexec.args=private/my.csv"
```

Use the header `date,merchant,amount,category`, ISO dates and a decimal point.
Use one currency per file. Amounts must fit two decimal places.
The first matching keyword sets a missing category. Manual categories stay the same.

## Run the tests

```sh
./mvnw compile exec:java -Dexec.mainClass=com.microsoft.playwright.CLI "-Dexec.args=install chromium"
./mvnw test
```

TestNG runs 10 checks for CSV and category rules and 10 Playwright checks in Chromium.
Each browser test gets a new context. Failed browser tests attach a screenshot to Allure.
Open `target/surefire-reports/index.html` or use the Allure 2 CLI.

```sh
allure serve target/allure-results
```

## Code

- `data` holds constants and test cases.
- `model` and `rules` handle transactions and categories.
- `report` reads the CSV and builds the HTML.
- `pages` holds locators. `steps` holds browser actions.
- `base` opens and closes the browser.
- `src/test/java/tests` holds the tests.

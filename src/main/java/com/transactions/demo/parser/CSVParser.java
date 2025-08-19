package com.transactions.demo.parser;

import com.transactions.demo.model.Transaction;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// parser for CSV file
public class CSVParser implements TransactionParser {
    @Override
    public List<Transaction> parse(InputStream inputStream) throws Exception {
        List<Transaction> transactions = new ArrayList<>();
        Iterable<CSVRecord> records =
                CSVFormat.DEFAULT
                        .withFirstRecordAsHeader()
                        .parse(new InputStreamReader(inputStream));

        // Create a new transaction object for each csv record
        for (CSVRecord record : records) {
            Transaction t = new Transaction();
            t.setReference(Long.valueOf(record.get("Reference")));
            t.setAccountNumber(record.get("AccountNumber"));
            t.setDescription(record.get("Description"));
            t.setStartBalance(new BigDecimal(record.get("Start Balance")));
            t.setMutation(new BigDecimal(record.get("Mutation")));
            t.setEndBalance(new BigDecimal(record.get("End Balance")));
            transactions.add(t);
        }
        return transactions;
    }
}


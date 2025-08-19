package com.transactions.demo.service;

import com.transactions.demo.model.Report;
import com.transactions.demo.model.ReportItem;
import com.transactions.demo.model.Transaction;
import com.transactions.demo.parser.TransactionParser;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public  class ValidationServiceImpl implements ValidationService{
    List<Transaction> transactions;
    Set<Long> seenRefIds  ;
    List<ReportItem> failedTransactions ;

    @Override
    public Report validate(InputStream inputStream, TransactionParser parser) throws Exception {
        transactions = parser.parse(inputStream);
        seenRefIds = new HashSet<>();
        failedTransactions = new ArrayList<>();

        for(Transaction t : transactions){
            boolean duplicateRef = !seenRefIds.add(t.getReference());

            BigDecimal expected = t.getStartBalance().add(t.getMutation());
            boolean validBalance = expected.compareTo(t.getEndBalance())==0;

            if (duplicateRef || !validBalance) {
                failedTransactions.add(new ReportItem(t.getReference(), t.getDescription()));
            }

        }
       return new Report(failedTransactions);
    }
}

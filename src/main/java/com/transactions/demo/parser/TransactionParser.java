package com.transactions.demo.parser;

import com.transactions.demo.model.Transaction;

import java.io.InputStream;
import java.util.List;


// interface for different file type parsers.
public interface TransactionParser {
    List<Transaction> parse(InputStream inputStream) throws Exception;
}

package com.transactions.demo.parser;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.transactions.demo.model.Transaction;

import java.io.InputStream;
import java.util.List;

// parser for JSON file
public class JSONParser implements TransactionParser {

    private final ObjectMapper mapper = new ObjectMapper();
    @Override
    public List<Transaction> parse(InputStream inputStream) throws Exception {
        return mapper.readValue(inputStream, new TypeReference<List<Transaction>>() {});
    }
}

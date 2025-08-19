package com.transactions.demo.parser;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.transactions.demo.model.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.List;

// parser for JSON file
public class JSONParser implements TransactionParser {
    private static final Logger log = LoggerFactory.getLogger(JSONParser.class);

    private final ObjectMapper mapper = new ObjectMapper();
    @Override
    public List<Transaction> parse(InputStream inputStream) throws Exception {
        List<Transaction> transactions = mapper.readValue(inputStream, new TypeReference<List<Transaction>>() {});
        log.info("Parsed {} transaction(s) from JSON", transactions.size());
        return transactions;
    }
}

package com.transactions.demo;

import com.transactions.demo.model.Transaction;
import com.transactions.demo.parser.CSVParser;
import com.transactions.demo.parser.JSONParser;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

// test parser functions
class ParserTests {


    @Test
    void shouldParseCSVFile() throws Exception {
        String csvContent =
                "Reference,AccountNumber,Description,Start Balance,Mutation,End Balance\n" +
                        "12345,NL69ABNA0123456789,Test description,100.0,-10.00,90.0\n";

        CSVParser parser = new CSVParser();
        List<Transaction> result = parser.parse(
                new ByteArrayInputStream(csvContent.getBytes()));

        assertEquals(1, result.size());
        Transaction t = result.get(0);
        assertEquals(12345L, t.getReference());
        assertEquals("NL69ABNA0123456789", t.getAccountNumber());
        assertEquals("Test description", t.getDescription());
    }
    @Test
    void shouldParseJSONFile() throws Exception {
        String json = """
          [
            {
               "reference": "12345",
               "accountNumber": "NL69ABNA0123456789",
               "description": "Test description",
               "startBalance": 100.0,
               "mutation": -1.0,
               "endBalance": 99.0
            }
          ]
        """;

        JSONParser parser = new JSONParser();
        List<Transaction> result = parser.parse(
                new ByteArrayInputStream(json.getBytes()));
        Transaction t = result.get(0);
        assertEquals(1, result.size());
        assertEquals(12345L, t.getReference());
        assertEquals("NL69ABNA0123456789", t.getAccountNumber());
        assertEquals("Test description", t.getDescription());
    }


}
package com.transactions.demo;

import com.transactions.demo.model.Report;
import com.transactions.demo.model.Transaction;
import com.transactions.demo.parser.TransactionParser;
import com.transactions.demo.service.ValidationService;
import com.transactions.demo.service.ValidationServiceImpl;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


// test validation service for the two checks
public class ValidationServiceTest {

    @Test
    void shouldDetectInvalidBalance() throws Exception {
        Transaction t = new Transaction();
        t.setReference(12345L);
        t.setAccountNumber("NL69ABNA0123456789");
        t.setDescription("Test description");
        t.setStartBalance(new BigDecimal("100"));
        t.setMutation(new BigDecimal("-10"));
        t.setEndBalance(new BigDecimal("200")); // wrong end balance

        TransactionParser parser = mock(TransactionParser.class);
        when(parser.parse(any(InputStream.class))).thenReturn(List.of(t));

        ValidationService service = new ValidationServiceImpl();
        Report report = service.validate(InputStream.nullInputStream(), parser);

        assertEquals(1, report.getFailedRecords().size());
        assertEquals(12345L, report.getFailedRecords().get(0).getReference());

    }

    @Test
    void shouldDetectDuplicateRef() throws Exception {
        Transaction t1 = new Transaction();
        t1.setReference(12345L);
        t1.setAccountNumber("NL69ABNA0123456789");
        t1.setDescription("Test description 1");
        t1.setStartBalance(new BigDecimal("100"));
        t1.setMutation(new BigDecimal("-10"));
        t1.setEndBalance(new BigDecimal("90"));

        Transaction t2 = new Transaction();
        t2.setReference(12345L);
        t2.setAccountNumber("NL69ABNA0123456789");
        t2.setDescription("Test description 2");
        t2.setStartBalance(new BigDecimal("100"));
        t2.setMutation(new BigDecimal("-1"));
        t2.setEndBalance(new BigDecimal("99"));

        TransactionParser parser = mock(TransactionParser.class);
        when(parser.parse(any(InputStream.class))).thenReturn(List.of(t1, t2));

        ValidationService service = new ValidationServiceImpl();
        Report report = service.validate(InputStream.nullInputStream(), parser);

        assertEquals(1, report.getFailedRecords().size());
        assertEquals(12345L, report.getFailedRecords().getFirst().getReference());
        assertEquals("Test description 2", report.getFailedRecords().getFirst().getDescription());

    }

}

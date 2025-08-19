package com.transactions.demo.service;

import com.transactions.demo.model.Report;
import com.transactions.demo.parser.TransactionParser;

import java.io.InputStream;

public interface ValidationService {

    public Report validate(InputStream inputStream, TransactionParser parser) throws Exception;

}

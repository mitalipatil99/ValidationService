package com.transactions.demo.model;

import lombok.Data;

import java.math.BigDecimal;

// transaction/record POJO
@Data
public class Transaction {

    private Long reference;
    private String accountNumber;
    private String description;
    private BigDecimal startBalance;
    private BigDecimal mutation;
    private BigDecimal endBalance;
}

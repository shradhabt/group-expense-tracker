package com.proj.group_expense.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Document(collection = "expenses")
public class Expense {
    @Id
    private String id;
    private String tripId;
    private String paidBy;
    private List<String> beneficiaries;
    private BigDecimal amount;
    private String description;
    private LocalDateTime date;
}

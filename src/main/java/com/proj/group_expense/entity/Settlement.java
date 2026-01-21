package com.proj.group_expense.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Document(collection = "settlements")
public class Settlement {
    @Id
    private String id;
    private String tripId;
    private String from;
    private String to;
    private BigDecimal amount;
    private Boolean settled;
    private LocalDateTime settleDate;
}

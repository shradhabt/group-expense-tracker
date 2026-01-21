package com.proj.group_expense.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Document(collection="trips")
public class Trip {
@Id
private String id;
private String tripName;
private LocalDateTime createdAt;
private List<Person> people;

}

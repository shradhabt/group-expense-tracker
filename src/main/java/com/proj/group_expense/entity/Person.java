package com.proj.group_expense.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Document(collection="people")
public class Person {
@Id
private String id;
private String name;
private String email;
}

package com.proj.group_expense.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.proj.group_expense.entity.Expense;


@Repository
public interface ExpenseRepository extends MongoRepository<Expense, String> {
	@Query("{'tripId':?0}")
	List<Expense> findByTripId(String tripId);
}
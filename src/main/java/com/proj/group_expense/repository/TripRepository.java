package com.proj.group_expense.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.proj.group_expense.entity.Trip;


@Repository
public interface TripRepository extends MongoRepository<Trip, String> {

	List<Trip> findByTripNameContainingIgnoreCase(String query);
	}

package com.proj.group_expense.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.proj.group_expense.entity.Settlement;


@Repository
public interface SettlementRepository extends MongoRepository<Settlement, String> {
    List<Settlement> findByTripId(String tripId);
}

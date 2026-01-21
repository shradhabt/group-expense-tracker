package com.proj.group_expense.service;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proj.group_expense.entity.Expense;
import com.proj.group_expense.entity.Trip;
import com.proj.group_expense.repository.ExpenseRepository;
import com.proj.group_expense.repository.TripRepository;

@Service
public class ExpenseService {

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private ExpenseRepository expenseRepository;

    /**
     * Calculates the overall total expense for a trip.
     */
    public BigDecimal calculateTotalExpense(String tripId) {
        List<Expense> expenses = expenseRepository.findByTripId(tripId);
        return expenses.stream()
                       .map(Expense::getAmount)
                       .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    public Expense addOrUpdateExpense(Expense newExpense) {
      	 if(newExpense.getId()!=null) { 		
      		 Expense existingExpense =expenseRepository.findById(newExpense.getId()).orElseThrow(()->new RuntimeException("Not found expense"));
      		 existingExpense.setAmount(newExpense.getAmount());
      		 existingExpense.setDate(newExpense.getDate());
      		 existingExpense.setDescription(newExpense.getDescription());
      		 existingExpense.setPaidBy(newExpense.getPaidBy());
      		 existingExpense.setTripId(newExpense.getTripId());
      		 existingExpense.setBeneficiaries(newExpense.getBeneficiaries());
      		 return expenseRepository.save(existingExpense);
      	 }
      	 else {
      		 if(newExpense.getDate()==null) {
      			 newExpense.setDate(LocalDateTime.now());
      		 }
      		 return expenseRepository.save(newExpense);
      	 }
      }
       
       public void deleteExpense(String expenseId) {
       	 Expense expense = expenseRepository.findById(expenseId)
                    .orElseThrow(() -> new RuntimeException("Expense not found"));
       	 expenseRepository.delete(expense);
       }
       public List<Expense> getAllExpenses(String tripId){
       	tripRepository.findById(tripId).orElseThrow(() -> new RuntimeException("Trip not found"));
       	return expenseRepository.findByTripId(tripId);
       }

    /**
     * Calculates the balance for each participant taking into account that
     * some expenses are only for a subset of participants.
     *
     * For each expense:
     * - Determine the list of beneficiaries (if none provided, assume all trip participants).
     * - Compute the fair share for that expense (expense amount divided by number of beneficiaries).
     * - Update the payer’s balance by crediting the amount paid minus their share (if they are a beneficiary)
     *   or the full amount (if they are not a beneficiary).
     * - For each beneficiary (other than the payer if applicable), subtract the fair share.
     *
     * @param tripId The identifier for the trip.
     * @return A map of participant name to their net balance.
     */
    public Map<String, BigDecimal> calculateBalances(String tripId) {
        // Retrieve the trip; assume Trip contains a list of Person objects.
        Trip trip = tripRepository.findById(tripId)
                                  .orElseThrow(() -> new RuntimeException("Trip not found"));

        // Initialize a balance map for each participant in the trip.
        Map<String, BigDecimal> balances = new HashMap<>();
        trip.getPeople().forEach(p -> balances.put(p.getName(), BigDecimal.ZERO));

        // Retrieve all expenses for the trip.
        List<Expense> expenses = expenseRepository.findByTripId(tripId);
        for (Expense expense : expenses) {
            // Determine the list of beneficiaries.
            // If beneficiaries are not specified, assume all trip participants are involved.
            List<String> beneficiaries;
            if (expense.getBeneficiaries() == null || expense.getBeneficiaries().isEmpty()) {
                beneficiaries = trip.getPeople()
                                    .stream()
                                    .map(p -> p.getName())
                                    .collect(Collectors.toList());
            } else {
                beneficiaries = expense.getBeneficiaries();
            }
            
            // Calculate the fair share for this expense.
            int numBeneficiaries = beneficiaries.size();
            BigDecimal fairShareForExpense = expense.getAmount()
                                                    .divide(new BigDecimal(numBeneficiaries), 2, RoundingMode.HALF_UP);
            
            // Identify the payer.
            String payer = expense.getPaidBy();
            
            // Update the payer's balance.
            // If the payer is a beneficiary, subtract only their share from what they paid.
            if (beneficiaries.contains(payer)) {
                BigDecimal current = balances.getOrDefault(payer, BigDecimal.ZERO);
                // Payer's credit is (amount paid - their own share).
                balances.put(payer, current.add(expense.getAmount().subtract(fairShareForExpense)));
            } else {
                // If the payer is not in the beneficiary list, they get full credit for the expense.
                BigDecimal current = balances.getOrDefault(payer, BigDecimal.ZERO);
                balances.put(payer, current.add(expense.getAmount()));
            }
            
            // For each beneficiary (other than the payer if they've already been handled), subtract their fair share.
            for (String beneficiary : beneficiaries) {
                // If the beneficiary is the payer and they are in the beneficiary list, they've been processed.
                if (beneficiary.equals(payer)) {
                    continue;
                }
                BigDecimal current = balances.getOrDefault(beneficiary, BigDecimal.ZERO);
                balances.put(beneficiary, current.subtract(fairShareForExpense));
            }
        }
        return balances;
    }
    public List<Expense> getExpensesByDate(String tripId, LocalDate startDate, LocalDate endDate) {
        List<Expense> allExpenses = expenseRepository.findByTripId(tripId);
        return allExpenses.stream()
            .filter(expense -> {
                LocalDate expenseDate = expense.getDate().toLocalDate();
                boolean afterStart = startDate == null || !expenseDate.isBefore(startDate);
                boolean beforeEnd = endDate == null || !expenseDate.isAfter(endDate);
                return afterStart && beforeEnd;
            })
            .collect(Collectors.toList());
    }

    
}

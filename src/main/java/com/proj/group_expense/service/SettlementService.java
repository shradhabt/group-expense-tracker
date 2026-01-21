package com.proj.group_expense.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proj.group_expense.entity.Settlement;
import com.proj.group_expense.repository.SettlementRepository;

@Service
public class SettlementService {


    @Autowired
    private SettlementRepository settlementRepository;

    @Autowired
    private ExpenseService expenseService; // To get balances.

    /**
     * Settles up the balances by generating a list of settlement transactions.
     * Uses a greedy algorithm to match the largest debtor with the largest creditor.
     *
     * @param tripId The identifier for the trip.
     * @return A list of Settlement transactions.
     */
    public List<Settlement> settleUp(String tripId) {
        // Get current balances for the trip.
        Map<String, BigDecimal> balances = expenseService.calculateBalances(tripId);
       
        // Lists to hold creditors and debtors.
        List<ParticipantBalance> creditors = new ArrayList<>();
        List<ParticipantBalance> debtors = new ArrayList<>();

        // Separate balances: positive means credit, negative means debt.
        for (Map.Entry<String, BigDecimal> entry : balances.entrySet()) {
            String personName = entry.getKey();
            BigDecimal balance = entry.getValue();
            if (balance.compareTo(BigDecimal.ZERO) > 0) {
                creditors.add(new ParticipantBalance(personName, balance));
            } else if (balance.compareTo(BigDecimal.ZERO) < 0) {
                // Store as positive for easier calculation.
                debtors.add(new ParticipantBalance(personName, balance.abs()));
            }
        }

        // Sort creditors and debtors descending (largest amounts first).
        creditors.sort((a, b) -> b.amount.compareTo(a.amount));
        debtors.sort((a, b) -> b.amount.compareTo(a.amount));

        List<Settlement> settlements = new ArrayList<>();
        int i = 0, j = 0;
        while (i < debtors.size() && j < creditors.size()) {
            ParticipantBalance debtor = debtors.get(i);
            ParticipantBalance creditor = creditors.get(j);
            BigDecimal payment = debtor.amount.min(creditor.amount);

            // Create a settlement transaction.
            Settlement settlement = new Settlement();
            settlement.setTripId(tripId);
            settlement.setFrom(debtor.personName); // debtor pays
            settlement.setTo(creditor.personName);   // creditor receives
            settlement.setAmount(payment);
            settlement.setSettleDate(LocalDateTime.now());
            settlements.add(settlement);

            // Update the remaining amounts.
            debtor.amount = debtor.amount.subtract(payment);
            creditor.amount = creditor.amount.subtract(payment);

            // Move to next debtor or creditor if fully settled.
            if (debtor.amount.compareTo(BigDecimal.ZERO) == 0) {
                i++;
            }
            if (creditor.amount.compareTo(BigDecimal.ZERO) == 0) {
                j++;
            }
        }

        // Save settlements to the database.
        return settlementRepository.saveAll(settlements);
    }

    // Helper class for storing participant balance.
    private static class ParticipantBalance {
        String personName;
        BigDecimal amount;

        public ParticipantBalance(String personName, BigDecimal amount) {
            this.personName = personName;
            this.amount = amount;
        }
    }
}

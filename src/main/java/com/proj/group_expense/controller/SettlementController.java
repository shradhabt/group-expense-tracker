package com.proj.group_expense.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proj.group_expense.service.SettlementService;

import com.proj.group_expense.entity.Settlement;
@RestController
@RequestMapping("/api/settlement")
public class SettlementController {
    @Autowired
    private SettlementService settlementService;

    @PostMapping("/{tripId}/settle-up")
    public ResponseEntity<List<Settlement>> settleUp(@PathVariable String tripId) {
        List<Settlement> settlements = settlementService.settleUp(tripId);
        return ResponseEntity.ok(settlements);
    }
}

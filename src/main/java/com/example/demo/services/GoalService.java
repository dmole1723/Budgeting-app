package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.FinancialGoal;
import com.example.demo.repos.GoalRepository;

@Service
public class GoalService {

    @Autowired
    private GoalRepository repository;

    public FinancialGoal saveGoal(
            FinancialGoal goal) {

        return repository.save(goal);
    }
    
    public FinancialGoal findById(String id) {
        return repository.findById(id).orElse(null);
    }
    
    public void deleteGoal(String id) {
        repository.deleteById(id);
    }

    public List<FinancialGoal> getGoalsByUsername(
            String username) {

        return repository.findByUsername(
                username);
    }
}
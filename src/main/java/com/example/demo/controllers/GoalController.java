package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entities.FinancialGoal;
import com.example.demo.services.GoalService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/goals")
public class GoalController {
	
	@GetMapping("/edit/{id}")
	public String editGoal(
	        @PathVariable String id,
	        Model model) {

	    FinancialGoal goal =
	            goalService.findById(id);

	    model.addAttribute("goal", goal);

	    return "edit-goal";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteGoal(
	        @PathVariable String id) {

	    goalService.deleteGoal(id);

	    return "redirect:/dashboard";
	}
	


    @Autowired
    private GoalService goalService;

    @GetMapping("/add")
    public String showGoalForm(
            Model model) {

        model.addAttribute(
                "goal",
                new FinancialGoal());

        return "goal-form";
    }
    
    @GetMapping("/contribute/{id}")
    public String showContributionForm(
            @PathVariable String id,
            Model model) {

        model.addAttribute("goalId", id);

        return "contribute-goal";
    }
    
    @PostMapping("/update")
    public String updateGoal(FinancialGoal goal) {

        FinancialGoal existingGoal =
                goalService.findById(goal.getId());

        existingGoal.setGoalName(goal.getGoalName());
        existingGoal.setGoalType(goal.getGoalType());
        existingGoal.setTargetAmount(goal.getTargetAmount());

        goalService.saveGoal(existingGoal);

        return "redirect:/dashboard";
    }
    

    @PostMapping("/add")
    public String saveGoal(
            FinancialGoal goal,
            HttpSession session) {

        String username =
                (String) session.getAttribute(
                        "loggedInUser");

        goal.setUsername(username);

        goalService.saveGoal(goal);

        return "redirect:/dashboard";
    }
    
    @PostMapping("/contribute/{id}")
    public String contribute(
            @PathVariable String id,
            @RequestParam double amount) {

        FinancialGoal goal =
                goalService.findById(id);

        goal.setCurrentAmount(
                goal.getCurrentAmount() + amount);

        goalService.saveGoal(goal);

        return "redirect:/dashboard";
    }
}
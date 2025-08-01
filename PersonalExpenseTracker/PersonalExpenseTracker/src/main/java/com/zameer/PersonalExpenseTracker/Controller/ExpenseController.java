package com.zameer.PersonalExpenseTracker.Controller;

import com.zameer.PersonalExpenseTracker.Model.Expense;
import com.zameer.PersonalExpenseTracker.Model.User;
import com.zameer.PersonalExpenseTracker.Repository.ExpenseRepo;
import com.zameer.PersonalExpenseTracker.Repository.UserRepo;
import com.zameer.PersonalExpenseTracker.Service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class ExpenseController {
    @Autowired
    ExpenseService expenseService;
    @Autowired UserRepo userRepo;
    @GetMapping("/")
    public String home(Model model, Principal principal) {
        String username = principal.getName();
        User user=userRepo.findByUsername(username);
        model.addAttribute("expense",new Expense());
        model.addAttribute("expenses",expenseService.ExpenseByUser(user));
        return "index";
    }
    @PostMapping("/add")
    public String add(@ModelAttribute Expense expense, Principal principal) {
        String username = principal.getName();
        User user=userRepo.findByUsername(username);
        expense.setUser(user);
        expenseService.AddExpensive(expense);
        return "redirect:/";
    }
    @GetMapping("/report")
    public String report(Model model, Principal principal) {
        User user = userRepo.findByUsername(principal.getName());
        List<Expense> expenses = expenseService.findByUser(user);
        model.addAttribute("expenses", expenses);

        // Create a map of category to total amount
        Map<String, Double> categoryTotals = expenses.stream()
                .collect(Collectors.groupingBy(Expense::getCategory, Collectors.summingDouble(Expense::getAmount)));
        model.addAttribute("categoryTotals", categoryTotals);

        // ✅ Prepare lists for labels and data
        List<String> labels = new ArrayList<>(categoryTotals.keySet());
        List<Double> data = new ArrayList<>(categoryTotals.values());
        model.addAttribute("labels", labels);
        model.addAttribute("data", data);

        return "report";
    }
    //only works with @RestController
    @GetMapping("cat/{cat}")
   public List<Expense> FilterByCategory(@PathVariable String cat) {
       return expenseService.FilterByCategory(cat);
   }
}

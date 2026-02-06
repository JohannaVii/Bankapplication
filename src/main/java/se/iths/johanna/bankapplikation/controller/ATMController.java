package se.iths.johanna.bankapplikation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import se.iths.johanna.bankapplikation.service.ATMService;

@Controller
public class ATMController {

    // Attribute
    private final ATMService atmService;

    // Constructor
    public ATMController(ATMService atmService) {
        this.atmService = atmService;
    }

    // Page: Current balance
    @GetMapping("/balance")
    public String balancePage(Model model) {

        // Service balance
        int balance = atmService.getBalance();

        // Model attribute
        model.addAttribute("balance", balance);

        // Result
        return "balance";
    }
}

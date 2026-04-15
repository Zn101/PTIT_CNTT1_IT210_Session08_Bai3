package com.example.bai3.controller;

import com.example.bai3.model.dto.Withdraw;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bank")
public class BankController {

    @GetMapping("/withdraw")
    public String showForm(Model model) {
        model.addAttribute("withdrawDto", new Withdraw());
        return "withdraw-form";
    }

    @PostMapping("/withdraw")
    public String processWithdrawal(
            @Valid @ModelAttribute("withdrawDto") Withdraw withdrawDto,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "withdraw-form";
        }

        model.addAttribute("message", "rút tiền thành công. số tiền: " + withdrawDto.getWithdrawAmount());
        return "success";
    }
}
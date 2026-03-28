package com.cg.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.cg.entity.Loan;
import com.cg.service.LoanService;

@RestController
@RequestMapping("/loan")
public class LoanController {
	
	@Autowired
	private LoanService loanservice;
	
	@GetMapping
    public List<Loan> getAll() {
        return loanservice.getAllApplication();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Loan create(@RequestBody Loan loan,BindingResult br) {
        return loanservice.loanApply(loan);
    }

    @GetMapping("/{id}")
    public Loan getById(@PathVariable Long id) {
        return loanservice.getLoanById(id);
    }

    @PutMapping("/{id}/status")
    public Loan update(@PathVariable Long id,
                            @RequestParam String status) {
        return loanservice.updateStatus(id, status);
    }
}


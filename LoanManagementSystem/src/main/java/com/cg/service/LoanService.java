package com.cg.service;

import java.util.List;

import com.cg.entity.Loan;

public interface LoanService {
	Loan loanApply(Loan loan);

	List<Loan> getAllApplication();

	Loan getLoanById(Long id);

	Loan updateStatus(Long id, String status);
}

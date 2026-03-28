package com.cg.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cg.entity.Loan;
import com.cg.exception.DuplicateLoanApplicationException;
import com.cg.exception.InvalidLoanAmountException;
import com.cg.exception.LoanNotFoundException;
import com.cg.repository.LoanRepository;


@Service
public class LoanServiceImpl implements LoanService {
    
	@Autowired
	private LoanRepository repo;
	@Override
	public Loan loanApply(Loan loan) {
		if (repo.existsByApplicantName(loan.getApplicantName())) {
	        throw new DuplicateLoanApplicationException("User already has a booking");
	    }
	    
	    if (loan.getLoanAmount() <= 0 || loan.getLoanAmount() > 5000000) {
	        throw new InvalidLoanAmountException("Amount must be between 1 and 5000000");
	    }

	    Loan l= new Loan();
	    l.setApplicantName(loan.getApplicantName());
	    l.setLoanAmount(loan.getLoanAmount());
	    l.setStatus("PENDING");

	    return repo.save(l);
	}

	@Override
	public List<Loan> getAllApplication() {
	   return repo.findAll();
	}

	@Override
	public Loan getLoanById(Long id) {
	    return repo.findById(id).orElseThrow(() -> new LoanNotFoundException("Loan Application not found"));
	}

	@Override
	public Loan updateStatus(Long id, String status) {
		Loan loan = repo.findById(id)
	            .orElseThrow(() -> new LoanNotFoundException("Booking not found"));

	    loan.setStatus(status);
	    return repo.save(loan);
	}
}


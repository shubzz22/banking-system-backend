package com.shubham.banking_system.repository;

import com.shubham.banking_system.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {
}

package com.shubham.banking_system.repository;

import com.shubham.banking_system.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BranchRepository extends JpaRepository<Branch, Long> {
}

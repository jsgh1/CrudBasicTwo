package com.sena.library.repository;

import com.sena.library.model.LoanBook;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanBookRepository extends JpaRepository<LoanBook, Long> {

    List<LoanBook> findByLoanId(Long loanId);
}
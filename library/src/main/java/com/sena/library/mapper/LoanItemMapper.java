package com.sena.library.mapper;

import com.sena.library.dto.request.LoanItemDTO;
import com.sena.library.dto.response.LoanItemResponseDTO;
import com.sena.library.model.Book;
import com.sena.library.model.Loan;
import com.sena.library.model.LoanBook;
import org.springframework.stereotype.Component;

@Component
public class LoanItemMapper {

    public LoanBook toEntity(LoanItemDTO dto, Loan loan, Book book) {
        if (dto == null) return null;

        return LoanBook.builder()
                .loan(loan)
                .book(book)
                .quantity(dto.getQuantity())
                .build();
    }

    public LoanItemResponseDTO toResponse(LoanBook entity) {
        if (entity == null) return null;

        return LoanItemResponseDTO.builder()
                .bookId(entity.getBook().getId())
                .quantity(entity.getQuantity())
                .build();
    }
}
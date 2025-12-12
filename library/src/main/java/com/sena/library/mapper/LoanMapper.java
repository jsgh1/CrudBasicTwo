package com.sena.library.mapper;

import com.sena.library.dto.request.LoanCreateDTO;
import com.sena.library.dto.request.LoanUpdateDTO;
import com.sena.library.dto.response.LoanResponseDTO;
import com.sena.library.model.Loan;
import com.sena.library.model.Reader;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {

    public Loan toEntity(LoanCreateDTO dto, Reader reader) {
        if (dto == null) return null;

        return Loan.builder()
                .loanCode(dto.getLoanCode())
                .status("ACTIVE") // estado inicial por defecto
                .loanDate(dto.getLoanDate())
                .returnDate(dto.getReturnDate())
                .reader(reader)
                .build();
    }

    public LoanResponseDTO toResponse(Loan entity) {
        if (entity == null) return null;

        return LoanResponseDTO.builder()
                .id(entity.getId())
                .loanCode(entity.getLoanCode())
                .status(entity.getStatus())
                .loanDate(entity.getLoanDate())
                .returnDate(entity.getReturnDate())
                .readerId(entity.getReader().getId())
                .build();
    }

    public void updateEntity(LoanUpdateDTO dto, Loan entity) {
        if (dto == null || entity == null) return;

        entity.setStatus(dto.getStatus());
        entity.setReturnDate(dto.getReturnDate());
    }
}
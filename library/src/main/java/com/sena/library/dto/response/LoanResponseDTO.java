package com.sena.library.dto.response;

import lombok.Getter;
import lombok.Setter;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanResponseDTO {
    private Long id;
    private String loanCode;
    private String status;
    private LocalDate loanDate;
    private LocalDate returnDate;

    private Long readerId;

    private List<LoanItemResponseDTO> items;
}
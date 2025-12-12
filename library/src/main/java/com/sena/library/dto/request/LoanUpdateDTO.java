package com.sena.library.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import lombok.Getter;
import lombok.Setter;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanUpdateDTO {

    @NotBlank(message = "El estado es obligatorio")
    @Pattern(
        regexp = "^(ACTIVE|RETURNED|OVERDUE)$",
        message = "Estado inválido. Use: ACTIVE, RETURNED o OVERDUE"
    )
    private String status;

    @FutureOrPresent(message = "La fecha de devolución debe ser presente o futura")
    private LocalDate returnDate;
}
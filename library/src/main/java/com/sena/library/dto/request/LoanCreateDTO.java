package com.sena.library.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.FutureOrPresent;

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
public class LoanCreateDTO {

    @NotBlank(message = "El código del préstamo es obligatorio")
    @Size(min = 3, max = 50, message = "Debe tener entre 3 y 50 caracteres")
    @Pattern(
        regexp = "^[A-Z0-9-]+$",
        message = "El código debe ser alfanumérico en mayúsculas y puede incluir guiones (ej: LN-2025-0001)"
    )
    private String loanCode;

    @NotNull(message = "La fecha de préstamo es obligatoria")
    @PastOrPresent(message = "La fecha de préstamo no puede ser futura")
    private LocalDate loanDate;

    @FutureOrPresent(message = "La fecha de devolución debe ser presente o futura")
    private LocalDate returnDate;

    @NotNull(message = "El ID del lector es obligatorio")
    @Positive(message = "El ID del lector debe ser positivo")
    private Long readerId;

    @NotEmpty(message = "Debe agregar al menos un libro")
    @Valid
    private List<LoanItemDTO> items;

    // Nota: validar que returnDate > loanDate con un validador de clase (ConstraintValidator)
}
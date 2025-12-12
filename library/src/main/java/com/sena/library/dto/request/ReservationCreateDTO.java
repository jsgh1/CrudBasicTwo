package com.sena.library.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.FutureOrPresent;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationCreateDTO {

    @NotNull(message = "La fecha de reserva es obligatoria")
    @FutureOrPresent(message = "La fecha de reserva debe ser presente o futura")
    private LocalDate reservationDate;

    @NotBlank(message = "El estado de la reserva es obligatorio")
    @Pattern(
        regexp = "^(PENDING|CONFIRMED|CANCELLED)$",
        message = "Estado inválido. Use: PENDING, CONFIRMED o CANCELLED"
    )
    private String status;

    @NotNull(message = "El ID del lector es obligatorio")
    @Positive(message = "El ID del lector debe ser positivo")
    private Long readerId;

    @NotNull(message = "El ID del libro es obligatorio")
    @Positive(message = "El ID del libro debe ser positivo")
    private Long bookId;
}
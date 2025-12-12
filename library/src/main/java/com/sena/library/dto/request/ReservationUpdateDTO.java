package com.sena.library.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import lombok.Getter;
import lombok.Setter;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationUpdateDTO {

    @NotBlank(message = "El estado de la reserva es obligatorio")
    @Pattern(
        regexp = "^(PENDING|CONFIRMED|CANCELLED)$",
        message = "Estado inválido. Use: PENDING, CONFIRMED o CANCELLED"
    )
    private String status;
}
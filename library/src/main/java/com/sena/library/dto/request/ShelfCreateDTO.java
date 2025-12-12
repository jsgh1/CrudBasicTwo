package com.sena.library.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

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
public class ShelfCreateDTO {

    @NotBlank(message = "El código de estantería es obligatorio")
    @Size(min = 2, max = 50, message = "Debe tener entre 2 y 50 caracteres")
    @Pattern(
        regexp = "^[A-Z0-9-]+$",
        message = "El código debe ser alfanumérico en mayúsculas y puede incluir guiones (ej: SH-A1-03)"
    )
    private String code;

    @Size(min = 2, max = 150, message = "La ubicación debe tener entre 2 y 150 caracteres")
    private String location;
}
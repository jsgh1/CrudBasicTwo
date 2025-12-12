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
public class PublisherCreateDTO {

    @NotBlank(message = "El nombre de la editorial es obligatorio")
    @Size(min = 2, max = 150, message = "Debe tener entre 2 y 150 caracteres")
    private String name;

    @Size(max = 100, message = "El país no debe exceder los 100 caracteres")
    private String country;

    @Size(max = 200, message = "La web no debe exceder los 200 caracteres")
    @Pattern(
        // Patrón simple para URL; si usas Hibernate Validator, puedes cambiar a @URL
        regexp = "^(https?://)?([\\w.-]+)\\.[a-z]{2,}(/\\S*)?$",
        message = "La URL debe ser válida (ej: https://editorial.com)"
    )
    private String website;
}
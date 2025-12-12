package com.sena.library.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
public class GenreCreateDTO {

    @NotBlank(message = "El nombre del género es obligatorio")
    @Size(min = 2, max = 100, message = "Debe tener entre 2 y 100 caracteres")
    private String name;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 5, max = 255, message = "Debe tener entre 5 y 255 caracteres")
    private String description;

    @NotBlank(message = "El slug es obligatorio")
    @Size(min = 2, max = 150, message = "Debe tener entre 2 y 150 caracteres")
    @Pattern(
        regexp = "^[a-z0-9]+(?:-[a-z0-9]+)*$",
        message = "El slug debe ser en minúsculas y usar guiones (ej: ciencia-ficcion)"
    )
    private String slug;
}
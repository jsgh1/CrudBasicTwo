package com.sena.library.dto.request;

import jakarta.validation.constraints.NotBlank;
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
public class AuthorUpdateDTO {

    @NotBlank(message = "El nombre del autor es obligatorio")
    @Size(min = 2, max = 150, message = "Debe tener entre 2 y 150 caracteres")
    private String name;

    @Size(min = 10, max = 1000, message = "La biografía debe tener entre 10 y 1000 caracteres")
    private String biography;
}
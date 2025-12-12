package com.sena.library.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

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
public class BookCreateDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 2, max = 150, message = "Debe tener entre 2 y 150 caracteres")
    private String title;

    @NotBlank(message = "El ISBN es obligatorio")
    @Size(min = 10, max = 20, message = "Debe tener entre 10 y 20 caracteres")
    @Pattern(
        // Acepta ISBN-10 (con posibles X) e ISBN-13 con guiones opcionales
        regexp = "^(?:ISBN(?:-1[03])?:?\\s*)?(?=[-0-9X ]{10,20}$)(?:97[89][- ]?)?[0-9]{1,5}[- ]?[0-9]+[- ]?[0-9]+[- ]?[0-9X]$",
        message = "Formato de ISBN inválido (acepta ISBN-10/13 con guiones opcionales)"
    )
    private String isbn;

    @NotNull(message = "La fecha de publicación es obligatoria")
    @PastOrPresent(message = "La fecha de publicación no puede ser futura")
    private LocalDate publishedDate;

    @NotBlank(message = "El nombre del autor es obligatorio")
    @Size(min = 2, max = 100, message = "Debe tener entre 2 y 100 caracteres")
    private String author;

    @NotNull(message = "El ID del género es obligatorio")
    @Positive(message = "El ID del género debe ser positivo")
    private Long genreId;

    @Positive(message = "El ID de la editorial debe ser positivo")
    private Long publisherId;

    @Positive(message = "El ID de la estantería debe ser positivo")
    private Long shelfId;
}
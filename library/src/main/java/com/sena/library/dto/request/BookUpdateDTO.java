package com.sena.library.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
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
public class BookUpdateDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 2, max = 150, message = "Debe tener entre 2 y 150 caracteres")
    private String title;

    @PastOrPresent(message = "La fecha de publicación no puede ser futura")
    private LocalDate publishedDate;

    @NotBlank(message = "El nombre del autor es obligatorio")
    @Size(min = 2, max = 100, message = "Debe tener entre 2 y 100 caracteres")
    private String author;

    @Positive(message = "El ID del género debe ser positivo")
    private Long genreId;

    @Positive(message = "El ID de la editorial debe ser positivo")
    private Long publisherId;

    @Positive(message = "El ID de la estantería debe ser positivo")
    private Long shelfId;
}
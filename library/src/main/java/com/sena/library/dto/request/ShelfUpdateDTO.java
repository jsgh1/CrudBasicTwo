package com.sena.library.dto.request;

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
public class ShelfUpdateDTO {

    @Size(min = 2, max = 150, message = "La ubicación debe tener entre 2 y 150 caracteres")
    private String location;
}
package com.sena.library.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;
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
public class ReaderCreateDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "No debe exceder los 100 caracteres")
    private String firstName;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 100, message = "No debe exceder los 100 caracteres")
    private String lastName;

    @Email(message = "Debe ser un correo válido")
    @NotBlank(message = "El correo es obligatorio")
    private String email;

    @Size(max = 20, message = "No debe exceder los 20 caracteres")
    private String phone;

    @NotBlank(message = "El número de membresía es obligatorio")
    @Size(max = 50, message = "No debe exceder los 50 caracteres")
    private String membershipNumber;
}
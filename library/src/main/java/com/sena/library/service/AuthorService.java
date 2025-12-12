package com.sena.library.service;

import com.sena.library.dto.request.AuthorCreateDTO;
import com.sena.library.dto.request.AuthorUpdateDTO;
import com.sena.library.dto.response.AuthorResponseDTO;

import java.util.List;

public interface AuthorService {

    AuthorResponseDTO create(AuthorCreateDTO dto);

    AuthorResponseDTO update(Long id, AuthorUpdateDTO dto);

    void delete(Long id);

    AuthorResponseDTO findById(Long id);

    List<AuthorResponseDTO> findAll();
}
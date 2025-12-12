package com.sena.library.service;

import com.sena.library.dto.request.GenreCreateDTO;
import com.sena.library.dto.request.GenreUpdateDTO;
import com.sena.library.dto.response.GenreResponseDTO;

import java.util.List;

public interface GenreService {

    GenreResponseDTO create(GenreCreateDTO dto);

    GenreResponseDTO update(Long id, GenreUpdateDTO dto);

    void delete(Long id);

    GenreResponseDTO findById(Long id);

    List<GenreResponseDTO> findAll();
}
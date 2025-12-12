package com.sena.library.service;

import com.sena.library.dto.request.ShelfCreateDTO;
import com.sena.library.dto.request.ShelfUpdateDTO;
import com.sena.library.dto.response.ShelfResponseDTO;

import java.util.List;

public interface ShelfService {

    ShelfResponseDTO create(ShelfCreateDTO dto);

    ShelfResponseDTO update(Long id, ShelfUpdateDTO dto);

    void delete(Long id);

    ShelfResponseDTO findById(Long id);

    List<ShelfResponseDTO> findAll();
}
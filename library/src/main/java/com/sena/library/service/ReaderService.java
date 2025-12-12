package com.sena.library.service;

import com.sena.library.dto.request.ReaderCreateDTO;
import com.sena.library.dto.request.ReaderUpdateDTO;
import com.sena.library.dto.response.ReaderResponseDTO;

import java.util.List;

public interface ReaderService {

    ReaderResponseDTO create(ReaderCreateDTO dto);

    ReaderResponseDTO update(Long id, ReaderUpdateDTO dto);

    void delete(Long id);

    ReaderResponseDTO findById(Long id);

    List<ReaderResponseDTO> findAll();
}
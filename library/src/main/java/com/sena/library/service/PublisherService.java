package com.sena.library.service;

import com.sena.library.dto.request.PublisherCreateDTO;
import com.sena.library.dto.request.PublisherUpdateDTO;
import com.sena.library.dto.response.PublisherResponseDTO;

import java.util.List;

public interface PublisherService {

    PublisherResponseDTO create(PublisherCreateDTO dto);

    PublisherResponseDTO update(Long id, PublisherUpdateDTO dto);

    void delete(Long id);

    PublisherResponseDTO findById(Long id);

    List<PublisherResponseDTO> findAll();
}
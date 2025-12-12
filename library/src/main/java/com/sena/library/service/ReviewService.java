package com.sena.library.service;

import com.sena.library.dto.request.ReviewCreateDTO;
import com.sena.library.dto.request.ReviewUpdateDTO;
import com.sena.library.dto.response.ReviewResponseDTO;

import java.util.List;

public interface ReviewService {

    ReviewResponseDTO create(ReviewCreateDTO dto);

    ReviewResponseDTO update(Long id, ReviewUpdateDTO dto);

    void delete(Long id);

    ReviewResponseDTO findById(Long id);

    List<ReviewResponseDTO> findAll();
}
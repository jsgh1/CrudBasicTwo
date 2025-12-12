package com.sena.library.service;

import com.sena.library.dto.request.ReservationCreateDTO;
import com.sena.library.dto.request.ReservationUpdateDTO;
import com.sena.library.dto.response.ReservationResponseDTO;

import java.util.List;

public interface ReservationService {

    ReservationResponseDTO create(ReservationCreateDTO dto);

    ReservationResponseDTO update(Long id, ReservationUpdateDTO dto);

    void delete(Long id);

    ReservationResponseDTO findById(Long id);

    List<ReservationResponseDTO> findAll();
}
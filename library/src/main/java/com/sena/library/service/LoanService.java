package com.sena.library.service;

import com.sena.library.dto.request.LoanCreateDTO;
import com.sena.library.dto.request.LoanUpdateDTO;
import com.sena.library.dto.response.LoanResponseDTO;

import java.util.List;

public interface LoanService {

    LoanResponseDTO create(LoanCreateDTO dto);

    LoanResponseDTO update(Long id, LoanUpdateDTO dto);

    void delete(Long id);

    LoanResponseDTO findById(Long id);

    List<LoanResponseDTO> findAll();
}
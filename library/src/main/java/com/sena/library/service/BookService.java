package com.sena.library.service;

import com.sena.library.dto.request.BookCreateDTO;
import com.sena.library.dto.request.BookUpdateDTO;
import com.sena.library.dto.response.BookResponseDTO;

import java.util.List;

public interface BookService {

    BookResponseDTO create(BookCreateDTO dto);

    BookResponseDTO update(Long id, BookUpdateDTO dto);

    void delete(Long id);

    BookResponseDTO findById(Long id);

    List<BookResponseDTO> findAll();
}
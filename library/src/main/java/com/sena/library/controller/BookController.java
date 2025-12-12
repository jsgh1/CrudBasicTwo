package com.sena.library.controller;

import com.sena.library.dto.request.BookCreateDTO;
import com.sena.library.dto.request.BookUpdateDTO;
import com.sena.library.dto.response.BookResponseDTO;
import com.sena.library.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public BookResponseDTO create(@Valid @RequestBody BookCreateDTO dto) {
        return bookService.create(dto);
    }

    @PutMapping("/{id}")
    public BookResponseDTO update(@PathVariable Long id, @Valid @RequestBody BookUpdateDTO dto) {
        return bookService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bookService.delete(id);
    }

    @GetMapping("/{id}")
    public BookResponseDTO findById(@PathVariable Long id) {
        return bookService.findById(id);
    }

    @GetMapping
    public List<BookResponseDTO> findAll() {
        return bookService.findAll();
    }
}
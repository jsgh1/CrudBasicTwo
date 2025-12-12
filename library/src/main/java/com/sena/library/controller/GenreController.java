package com.sena.library.controller;

import com.sena.library.dto.request.GenreCreateDTO;
import com.sena.library.dto.request.GenreUpdateDTO;
import com.sena.library.dto.response.GenreResponseDTO;
import com.sena.library.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/genres")
@RequiredArgsConstructor
public class GenreController {

    private final GenreService genreService;

    @PostMapping
    public GenreResponseDTO create(@Valid @RequestBody GenreCreateDTO dto) {
        return genreService.create(dto);
    }

    @PutMapping("/{id}")
    public GenreResponseDTO update(@PathVariable Long id, @Valid @RequestBody GenreUpdateDTO dto) {
        return genreService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        genreService.delete(id);
    }

    @GetMapping("/{id}")
    public GenreResponseDTO findById(@PathVariable Long id) {
        return genreService.findById(id);
    }

    @GetMapping
    public List<GenreResponseDTO> findAll() {
        return genreService.findAll();
    }
}
package com.sena.library.controller;

import com.sena.library.dto.request.AuthorCreateDTO;
import com.sena.library.dto.request.AuthorUpdateDTO;
import com.sena.library.dto.response.AuthorResponseDTO;
import com.sena.library.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public AuthorResponseDTO create(@Valid @RequestBody AuthorCreateDTO dto) {
        return authorService.create(dto);
    }

    @PutMapping("/{id}")
    public AuthorResponseDTO update(@PathVariable Long id, @Valid @RequestBody AuthorUpdateDTO dto) {
        return authorService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        authorService.delete(id);
    }

    @GetMapping("/{id}")
    public AuthorResponseDTO findById(@PathVariable Long id) {
        return authorService.findById(id);
    }

    @GetMapping
    public List<AuthorResponseDTO> findAll() {
        return authorService.findAll();
    }
}
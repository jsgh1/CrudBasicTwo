package com.sena.library.controller;

import com.sena.library.dto.request.ShelfCreateDTO;
import com.sena.library.dto.request.ShelfUpdateDTO;
import com.sena.library.dto.response.ShelfResponseDTO;
import com.sena.library.service.ShelfService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/shelves")
@RequiredArgsConstructor
public class ShelfController {

    private final ShelfService shelfService;

    @PostMapping
    public ShelfResponseDTO create(@Valid @RequestBody ShelfCreateDTO dto) {
        return shelfService.create(dto);
    }

    @PutMapping("/{id}")
    public ShelfResponseDTO update(@PathVariable Long id, @Valid @RequestBody ShelfUpdateDTO dto) {
        return shelfService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        shelfService.delete(id);
    }

    @GetMapping("/{id}")
    public ShelfResponseDTO findById(@PathVariable Long id) {
        return shelfService.findById(id);
    }

    @GetMapping
    public List<ShelfResponseDTO> findAll() {
        return shelfService.findAll();
    }
}
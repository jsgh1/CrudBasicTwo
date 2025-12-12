package com.sena.library.controller;

import com.sena.library.dto.request.ReaderCreateDTO;
import com.sena.library.dto.request.ReaderUpdateDTO;
import com.sena.library.dto.response.ReaderResponseDTO;
import com.sena.library.service.ReaderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/readers")
@RequiredArgsConstructor
public class ReaderController {

    private final ReaderService readerService;

    @PostMapping
    public ReaderResponseDTO create(@Valid @RequestBody ReaderCreateDTO dto) {
        return readerService.create(dto);
    }

    @PutMapping("/{id}")
    public ReaderResponseDTO update(@PathVariable Long id, @Valid @RequestBody ReaderUpdateDTO dto) {
        return readerService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        readerService.delete(id);
    }

    @GetMapping("/{id}")
    public ReaderResponseDTO findById(@PathVariable Long id) {
        return readerService.findById(id);
    }

    @GetMapping
    public List<ReaderResponseDTO> findAll() {
        return readerService.findAll();
    }
}
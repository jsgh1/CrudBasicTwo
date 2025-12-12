package com.sena.library.controller;

import com.sena.library.dto.request.PublisherCreateDTO;
import com.sena.library.dto.request.PublisherUpdateDTO;
import com.sena.library.dto.response.PublisherResponseDTO;
import com.sena.library.service.PublisherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/publishers")
@RequiredArgsConstructor
public class PublisherController {

    private final PublisherService publisherService;

    @PostMapping
    public PublisherResponseDTO create(@Valid @RequestBody PublisherCreateDTO dto) {
        return publisherService.create(dto);
    }

    @PutMapping("/{id}")
    public PublisherResponseDTO update(@PathVariable Long id, @Valid @RequestBody PublisherUpdateDTO dto) {
        return publisherService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        publisherService.delete(id);
    }

    @GetMapping("/{id}")
    public PublisherResponseDTO findById(@PathVariable Long id) {
        return publisherService.findById(id);
    }

    @GetMapping
    public List<PublisherResponseDTO> findAll() {
        return publisherService.findAll();
    }
}
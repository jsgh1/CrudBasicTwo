package com.sena.library.controller;

import com.sena.library.dto.request.ReviewCreateDTO;
import com.sena.library.dto.request.ReviewUpdateDTO;
import com.sena.library.dto.response.ReviewResponseDTO;
import com.sena.library.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ReviewResponseDTO create(@Valid @RequestBody ReviewCreateDTO dto) {
        return reviewService.create(dto);
    }

    @PutMapping("/{id}")
    public ReviewResponseDTO update(@PathVariable Long id, @Valid @RequestBody ReviewUpdateDTO dto) {
        return reviewService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        reviewService.delete(id);
    }

    @GetMapping("/{id}")
    public ReviewResponseDTO findById(@PathVariable Long id) {
        return reviewService.findById(id);
    }

    @GetMapping
    public List<ReviewResponseDTO> findAll() {
        return reviewService.findAll();
    }
}
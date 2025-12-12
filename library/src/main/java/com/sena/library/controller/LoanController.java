package com.sena.library.controller;

import com.sena.library.dto.request.LoanCreateDTO;
import com.sena.library.dto.request.LoanUpdateDTO;
import com.sena.library.dto.response.LoanResponseDTO;
import com.sena.library.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping
    public LoanResponseDTO create(@Valid @RequestBody LoanCreateDTO dto) {
        return loanService.create(dto);
    }

    @PutMapping("/{id}")
    public LoanResponseDTO update(@PathVariable Long id, @Valid @RequestBody LoanUpdateDTO dto) {
        return loanService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        loanService.delete(id);
    }

    @GetMapping("/{id}")
    public LoanResponseDTO findById(@PathVariable Long id) {
        return loanService.findById(id);
    }

    @GetMapping
    public List<LoanResponseDTO> findAll() {
        return loanService.findAll();
    }
}
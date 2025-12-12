package com.sena.library.controller;

import com.sena.library.dto.request.ReservationCreateDTO;
import com.sena.library.dto.request.ReservationUpdateDTO;
import com.sena.library.dto.response.ReservationResponseDTO;
import com.sena.library.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ReservationResponseDTO create(@Valid @RequestBody ReservationCreateDTO dto) {
        return reservationService.create(dto);
    }

    @PutMapping("/{id}")
    public ReservationResponseDTO update(@PathVariable Long id, @Valid @RequestBody ReservationUpdateDTO dto) {
        return reservationService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        reservationService.delete(id);
    }

    @GetMapping("/{id}")
    public ReservationResponseDTO findById(@PathVariable Long id) {
        return reservationService.findById(id);
    }

    @GetMapping
    public List<ReservationResponseDTO> findAll() {
        return reservationService.findAll();
    }
}
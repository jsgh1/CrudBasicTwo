package com.sena.library.service.impl;

import com.sena.library.dto.request.ShelfCreateDTO;
import com.sena.library.dto.request.ShelfUpdateDTO;
import com.sena.library.dto.response.ShelfResponseDTO;
import com.sena.library.mapper.ShelfMapper;
import com.sena.library.model.Shelf;
import com.sena.library.repository.ShelfRepository;
import com.sena.library.service.ShelfService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShelfServiceImpl implements ShelfService {

    private final ShelfRepository shelfRepository;
    private final ShelfMapper shelfMapper;

    @Override
    public ShelfResponseDTO create(ShelfCreateDTO dto) {
        Shelf shelf = shelfMapper.toEntity(dto);
        shelfRepository.save(shelf);
        return shelfMapper.toResponse(shelf);
    }

    @Override
    public ShelfResponseDTO update(Long id, ShelfUpdateDTO dto) {
        Shelf shelf = shelfRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estantería no encontrada"));

        shelfMapper.updateEntity(dto, shelf);
        shelfRepository.save(shelf);

        return shelfMapper.toResponse(shelf);
    }

    @Override
    public void delete(Long id) {
        if (!shelfRepository.existsById(id)) {
            throw new RuntimeException("Estantería no encontrada");
        }
        shelfRepository.deleteById(id);
    }

    @Override
    public ShelfResponseDTO findById(Long id) {
        Shelf shelf = shelfRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estantería no encontrada"));

        return shelfMapper.toResponse(shelf);
    }

    @Override
    public List<ShelfResponseDTO> findAll() {
        return shelfRepository.findAll()
                .stream()
                .map(shelfMapper::toResponse)
                .toList();
    }
}
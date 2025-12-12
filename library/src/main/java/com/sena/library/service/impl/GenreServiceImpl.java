package com.sena.library.service.impl;

import com.sena.library.dto.request.GenreCreateDTO;
import com.sena.library.dto.request.GenreUpdateDTO;
import com.sena.library.dto.response.GenreResponseDTO;
import com.sena.library.mapper.GenreMapper;
import com.sena.library.model.Genre;
import com.sena.library.repository.GenreRepository;
import com.sena.library.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    @Override
    public GenreResponseDTO create(GenreCreateDTO dto) {
        Genre genre = genreMapper.toEntity(dto);
        genreRepository.save(genre);
        return genreMapper.toResponse(genre);
    }

    @Override
    public GenreResponseDTO update(Long id, GenreUpdateDTO dto) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Género no encontrado"));

        genreMapper.updateEntity(dto, genre);
        genreRepository.save(genre);

        return genreMapper.toResponse(genre);
    }

    @Override
    public void delete(Long id) {
        if (!genreRepository.existsById(id)) {
            throw new RuntimeException("Género no encontrado");
        }
        genreRepository.deleteById(id);
    }

    @Override
    public GenreResponseDTO findById(Long id) {
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Género no encontrado"));

        return genreMapper.toResponse(genre);
    }

    @Override
    public List<GenreResponseDTO> findAll() {
        return genreRepository.findAll()
                .stream()
                .map(genreMapper::toResponse)
                .toList();
    }
}
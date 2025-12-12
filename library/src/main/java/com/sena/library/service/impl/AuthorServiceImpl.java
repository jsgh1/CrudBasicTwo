package com.sena.library.service.impl;

import com.sena.library.dto.request.AuthorCreateDTO;
import com.sena.library.dto.request.AuthorUpdateDTO;
import com.sena.library.dto.response.AuthorResponseDTO;
import com.sena.library.mapper.AuthorMapper;
import com.sena.library.model.Author;
import com.sena.library.repository.AuthorRepository;
import com.sena.library.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    @Override
    public AuthorResponseDTO create(AuthorCreateDTO dto) {
        Author author = authorMapper.toEntity(dto);
        authorRepository.save(author);
        return authorMapper.toResponse(author);
    }

    @Override
    public AuthorResponseDTO update(Long id, AuthorUpdateDTO dto) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));

        authorMapper.updateEntity(dto, author);
        authorRepository.save(author);

        return authorMapper.toResponse(author);
    }

    @Override
    public void delete(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new RuntimeException("Autor no encontrado");
        }
        authorRepository.deleteById(id);
    }

    @Override
    public AuthorResponseDTO findById(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));

        return authorMapper.toResponse(author);
    }

    @Override
    public List<AuthorResponseDTO> findAll() {
        return authorRepository.findAll()
                .stream()
                .map(authorMapper::toResponse)
                .toList();
    }
}
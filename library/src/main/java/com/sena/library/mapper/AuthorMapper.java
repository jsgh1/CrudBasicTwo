package com.sena.library.mapper;

import com.sena.library.dto.request.AuthorCreateDTO;
import com.sena.library.dto.request.AuthorUpdateDTO;
import com.sena.library.dto.response.AuthorResponseDTO;
import com.sena.library.model.Author;
import org.springframework.stereotype.Component;

@Component
public class AuthorMapper {

    public Author toEntity(AuthorCreateDTO dto) {
        if (dto == null) return null;

        return Author.builder()
                .name(dto.getName())
                .biography(dto.getBiography())
                .build();
    }

    public AuthorResponseDTO toResponse(Author entity) {
        if (entity == null) return null;

        return AuthorResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .biography(entity.getBiography())
                .build();
    }

    public void updateEntity(AuthorUpdateDTO dto, Author entity) {
        if (dto == null || entity == null) return;

        entity.setName(dto.getName());
        entity.setBiography(dto.getBiography());
    }
}
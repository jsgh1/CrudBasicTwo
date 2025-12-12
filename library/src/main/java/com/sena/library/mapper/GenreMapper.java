package com.sena.library.mapper;

import com.sena.library.dto.request.GenreCreateDTO;
import com.sena.library.dto.request.GenreUpdateDTO;
import com.sena.library.dto.response.GenreResponseDTO;
import com.sena.library.model.Genre;
import org.springframework.stereotype.Component;

@Component
public class GenreMapper {

    public Genre toEntity(GenreCreateDTO dto) {
        if (dto == null) return null;

        return Genre.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .slug(dto.getSlug())
                .build();
    }

    public GenreResponseDTO toResponse(Genre entity) {
        if (entity == null) return null;

        return GenreResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .slug(entity.getSlug())
                .build();
    }

    public void updateEntity(GenreUpdateDTO dto, Genre entity) {
        if (dto == null || entity == null) return;

        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setSlug(dto.getSlug());
    }
}
package com.sena.library.mapper;

import com.sena.library.dto.request.ShelfCreateDTO;
import com.sena.library.dto.request.ShelfUpdateDTO;
import com.sena.library.dto.response.ShelfResponseDTO;
import com.sena.library.model.Shelf;
import org.springframework.stereotype.Component;

@Component
public class ShelfMapper {

    public Shelf toEntity(ShelfCreateDTO dto) {
        if (dto == null) return null;

        return Shelf.builder()
                .code(dto.getCode())
                .location(dto.getLocation())
                .build();
    }

    public ShelfResponseDTO toResponse(Shelf entity) {
        if (entity == null) return null;

        return ShelfResponseDTO.builder()
                .id(entity.getId())
                .code(entity.getCode())
                .location(entity.getLocation())
                .build();
    }

    public void updateEntity(ShelfUpdateDTO dto, Shelf entity) {
        if (dto == null || entity == null) return;

        entity.setLocation(dto.getLocation());
    }
}
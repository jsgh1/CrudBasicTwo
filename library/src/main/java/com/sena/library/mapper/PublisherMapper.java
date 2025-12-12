package com.sena.library.mapper;

import com.sena.library.dto.request.PublisherCreateDTO;
import com.sena.library.dto.request.PublisherUpdateDTO;
import com.sena.library.dto.response.PublisherResponseDTO;
import com.sena.library.model.Publisher;
import org.springframework.stereotype.Component;

@Component
public class PublisherMapper {

    public Publisher toEntity(PublisherCreateDTO dto) {
        if (dto == null) return null;

        return Publisher.builder()
                .name(dto.getName())
                .country(dto.getCountry())
                .website(dto.getWebsite())
                .build();
    }

    public PublisherResponseDTO toResponse(Publisher entity) {
        if (entity == null) return null;

        return PublisherResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .country(entity.getCountry())
                .website(entity.getWebsite())
                .build();
    }

    public void updateEntity(PublisherUpdateDTO dto, Publisher entity) {
        if (dto == null || entity == null) return;

        entity.setName(dto.getName());
        entity.setCountry(dto.getCountry());
        entity.setWebsite(dto.getWebsite());
    }
}
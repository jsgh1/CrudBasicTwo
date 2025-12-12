package com.sena.library.mapper;

import com.sena.library.dto.request.ReaderCreateDTO;
import com.sena.library.dto.request.ReaderUpdateDTO;
import com.sena.library.dto.response.ReaderResponseDTO;
import com.sena.library.model.Reader;
import org.springframework.stereotype.Component;

@Component
public class ReaderMapper {

    public Reader toEntity(ReaderCreateDTO dto) {
        if (dto == null) return null;

        return Reader.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .membershipNumber(dto.getMembershipNumber())
                .build();
    }

    public ReaderResponseDTO toResponse(Reader entity) {
        if (entity == null) return null;

        return ReaderResponseDTO.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .membershipNumber(entity.getMembershipNumber())
                .build();
    }

    public void updateEntity(ReaderUpdateDTO dto, Reader entity) {
        if (dto == null || entity == null) return;

        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setEmail(dto.getEmail());
        entity.setPhone(dto.getPhone());
    }
}
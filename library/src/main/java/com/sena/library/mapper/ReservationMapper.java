package com.sena.library.mapper;

import com.sena.library.dto.request.ReservationCreateDTO;
import com.sena.library.dto.request.ReservationUpdateDTO;
import com.sena.library.dto.response.ReservationResponseDTO;
import com.sena.library.model.Book;
import com.sena.library.model.Reader;
import com.sena.library.model.Reservation;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {

    public Reservation toEntity(ReservationCreateDTO dto, Book book, Reader reader) {
        if (dto == null) return null;

        return Reservation.builder()
                .reservationDate(dto.getReservationDate())
                .status(dto.getStatus())
                .book(book)
                .reader(reader)
                .build();
    }

    public ReservationResponseDTO toResponse(Reservation entity) {
        if (entity == null) return null;

        return ReservationResponseDTO.builder()
                .id(entity.getId())
                .reservationDate(entity.getReservationDate())
                .status(entity.getStatus())
                .bookId(entity.getBook().getId())
                .readerId(entity.getReader().getId())
                .build();
    }

    public void updateEntity(ReservationUpdateDTO dto, Reservation entity) {
        if (dto == null || entity == null) return;

        entity.setStatus(dto.getStatus());
    }
}
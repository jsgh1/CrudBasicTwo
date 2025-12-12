package com.sena.library.service.impl;

import com.sena.library.dto.request.ReservationCreateDTO;
import com.sena.library.dto.request.ReservationUpdateDTO;
import com.sena.library.dto.response.ReservationResponseDTO;
import com.sena.library.mapper.ReservationMapper;
import com.sena.library.model.Book;
import com.sena.library.model.Reader;
import com.sena.library.model.Reservation;
import com.sena.library.repository.BookRepository;
import com.sena.library.repository.ReaderRepository;
import com.sena.library.repository.ReservationRepository;
import com.sena.library.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final ReaderRepository readerRepository;
    private final ReservationMapper reservationMapper;

    @Override
    public ReservationResponseDTO create(ReservationCreateDTO dto) {

        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        Reader reader = readerRepository.findById(dto.getReaderId())
                .orElseThrow(() -> new RuntimeException("Lector no encontrado"));

        Reservation reservation = reservationMapper.toEntity(dto, book, reader);
        reservationRepository.save(reservation);

        return reservationMapper.toResponse(reservation);
    }

    @Override
    public ReservationResponseDTO update(Long id, ReservationUpdateDTO dto) {

        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        reservationMapper.updateEntity(dto, reservation);
        reservationRepository.save(reservation);

        return reservationMapper.toResponse(reservation);
    }

    @Override
    public void delete(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new RuntimeException("Reserva no encontrada");
        }
        reservationRepository.deleteById(id);
    }

    @Override
    public ReservationResponseDTO findById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        return reservationMapper.toResponse(reservation);
    }

    @Override
    public List<ReservationResponseDTO> findAll() {
        return reservationRepository.findAll()
                .stream()
                .map(reservationMapper::toResponse)
                .toList();
    }
}
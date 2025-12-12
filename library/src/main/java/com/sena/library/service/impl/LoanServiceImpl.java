package com.sena.library.service.impl;

import com.sena.library.dto.request.LoanCreateDTO;
import com.sena.library.dto.request.LoanUpdateDTO;
import com.sena.library.dto.response.LoanItemResponseDTO;
import com.sena.library.dto.response.LoanResponseDTO;
import com.sena.library.mapper.LoanItemMapper;
import com.sena.library.mapper.LoanMapper;
import com.sena.library.model.*;
import com.sena.library.repository.*;
import com.sena.library.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final LoanBookRepository loanBookRepository;
    private final ReaderRepository readerRepository;
    private final BookRepository bookRepository;

    private final LoanMapper loanMapper;
    private final LoanItemMapper loanItemMapper;

    @Override
    public LoanResponseDTO create(LoanCreateDTO dto) {

        Reader reader = readerRepository.findById(dto.getReaderId())
                .orElseThrow(() -> new RuntimeException("Lector no encontrado"));

        Loan loan = loanMapper.toEntity(dto, reader);
        loanRepository.save(loan);

        // Guardar items
        List<LoanBook> items = dto.getItems().stream().map(itemDTO -> {
            Book book = bookRepository.findById(itemDTO.getBookId())
                    .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

            return loanItemMapper.toEntity(itemDTO, loan, book);
        }).toList();

        loanBookRepository.saveAll(items);

        // Respuesta
        LoanResponseDTO response = loanMapper.toResponse(loan);
        response.setItems(items.stream().map(loanItemMapper::toResponse).toList());

        return response;
    }

    @Override
    public LoanResponseDTO update(Long id, LoanUpdateDTO dto) {

        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        loanMapper.updateEntity(dto, loan);
        loanRepository.save(loan);

        LoanResponseDTO response = loanMapper.toResponse(loan);

        List<LoanItemResponseDTO> items = loanBookRepository.findByLoanId(id)
                .stream()
                .map(loanItemMapper::toResponse)
                .toList();

        response.setItems(items);

        return response;
    }

    @Override
    public void delete(Long id) {
        if (!loanRepository.existsById(id)) {
            throw new RuntimeException("Préstamo no encontrado");
        }
        loanRepository.deleteById(id);
    }

    @Override
    public LoanResponseDTO findById(Long id) {

        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        LoanResponseDTO response = loanMapper.toResponse(loan);

        List<LoanItemResponseDTO> items = loanBookRepository.findByLoanId(id)
                .stream()
                .map(loanItemMapper::toResponse)
                .toList();

        response.setItems(items);

        return response;
    }

    @Override
    public List<LoanResponseDTO> findAll() {
        return loanRepository.findAll()
                .stream()
                .map(loan -> {
                    LoanResponseDTO dto = loanMapper.toResponse(loan);
                    List<LoanItemResponseDTO> items = loanBookRepository.findByLoanId(loan.getId())
                            .stream()
                            .map(loanItemMapper::toResponse)
                            .toList();
                    dto.setItems(items);
                    return dto;
                })
                .toList();
    }
}
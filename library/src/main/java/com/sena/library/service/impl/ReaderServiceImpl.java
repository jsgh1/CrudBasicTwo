package com.sena.library.service.impl;

import com.sena.library.dto.request.ReaderCreateDTO;
import com.sena.library.dto.request.ReaderUpdateDTO;
import com.sena.library.dto.response.ReaderResponseDTO;
import com.sena.library.mapper.ReaderMapper;
import com.sena.library.model.Reader;
import com.sena.library.repository.ReaderRepository;
import com.sena.library.service.ReaderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReaderServiceImpl implements ReaderService {

    private final ReaderRepository readerRepository;
    private final ReaderMapper readerMapper;

    @Override
    public ReaderResponseDTO create(ReaderCreateDTO dto) {
        Reader reader = readerMapper.toEntity(dto);
        readerRepository.save(reader);
        return readerMapper.toResponse(reader);
    }

    @Override
    public ReaderResponseDTO update(Long id, ReaderUpdateDTO dto) {
        Reader reader = readerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lector no encontrado"));

        readerMapper.updateEntity(dto, reader);
        readerRepository.save(reader);

        return readerMapper.toResponse(reader);
    }

    @Override
    public void delete(Long id) {
        if (!readerRepository.existsById(id)) {
            throw new RuntimeException("Lector no encontrado");
        }
        readerRepository.deleteById(id);
    }

    @Override
    public ReaderResponseDTO findById(Long id) {
        Reader reader = readerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lector no encontrado"));

        return readerMapper.toResponse(reader);
    }

    @Override
    public List<ReaderResponseDTO> findAll() {
        return readerRepository.findAll()
                .stream()
                .map(readerMapper::toResponse)
                .toList();
    }
}
package com.sena.library.service.impl;

import com.sena.library.dto.request.PublisherCreateDTO;
import com.sena.library.dto.request.PublisherUpdateDTO;
import com.sena.library.dto.response.PublisherResponseDTO;
import com.sena.library.mapper.PublisherMapper;
import com.sena.library.model.Publisher;
import com.sena.library.repository.PublisherRepository;
import com.sena.library.service.PublisherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PublisherServiceImpl implements PublisherService {

    private final PublisherRepository publisherRepository;
    private final PublisherMapper publisherMapper;

    @Override
    public PublisherResponseDTO create(PublisherCreateDTO dto) {
        Publisher publisher = publisherMapper.toEntity(dto);
        publisherRepository.save(publisher);
        return publisherMapper.toResponse(publisher);
    }

    @Override
    public PublisherResponseDTO update(Long id, PublisherUpdateDTO dto) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Editorial no encontrada"));

        publisherMapper.updateEntity(dto, publisher);
        publisherRepository.save(publisher);

        return publisherMapper.toResponse(publisher);
    }

    @Override
    public void delete(Long id) {
        if (!publisherRepository.existsById(id)) {
            throw new RuntimeException("Editorial no encontrada");
        }
        publisherRepository.deleteById(id);
    }

    @Override
    public PublisherResponseDTO findById(Long id) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Editorial no encontrada"));

        return publisherMapper.toResponse(publisher);
    }

    @Override
    public List<PublisherResponseDTO> findAll() {
        return publisherRepository.findAll()
                .stream()
                .map(publisherMapper::toResponse)
                .toList();
    }
}
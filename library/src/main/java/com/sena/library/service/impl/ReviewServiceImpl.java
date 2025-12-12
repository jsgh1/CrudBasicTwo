package com.sena.library.service.impl;

import com.sena.library.dto.request.ReviewCreateDTO;
import com.sena.library.dto.request.ReviewUpdateDTO;
import com.sena.library.dto.response.ReviewResponseDTO;
import com.sena.library.mapper.ReviewMapper;
import com.sena.library.model.Book;
import com.sena.library.model.Reader;
import com.sena.library.model.Review;
import com.sena.library.repository.BookRepository;
import com.sena.library.repository.ReaderRepository;
import com.sena.library.repository.ReviewRepository;
import com.sena.library.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookRepository bookRepository;
    private final ReaderRepository readerRepository;
    private final ReviewMapper reviewMapper;

    @Override
    public ReviewResponseDTO create(ReviewCreateDTO dto) {

        Book book = bookRepository.findById(dto.getBookId())
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        Reader reader = readerRepository.findById(dto.getReaderId())
                .orElseThrow(() -> new RuntimeException("Lector no encontrado"));

        Review review = reviewMapper.toEntity(dto, book, reader);
        reviewRepository.save(review);

        return reviewMapper.toResponse(review);
    }

    @Override
    public ReviewResponseDTO update(Long id, ReviewUpdateDTO dto) {

        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reseña no encontrada"));

        reviewMapper.updateEntity(dto, review);
        reviewRepository.save(review);

        return reviewMapper.toResponse(review);
    }

    @Override
    public void delete(Long id) {
        if (!reviewRepository.existsById(id)) {
            throw new RuntimeException("Reseña no encontrada");
        }
        reviewRepository.deleteById(id);
    }

    @Override
    public ReviewResponseDTO findById(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reseña no encontrada"));

        return reviewMapper.toResponse(review);
    }

    @Override
    public List<ReviewResponseDTO> findAll() {
        return reviewRepository.findAll()
                .stream()
                .map(reviewMapper::toResponse)
                .toList();
    }
}
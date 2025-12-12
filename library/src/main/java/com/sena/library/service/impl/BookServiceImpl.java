package com.sena.library.service.impl;

import com.sena.library.dto.request.BookCreateDTO;
import com.sena.library.dto.request.BookUpdateDTO;
import com.sena.library.dto.response.BookResponseDTO;
import com.sena.library.mapper.BookMapper;
import com.sena.library.model.Book;
import com.sena.library.model.Genre;
import com.sena.library.model.Publisher;
import com.sena.library.model.Shelf;
import com.sena.library.repository.*;
import com.sena.library.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final GenreRepository genreRepository;
    private final PublisherRepository publisherRepository;
    private final ShelfRepository shelfRepository;
    private final BookMapper bookMapper;

    @Override
    public BookResponseDTO create(BookCreateDTO dto) {

        Genre genre = genreRepository.findById(dto.getGenreId())
                .orElseThrow(() -> new RuntimeException("Género no encontrado"));

        Publisher publisher = dto.getPublisherId() != null
                ? publisherRepository.findById(dto.getPublisherId())
                    .orElseThrow(() -> new RuntimeException("Editorial no encontrada"))
                : null;

        Shelf shelf = dto.getShelfId() != null
                ? shelfRepository.findById(dto.getShelfId())
                    .orElseThrow(() -> new RuntimeException("Estantería no encontrada"))
                : null;

        Book book = bookMapper.toEntity(dto, genre, publisher, shelf);
        bookRepository.save(book);

        return bookMapper.toResponse(book);
    }

    @Override
    public BookResponseDTO update(Long id, BookUpdateDTO dto) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        Genre genre = dto.getGenreId() != null
                ? genreRepository.findById(dto.getGenreId())
                    .orElseThrow(() -> new RuntimeException("Género no encontrado"))
                : null;

        Publisher publisher = dto.getPublisherId() != null
                ? publisherRepository.findById(dto.getPublisherId())
                    .orElseThrow(() -> new RuntimeException("Editorial no encontrada"))
                : null;

        Shelf shelf = dto.getShelfId() != null
                ? shelfRepository.findById(dto.getShelfId())
                    .orElseThrow(() -> new RuntimeException("Estantería no encontrada"))
                : null;

        bookMapper.updateEntity(dto, book, genre, publisher, shelf);
        bookRepository.save(book);

        return bookMapper.toResponse(book);
    }

    @Override
    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Libro no encontrado");
        }
        bookRepository.deleteById(id);
    }

    @Override
    public BookResponseDTO findById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        return bookMapper.toResponse(book);
    }

    @Override
    public List<BookResponseDTO> findAll() {
        return bookRepository.findAll()
                .stream()
                .map(bookMapper::toResponse)
                .toList();
    }
}
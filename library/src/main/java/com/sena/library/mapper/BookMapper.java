package com.sena.library.mapper;

import com.sena.library.dto.request.BookCreateDTO;
import com.sena.library.dto.request.BookUpdateDTO;
import com.sena.library.dto.response.BookResponseDTO;
import com.sena.library.model.Book;
import com.sena.library.model.Genre;
import com.sena.library.model.Publisher;
import com.sena.library.model.Shelf;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public Book toEntity(BookCreateDTO dto, Genre genre, Publisher publisher, Shelf shelf) {
        if (dto == null) return null;

        return Book.builder()
                .title(dto.getTitle())
                .isbn(dto.getIsbn())
                .publishedDate(dto.getPublishedDate())
                .author(dto.getAuthor())
                .genre(genre)
                .publisher(publisher)
                .shelf(shelf)
                .build();
    }

    public BookResponseDTO toResponse(Book entity) {
        if (entity == null) return null;

        return BookResponseDTO.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .isbn(entity.getIsbn())
                .publishedDate(entity.getPublishedDate())
                .author(entity.getAuthor())
                .genreId(entity.getGenre() != null ? entity.getGenre().getId() : null)
                .publisherId(entity.getPublisher() != null ? entity.getPublisher().getId() : null)
                .shelfId(entity.getShelf() != null ? entity.getShelf().getId() : null)
                .build();
    }

    public void updateEntity(BookUpdateDTO dto, Book entity, Genre genre, Publisher publisher, Shelf shelf) {
        if (dto == null || entity == null) return;

        entity.setTitle(dto.getTitle());
        entity.setPublishedDate(dto.getPublishedDate());
        entity.setAuthor(dto.getAuthor());

        if (genre != null) entity.setGenre(genre);
        if (publisher != null) entity.setPublisher(publisher);
        if (shelf != null) entity.setShelf(shelf);
    }
}
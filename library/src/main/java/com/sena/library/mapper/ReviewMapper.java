package com.sena.library.mapper;

import com.sena.library.dto.request.ReviewCreateDTO;
import com.sena.library.dto.request.ReviewUpdateDTO;
import com.sena.library.dto.response.ReviewResponseDTO;
import com.sena.library.model.Book;
import com.sena.library.model.Reader;
import com.sena.library.model.Review;
import org.springframework.stereotype.Component;

@Component
public class ReviewMapper {

    public Review toEntity(ReviewCreateDTO dto, Book book, Reader reader) {
        if (dto == null) return null;

        return Review.builder()
                .rating(dto.getRating())
                .comment(dto.getComment())
                .book(book)
                .reader(reader)
                .build();
    }

    public ReviewResponseDTO toResponse(Review entity) {
        if (entity == null) return null;

        return ReviewResponseDTO.builder()
                .id(entity.getId())
                .rating(entity.getRating())
                .comment(entity.getComment())
                .bookId(entity.getBook().getId())
                .readerId(entity.getReader().getId())
                .build();
    }

    public void updateEntity(ReviewUpdateDTO dto, Review entity) {
        if (dto == null || entity == null) return;

        entity.setRating(dto.getRating());
        entity.setComment(dto.getComment());
    }
}
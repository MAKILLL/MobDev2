package ru.mirea.lotov.bookguide.data.mapper;

import java.util.ArrayList;
import java.util.List;

import ru.mirea.lotov.bookguide.data.network.BookDto;
import ru.mirea.lotov.bookguide.data.storage.room.BookEntity;
import ru.mirea.lotov.bookguide.domain.models.Book;

public class BookMapper {

    public static Book fromDto(BookDto dto) {
        if (dto == null) return null;
        return new Book(
                safe(dto.id),
                safe(dto.title),
                safe(dto.subtitle),
                safe(dto.authors),
                safe(dto.image),
                safe(dto.description),
                safe(dto.year),
                safe(dto.pages),
                safe(dto.publisher)
        );
    }

    public static List<Book> fromDtoList(List<BookDto> dtos) {
        List<Book> result = new ArrayList<>();
        if (dtos == null) return result;
        for (BookDto dto : dtos) {
            result.add(fromDto(dto));
        }
        return result;
    }

    public static Book fromEntity(BookEntity entity) {
        if (entity == null) return null;
        return new Book(
                entity.id,
                safe(entity.title),
                safe(entity.subtitle),
                safe(entity.authors),
                safe(entity.imageUrl),
                safe(entity.description),
                safe(entity.year),
                safe(entity.pages),
                safe(entity.publisher)
        );
    }

    public static List<Book> fromEntityList(List<BookEntity> entities) {
        List<Book> result = new ArrayList<>();
        if (entities == null) return result;
        for (BookEntity entity : entities) {
            result.add(fromEntity(entity));
        }
        return result;
    }

    public static BookEntity toEntity(Book book) {
        return new BookEntity(
                book.getId(),
                book.getTitle(),
                book.getSubtitle(),
                book.getAuthors(),
                book.getImageUrl(),
                book.getDescription(),
                book.getYear(),
                book.getPages(),
                book.getPublisher()
        );
    }

    private static String safe(String value) {
        return value == null ? "" : value;
    }
}

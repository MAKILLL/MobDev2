package ru.mirea.lotov.bookguide.data.network;

import java.util.ArrayList;
import java.util.List;

// Замоканный сетевой слой на этапе ПР2-ПР4 (в ПР5 подключаем реальный Retrofit к dBooks API)
public class NetworkApi {
    private final List<BookDto> mockBooks = new ArrayList<>();

    public NetworkApi() {
        mockBooks.add(new BookDto(
                "1098127463",
                "Security as Code",
                "DevSecOps Patterns with AWS",
                "BK Sarthak Das, Virginia Chu",
                "https://www.dbooks.org/img/books/1098127463s.jpg",
                "Практическое руководство по автоматизации безопасности в облачных приложениях и CI/CD.",
                "2023", "122", "O'Reilly Media"
        ));
        mockBooks.add(new BookDto(
                "1503212300",
                "Clean Architecture",
                "A Craftsman's Guide to Software Structure",
                "Robert C. Martin",
                "https://www.dbooks.org/img/books/1098127463s.jpg",
                "Принципы разделения приложения на слои domain, data и presentation и правило зависимостей.",
                "2017", "432", "Prentice Hall"
        ));
        mockBooks.add(new BookDto(
                "149207800X",
                "Head First Design Patterns",
                "Building Extensible and Maintainable OO Software",
                "Eric Freeman, Elisabeth Robson",
                "https://www.dbooks.org/img/books/1098127463s.jpg",
                "Понятный разбор основных паттернов проектирования: Observer, Factory, Strategy, Repository.",
                "2020", "672", "O'Reilly Media"
        ));
        mockBooks.add(new BookDto(
                "0134685997",
                "Effective Java",
                "Best Practices for the Java Platform",
                "Joshua Bloch",
                "https://www.dbooks.org/img/books/1098127463s.jpg",
                "Сборник практических рекомендаций по написанию надежного и чистого кода на Java.",
                "2018", "416", "Addison-Wesley"
        ));
        mockBooks.add(new BookDto(
                "1491950358",
                "Building Microservices",
                "Designing Fine-Grained Systems",
                "Sam Newman",
                "https://www.dbooks.org/img/books/1098127463s.jpg",
                "Проектирование распределенных систем, REST API, взаимодействие сервисов и хранение данных.",
                "2021", "616", "O'Reilly Media"
        ));
        mockBooks.add(new BookDto(
                "1491973897",
                "Fluent Python",
                "Clear, Concise, and Effective Programming",
                "Luciano Ramalho",
                "https://www.dbooks.org/img/books/1098127463s.jpg",
                "Глубокий разбор структур данных, моделей объектов и асинхронного программирования.",
                "2022", "1012", "O'Reilly Media"
        ));
    }

    public List<BookDto> fetchBooks() {
        return new ArrayList<>(mockBooks);
    }

    public List<BookDto> searchBooks(String query) {
        List<BookDto> filtered = new ArrayList<>();
        String q = query == null ? "" : query.trim().toLowerCase();
        for (BookDto dto : mockBooks) {
            if (dto.title.toLowerCase().contains(q) || dto.authors.toLowerCase().contains(q)) {
                filtered.add(dto);
            }
        }
        return filtered;
    }

    public BookDto fetchBookById(String id) {
        for (BookDto dto : mockBooks) {
            if (dto.id.equals(id)) {
                return dto;
            }
        }
        return mockBooks.get(0);
    }
}

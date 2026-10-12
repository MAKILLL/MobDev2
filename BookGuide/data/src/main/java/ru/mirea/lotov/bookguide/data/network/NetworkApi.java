package ru.mirea.lotov.bookguide.data.network;

import android.util.Log;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

// Сетевой источник данных на Retrofit (https://www.dbooks.org/api/)
public class NetworkApi {
    private static final String TAG = "NetworkApi";
    private static final String BASE_URL = "https://www.dbooks.org/api/";

    private final DBooksApiService apiService;
    private String lastError = null;

    public NetworkApi() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        this.apiService = retrofit.create(DBooksApiService.class);
    }

    public String getLastError() {
        return lastError;
    }

    public List<BookDto> fetchBooks() {
        lastError = null;
        try {
            Response<BooksResponseDto> response = apiService.getRecentBooks().execute();
            if (response.isSuccessful() && response.body() != null && response.body().books != null) {
                return response.body().books;
            }
            lastError = "Ошибка сервера: HTTP " + response.code();
            Log.e(TAG, lastError);
        } catch (IOException e) {
            lastError = "Нет подключения к сети: " + e.getMessage();
            Log.e(TAG, lastError, e);
        }
        return getFallbackBooks();
    }

    public List<BookDto> searchBooks(String query) {
        lastError = null;
        if (query == null || query.trim().isEmpty()) {
            return fetchBooks();
        }
        try {
            Response<BooksResponseDto> response = apiService.searchBooks(query.trim()).execute();
            if (response.isSuccessful() && response.body() != null && response.body().books != null) {
                return response.body().books;
            }
            lastError = "Ничего не найдено (HTTP " + response.code() + ")";
        } catch (IOException e) {
            lastError = "Ошибка поиска: " + e.getMessage();
            Log.e(TAG, lastError, e);
        }
        return new ArrayList<>();
    }

    public BookDto fetchBookById(String id) {
        lastError = null;
        try {
            Response<BookDto> response = apiService.getBookDetails(id).execute();
            if (response.isSuccessful() && response.body() != null) {
                return response.body();
            }
            lastError = "Не удалось загрузить книгу (HTTP " + response.code() + ")";
        } catch (IOException e) {
            lastError = "Ошибка загрузки деталей: " + e.getMessage();
            Log.e(TAG, lastError, e);
        }
        for (BookDto dto : getFallbackBooks()) {
            if (dto.id.equals(id)) return dto;
        }
        return getFallbackBooks().get(0);
    }

    // Резервный список, если запрос не прошел (например, без интернета)
    private List<BookDto> getFallbackBooks() {
        List<BookDto> fallback = new ArrayList<>();
        fallback.add(new BookDto(
                "1098127463",
                "Security as Code",
                "DevSecOps Patterns with AWS",
                "BK Sarthak Das, Virginia Chu",
                "https://www.dbooks.org/img/books/1098127463s.jpg",
                "Практическое руководство по автоматизации безопасности в облачных приложениях.",
                "2023", "122", "O'Reilly Media"
        ));
        fallback.add(new BookDto(
                "1503212300",
                "Clean Architecture",
                "A Craftsman's Guide to Software Structure",
                "Robert C. Martin",
                "https://www.dbooks.org/img/books/1098127463s.jpg",
                "Принципы разделения приложения на слои domain, data и presentation.",
                "2017", "432", "Prentice Hall"
        ));
        return fallback;
    }
}

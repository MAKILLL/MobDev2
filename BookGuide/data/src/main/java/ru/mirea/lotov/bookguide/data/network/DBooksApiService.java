package ru.mirea.lotov.bookguide.data.network;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface DBooksApiService {
    @GET("recent")
    Call<BooksResponseDto> getRecentBooks();

    @GET("search/{query}")
    Call<BooksResponseDto> searchBooks(@Path("query") String query);

    @GET("book/{id}")
    Call<BookDto> getBookDetails(@Path("id") String id);
}

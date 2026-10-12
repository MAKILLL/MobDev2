package ru.mirea.lotov.bookguide.data.network;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class BooksResponseDto {
    @SerializedName("status")
    public String status;

    @SerializedName("total")
    public int total;

    @SerializedName("books")
    public List<BookDto> books;
}

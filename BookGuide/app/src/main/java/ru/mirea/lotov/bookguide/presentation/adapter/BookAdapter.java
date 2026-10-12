package ru.mirea.lotov.bookguide.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.domain.models.Book;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    public interface OnBookClickListener {
        void onBookClick(Book book);
    }

    private List<Book> books = new ArrayList<>();
    private final OnBookClickListener clickListener;

    public BookAdapter(OnBookClickListener clickListener) {
        this.clickListener = clickListener;
    }

    public void setBooks(List<Book> newBooks) {
        this.books = newBooks == null ? new ArrayList<>() : newBooks;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book book = books.get(position);
        holder.titleView.setText(book.getTitle());
        holder.authorView.setText(book.getAuthors());
        holder.subtitleView.setText(book.getSubtitle());

        if (book.getImageUrl() != null && !book.getImageUrl().isEmpty()) {
            Picasso.get()
                    .load(book.getImageUrl())
                    .placeholder(R.drawable.ic_book_placeholder)
                    .error(R.drawable.ic_book_placeholder)
                    .resize(160, 220)
                    .centerCrop()
                    .into(holder.coverView);
        } else {
            holder.coverView.setImageResource(R.drawable.ic_book_placeholder);
        }

        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onBookClick(book);
            }
        });
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {
        final ImageView coverView;
        final TextView titleView;
        final TextView authorView;
        final TextView subtitleView;

        BookViewHolder(@NonNull View itemView) {
            super(itemView);
            coverView = itemView.findViewById(R.id.imageViewBookCover);
            titleView = itemView.findViewById(R.id.textViewBookTitle);
            authorView = itemView.findViewById(R.id.textViewBookAuthor);
            subtitleView = itemView.findViewById(R.id.textViewBookSubtitle);
        }
    }
}

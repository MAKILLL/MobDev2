package ru.mirea.lotov.bookguide.presentation.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.squareup.picasso.Picasso;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.domain.models.Book;
import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.presentation.BookViewModelFactory;
import ru.mirea.lotov.bookguide.presentation.MainViewModel;

public class BookDetailsFragment extends Fragment {
    private MainViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_book_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity(), new BookViewModelFactory(requireContext()))
                .get(MainViewModel.class);

        ImageView coverView = view.findViewById(R.id.imageViewDetailCover);
        TextView titleView = view.findViewById(R.id.textViewDetailTitle);
        TextView metaView = view.findViewById(R.id.textViewDetailMeta);
        TextView descView = view.findViewById(R.id.textViewDetailDescription);
        Button buttonFav = view.findViewById(R.id.buttonToggleFavorite);
        TextView guestHint = view.findViewById(R.id.textViewGuestHint);

        UserProfile user = viewModel.getUserProfile().getValue();
        boolean isGuest = (user == null || user.isGuest());
        buttonFav.setEnabled(!isGuest);
        guestHint.setVisibility(isGuest ? View.VISIBLE : View.GONE);

        viewModel.getSelectedBook().observe(getViewLifecycleOwner(), book -> {
            if (book == null) return;
            titleView.setText(book.getTitle());

            StringBuilder meta = new StringBuilder(book.getAuthors());
            if (!book.getYear().isEmpty()) meta.append(" • ").append(book.getYear());
            if (!book.getPages().isEmpty()) meta.append(" • ").append(book.getPages()).append(" стр.");
            if (!book.getPublisher().isEmpty()) meta.append("\n").append(book.getPublisher());
            metaView.setText(meta.toString());

            String desc = book.getDescription().isEmpty() ? book.getSubtitle() : book.getDescription();
            descView.setText(desc.isEmpty() ? "Описание загружается..." : desc);

            if (!book.getImageUrl().isEmpty()) {
                Picasso.get()
                        .load(book.getImageUrl())
                        .placeholder(R.drawable.ic_book_placeholder)
                        .error(R.drawable.ic_book_placeholder)
                        .into(coverView);
            }
            updateFavoriteButton(buttonFav, book);
        });

        viewModel.getFavoriteBooks().observe(getViewLifecycleOwner(), favs -> {
            Book current = viewModel.getSelectedBook().getValue();
            if (current != null) {
                updateFavoriteButton(buttonFav, current);
            }
        });

        buttonFav.setOnClickListener(v -> {
            Book current = viewModel.getSelectedBook().getValue();
            if (current != null && !isGuest) {
                viewModel.toggleFavorite(current);
                Toast.makeText(requireContext(),
                        viewModel.isFavorite(current.getId()) ? "Добавлено в избранное" : "Удалено из избранного",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateFavoriteButton(Button button, Book book) {
        button.setText(viewModel.isFavorite(book.getId())
                ? "Удалить из избранного"
                : "Добавить в избранное");
    }
}

package ru.mirea.lotov.bookguide.presentation.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.presentation.BookViewModelFactory;
import ru.mirea.lotov.bookguide.presentation.MainViewModel;
import ru.mirea.lotov.bookguide.presentation.adapter.BookAdapter;

public class FavoritesFragment extends Fragment {
    private MainViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_favorites, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity(), new BookViewModelFactory(requireContext()))
                .get(MainViewModel.class);

        TextView emptyView = view.findViewById(R.id.textViewFavoritesEmpty);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewFavorites);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        UserProfile user = viewModel.getUserProfile().getValue();
        if (user == null || user.isGuest()) {
            emptyView.setText("Избранное доступно только авторизованным пользователям.\nПерейдите в «Профиль», чтобы войти.");
            emptyView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
            return;
        }

        BookAdapter adapter = new BookAdapter(book -> {
            viewModel.selectBook(book);
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new BookDetailsFragment())
                    .addToBackStack("book_details")
                    .commit();
        });
        recyclerView.setAdapter(adapter);

        viewModel.getFavoriteBooks().observe(getViewLifecycleOwner(), favs -> {
            boolean isEmpty = (favs == null || favs.isEmpty());
            emptyView.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
            recyclerView.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
            adapter.setBooks(favs);
        });
    }
}

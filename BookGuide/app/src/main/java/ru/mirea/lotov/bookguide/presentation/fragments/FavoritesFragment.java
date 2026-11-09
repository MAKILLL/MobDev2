package ru.mirea.lotov.bookguide.presentation.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.databinding.FragmentFavoritesBinding;
import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.presentation.BookViewModelFactory;
import ru.mirea.lotov.bookguide.presentation.MainViewModel;
import ru.mirea.lotov.bookguide.presentation.adapter.BookAdapter;

public class FavoritesFragment extends Fragment {
    private FragmentFavoritesBinding binding;
    private MainViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentFavoritesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity(), new BookViewModelFactory(requireContext()))
                .get(MainViewModel.class);

        binding.recyclerViewFavorites.setLayoutManager(new LinearLayoutManager(requireContext()));

        UserProfile user = viewModel.getUserProfile().getValue();
        if (user == null || user.isGuest()) {
            binding.textViewFavoritesEmpty.setText("Избранное доступно только авторизованным пользователям.\nПерейдите в «Профиль», чтобы войти.");
            binding.textViewFavoritesEmpty.setVisibility(View.VISIBLE);
            binding.recyclerViewFavorites.setVisibility(View.GONE);
            return;
        }

        BookAdapter adapter = new BookAdapter(book -> {
            viewModel.selectBook(book);
            Navigation.findNavController(view).navigate(R.id.action_favorites_to_details);
        });
        binding.recyclerViewFavorites.setAdapter(adapter);

        viewModel.getFavoriteBooks().observe(getViewLifecycleOwner(), favs -> {
            boolean isEmpty = (favs == null || favs.isEmpty());
            binding.textViewFavoritesEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
            binding.recyclerViewFavorites.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
            adapter.setBooks(favs);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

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
import ru.mirea.lotov.bookguide.databinding.FragmentBookCatalogBinding;
import ru.mirea.lotov.bookguide.presentation.BookViewModelFactory;
import ru.mirea.lotov.bookguide.presentation.MainViewModel;
import ru.mirea.lotov.bookguide.presentation.adapter.BookAdapter;

public class BookCatalogFragment extends Fragment {
    private FragmentBookCatalogBinding binding;
    private MainViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentBookCatalogBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity(), new BookViewModelFactory(requireContext()))
                .get(MainViewModel.class);

        binding.recyclerViewCatalog.setLayoutManager(new LinearLayoutManager(requireContext()));
        BookAdapter adapter = new BookAdapter(book -> {
            viewModel.selectBook(book);
            Navigation.findNavController(view).navigate(R.id.action_catalog_to_details);
        });
        binding.recyclerViewCatalog.setAdapter(adapter);

        viewModel.getNetworkBooks().observe(getViewLifecycleOwner(), adapter::setBooks);
        viewModel.getCombinedFeed().observe(getViewLifecycleOwner(), binding.textViewCatalogStatus::setText);

        binding.buttonSearch.setOnClickListener(v ->
                viewModel.searchBooks(binding.editTextSearch.getText().toString()));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}

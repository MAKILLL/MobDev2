package ru.mirea.lotov.bookguide.presentation.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.presentation.BookViewModelFactory;
import ru.mirea.lotov.bookguide.presentation.MainViewModel;
import ru.mirea.lotov.bookguide.presentation.adapter.BookAdapter;

public class BookCatalogFragment extends Fragment {
    private MainViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_book_catalog, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity(), new BookViewModelFactory(requireContext()))
                .get(MainViewModel.class);

        EditText editSearch = view.findViewById(R.id.editTextSearch);
        TextView textStatus = view.findViewById(R.id.textViewCatalogStatus);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewCatalog);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        BookAdapter adapter = new BookAdapter(book -> {
            viewModel.selectBook(book);
            // Переход на страницу книги с сохранением в бэк-стеке
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new BookDetailsFragment())
                    .addToBackStack("book_details")
                    .commit();
        });
        recyclerView.setAdapter(adapter);

        viewModel.getNetworkBooks().observe(getViewLifecycleOwner(), adapter::setBooks);
        viewModel.getCombinedFeed().observe(getViewLifecycleOwner(), textStatus::setText);

        view.findViewById(R.id.buttonSearch).setOnClickListener(v ->
                viewModel.searchBooks(editSearch.getText().toString()));
    }
}

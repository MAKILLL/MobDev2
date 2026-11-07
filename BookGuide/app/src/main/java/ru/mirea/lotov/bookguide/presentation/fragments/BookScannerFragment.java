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

import java.util.Locale;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.presentation.BookViewModelFactory;
import ru.mirea.lotov.bookguide.presentation.MainViewModel;

public class BookScannerFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_book_scanner, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MainViewModel viewModel = new ViewModelProvider(requireActivity(), new BookViewModelFactory(requireContext()))
                .get(MainViewModel.class);

        TextView resultView = view.findViewById(R.id.textViewRecognitionResult);
        viewModel.getRecognitionResult().observe(getViewLifecycleOwner(), res -> {
            if (res != null) {
                resultView.setText(String.format(Locale.getDefault(),
                        "Результат: %s\nУверенность: %.0f%%",
                        res.getLabel(), res.getConfidence() * 100f));
            }
        });

        view.findViewById(R.id.buttonRecognizeCover).setOnClickListener(v ->
                viewModel.recognizeSampleCover());
    }
}

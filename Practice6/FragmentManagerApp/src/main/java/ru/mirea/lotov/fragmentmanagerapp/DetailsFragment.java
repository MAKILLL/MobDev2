package ru.mirea.lotov.fragmentmanagerapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import java.util.HashMap;
import java.util.Map;

public class DetailsFragment extends Fragment {
    private final Map<String, String> detailsMap = new HashMap<>();

    public DetailsFragment() {
        detailsMap.put("Россия", "Столица: Москва\nНаселение: ~146 млн\nКонтинент: Евразия");
        detailsMap.put("Бразилия", "Столица: Бразилиа\nНаселение: ~215 млн\nКонтинент: Южная Америка");
        detailsMap.put("Индия", "Столица: Нью-Дели\nНаселение: ~1.43 млрд\nКонтинент: Азия");
        detailsMap.put("Китай", "Столица: Пекин\nНаселение: ~1.41 млрд\nКонтинент: Азия");
        detailsMap.put("ЮАР", "Столица: Претория / Кейптаун\nНаселение: ~60 млн\nКонтинент: Африка");
        detailsMap.put("Египет", "Столица: Каир\nНаселение: ~110 млн\nКонтинент: Африка");
        detailsMap.put("ОАЭ", "Столица: Абу-Даби\nНаселение: ~10 млн\nКонтинент: Азия");
        detailsMap.put("Иран", "Столица: Тегеран\nНаселение: ~89 млн\nКонтинент: Азия");
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView titleView = view.findViewById(R.id.textViewCountryTitle);
        TextView detailsView = view.findViewById(R.id.textViewCountryDetails);

        ShareViewModel viewModel = new ViewModelProvider(requireActivity()).get(ShareViewModel.class);
        viewModel.getSomeValue().observe(getViewLifecycleOwner(), country -> {
            titleView.setText(country);
            String info = detailsMap.getOrDefault(country, "Нет дополнительной информации");
            detailsView.setText(info);
        });
    }
}

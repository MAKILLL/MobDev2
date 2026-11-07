package ru.mirea.lotov.bookguide.presentation.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.presentation.AuthActivity;
import ru.mirea.lotov.bookguide.presentation.BookViewModelFactory;
import ru.mirea.lotov.bookguide.presentation.MainViewModel;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MainViewModel viewModel = new ViewModelProvider(requireActivity(), new BookViewModelFactory(requireContext()))
                .get(MainViewModel.class);

        TextView emailView = view.findViewById(R.id.textViewProfileEmail);
        TextView roleView = view.findViewById(R.id.textViewProfileRole);
        TextView statsView = view.findViewById(R.id.textViewProfileStats);
        Button authButton = view.findViewById(R.id.buttonAuthAction);

        viewModel.getUserProfile().observe(getViewLifecycleOwner(), user -> {
            if (user == null) return;
            emailView.setText(user.getEmail());
            roleView.setText(user.isGuest() ? "Гостевой режим" : "Авторизованный пользователь");
            authButton.setText(user.isGuest() ? "Войти в аккаунт" : "Выйти из аккаунта");
        });

        viewModel.getCombinedFeed().observe(getViewLifecycleOwner(), summary ->
                statsView.setText(summary + "\nСтудент №15 (Лотов)\nХранилище: Room + SharedPreferences"));

        authButton.setOnClickListener(v -> {
            UserProfile user = viewModel.getUserProfile().getValue();
            if (user != null && !user.isGuest()) {
                viewModel.logout();
            }
            startActivity(new Intent(requireContext(), AuthActivity.class));
            requireActivity().finish();
        });
    }
}

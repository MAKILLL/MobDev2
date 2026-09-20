package ru.mirea.lotov.bookguide.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.lotov.bookguide.R;

public class AuthActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        EditText editTextEmail = findViewById(R.id.editTextEmail);
        EditText editTextPassword = findViewById(R.id.editTextPassword);
        TextView textViewAuthStatus = findViewById(R.id.textViewAuthStatus);

        AuthViewModel viewModel = new ViewModelProvider(this, new BookViewModelFactory(this))
                .get(AuthViewModel.class);

        viewModel.getAuthSuccess().observe(this, profile -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });

        viewModel.getAuthError().observe(this, error -> {
            textViewAuthStatus.setText(error);
            textViewAuthStatus.setVisibility(View.VISIBLE);
        });

        findViewById(R.id.buttonLogin).setOnClickListener(v ->
                viewModel.login(
                        editTextEmail.getText().toString(),
                        editTextPassword.getText().toString()
                ));

        findViewById(R.id.buttonRegister).setOnClickListener(v ->
                viewModel.register(
                        editTextEmail.getText().toString(),
                        editTextPassword.getText().toString()
                ));

        findViewById(R.id.buttonGuest).setOnClickListener(v -> viewModel.loginAsGuest());
    }
}

package ru.mirea.lotov.bookguide.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.data.repository.AuthRepositoryImpl;
import ru.mirea.lotov.bookguide.data.storage.sharedprefs.SharedPrefUserStorage;
import ru.mirea.lotov.bookguide.domain.models.UserProfile;
import ru.mirea.lotov.bookguide.domain.repository.AuthRepository;
import ru.mirea.lotov.bookguide.domain.usecases.LoginUseCase;
import ru.mirea.lotov.bookguide.domain.usecases.RegisterUseCase;

public class AuthActivity extends AppCompatActivity {

    private EditText editTextEmail;
    private EditText editTextPassword;
    private TextView textViewAuthStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        textViewAuthStatus = findViewById(R.id.textViewAuthStatus);

        AuthRepository authRepository = new AuthRepositoryImpl(
                getApplicationContext(),
                new SharedPrefUserStorage(getApplicationContext())
        );
        LoginUseCase loginUseCase = new LoginUseCase(authRepository);
        RegisterUseCase registerUseCase = new RegisterUseCase(authRepository);

        AuthRepository.AuthCallback callback = new AuthRepository.AuthCallback() {
            @Override
            public void onSuccess(UserProfile profile) {
                openMainScreen();
            }

            @Override
            public void onError(String message) {
                textViewAuthStatus.setText(message);
                textViewAuthStatus.setVisibility(View.VISIBLE);
            }
        };

        findViewById(R.id.buttonLogin).setOnClickListener(v ->
                loginUseCase.execute(
                        editTextEmail.getText().toString(),
                        editTextPassword.getText().toString(),
                        callback
                ));

        findViewById(R.id.buttonRegister).setOnClickListener(v ->
                registerUseCase.execute(
                        editTextEmail.getText().toString(),
                        editTextPassword.getText().toString(),
                        callback
                ));

        findViewById(R.id.buttonGuest).setOnClickListener(v -> {
            loginUseCase.loginAsGuest();
            openMainScreen();
        });
    }

    private void openMainScreen() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}

package ru.mirea.lotov.bookguide.presentation;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.lotov.bookguide.R;
import ru.mirea.lotov.bookguide.presentation.fragments.BookCatalogFragment;
import ru.mirea.lotov.bookguide.presentation.fragments.BookScannerFragment;
import ru.mirea.lotov.bookguide.presentation.fragments.FavoritesFragment;
import ru.mirea.lotov.bookguide.presentation.fragments.ProfileFragment;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализируем общую ViewModel на уровне Activity для обмена данными между фрагментами
        new ViewModelProvider(this, new BookViewModelFactory(this)).get(MainViewModel.class);

        if (savedInstanceState == null) {
            openFragment(new BookCatalogFragment(), false);
        }

        findViewById(R.id.btnNavCatalog).setOnClickListener(v -> openFragment(new BookCatalogFragment(), true));
        findViewById(R.id.btnNavFavorites).setOnClickListener(v -> openFragment(new FavoritesFragment(), true));
        findViewById(R.id.btnNavScanner).setOnClickListener(v -> openFragment(new BookScannerFragment(), true));
        findViewById(R.id.btnNavProfile).setOnClickListener(v -> openFragment(new ProfileFragment(), true));
    }

    private void openFragment(Fragment fragment, boolean addToBackStack) {
        var tx = getSupportFragmentManager().beginTransaction()
                .setReorderingAllowed(true)
                .replace(R.id.fragment_container, fragment);
        if (addToBackStack) {
            tx.addToBackStack(fragment.getClass().getSimpleName());
        }
        tx.commit();
    }
}

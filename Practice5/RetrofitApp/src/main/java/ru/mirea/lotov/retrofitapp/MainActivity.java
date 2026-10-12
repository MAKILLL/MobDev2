package ru.mirea.lotov.retrofitapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import com.squareup.picasso.OkHttp3Downloader;
import com.squareup.picasso.Picasso;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {
    public static final String TAG = "RetrofitApp";
    public static final String BASE_URL = "https://jsonplaceholder.typicode.com/";

    private RecyclerView recyclerView;
    private TodoAdapter todoAdapter;
    private ApiService apiService;

    private boolean centerCrop = true;
    private int imageSize = 120;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Настраиваем Picasso на HTTP/1.1 для стабильной загрузки картинок на эмуляторе
        OkHttpClient client = new OkHttpClient.Builder()
                .protocols(Collections.singletonList(Protocol.HTTP_1_1))
                .connectTimeout(15, TimeUnit.SECONDS)
                .readTimeout(20, TimeUnit.SECONDS)
                .build();
        try {
            Picasso.setSingletonInstance(new Picasso.Builder(getApplicationContext())
                    .downloader(new OkHttp3Downloader(client))
                    .build());
        } catch (IllegalStateException ignored) {
        }

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Button buttonToggleCrop = findViewById(R.id.buttonToggleCrop);
        Button buttonToggleSize = findViewById(R.id.buttonToggleSize);

        buttonToggleCrop.setOnClickListener(v -> {
            centerCrop = !centerCrop;
            buttonToggleCrop.setText(centerCrop ? "Режим: centerCrop" : "Режим: centerInside");
            if (todoAdapter != null) {
                todoAdapter.updatePicassoOptions(centerCrop, imageSize);
            }
        });

        buttonToggleSize.setOnClickListener(v -> {
            imageSize = (imageSize == 120) ? 240 : 120;
            buttonToggleSize.setText("Размер: " + imageSize + "px");
            if (todoAdapter != null) {
                todoAdapter.updatePicassoOptions(centerCrop, imageSize);
            }
        });

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        apiService = retrofit.create(ApiService.class);

        loadTodos();
    }

    private void loadTodos() {
        apiService.getTodos().enqueue(new Callback<List<Todo>>() {
            @Override
            public void onResponse(@NonNull Call<List<Todo>> call, @NonNull Response<List<Todo>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Todo> todos = response.body();
                    todoAdapter = new TodoAdapter(MainActivity.this, todos, MainActivity.this::sendUpdateTodo);
                    recyclerView.setAdapter(todoAdapter);
                } else {
                    Log.e(TAG, "onResponse error code: " + response.code());
                    Toast.makeText(MainActivity.this, "Ошибка сервера: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Todo>> call, @NonNull Throwable t) {
                Log.e(TAG, "onFailure: " + t.getMessage());
                Toast.makeText(MainActivity.this, "Ошибка сети: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void sendUpdateTodo(Todo todo, boolean isChecked) {
        apiService.updateTodo(todo.getId(), todo).enqueue(new Callback<Todo>() {
            @Override
            public void onResponse(@NonNull Call<Todo> call, @NonNull Response<Todo> response) {
                if (response.isSuccessful()) {
                    String status = isChecked ? "выполнено" : "не выполнено";
                    Toast.makeText(MainActivity.this, "Todo #" + todo.getId() + ": " + status + " (HTTP " + response.code() + ")", Toast.LENGTH_SHORT).show();
                } else {
                    Log.e(TAG, "updateTodo error: " + response.code());
                }
            }

            @Override
            public void onFailure(@NonNull Call<Todo> call, @NonNull Throwable t) {
                Log.e(TAG, "updateTodo failure: " + t.getMessage());
                Toast.makeText(MainActivity.this, "Не удалось обновить Todo", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

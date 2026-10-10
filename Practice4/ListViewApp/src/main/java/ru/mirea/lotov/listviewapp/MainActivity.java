package ru.mirea.lotov.listviewapp;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final String[][] books = {
            {"Федор Достоевский", "Преступление и наказание"},
            {"Федор Достоевский", "Братья Карамазовы"},
            {"Федор Достоевский", "Идиот"},
            {"Лев Толстой", "Война и мир"},
            {"Лев Толстой", "Анна Каренина"},
            {"Михаил Булгаков", "Мастер и Маргарита"},
            {"Михаил Булгаков", "Собачье сердце"},
            {"Александр Пушкин", "Евгений Онегин"},
            {"Михаил Лермонтов", "Герой нашего времени"},
            {"Николай Гоголь", "Мертвые души"},
            {"Иван Тургенев", "Отцы и дети"},
            {"Антон Чехов", "Вишневый сад"},
            {"Евгений Замятин", "Мы"},
            {"Джордж Оруэлл", "1984"},
            {"Олдос Хаксли", "О дивный новый мир"},
            {"Рэй Брэдбери", "451 градус по Фаренгейту"},
            {"Эрих Мария Ремарк", "На Западном фронте без перемен"},
            {"Эрих Мария Ремарк", "Три товарища"},
            {"Эрнест Хемингуэй", "Старик и море"},
            {"Фрэнсис Скотт Фицджеральд", "Великий Гэтсби"},
            {"Джером Сэлинджер", "Над пропастью во ржи"},
            {"Харпер Ли", "Убить пересмешника"},
            {"Габриэль Гарсиа Маркес", "Сто лет одиночества"},
            {"Джон Толкин", "Властелин колец"},
            {"Фрэнк Герберт", "Дюна"},
            {"Айзек Азимов", "Основание"},
            {"Станислав Лем", "Солярис"},
            {"Аркадий и Борис Стругацкие", "Пикник на обочине"},
            {"Роберт Мартин", "Чистая архитектура"},
            {"Роберт Мартин", "Чистый код"},
            {"Джошуа Блох", "Effective Java"},
            {"Мартин Клеппман", "Высоконагруженные приложения"},
            {"Томас Кормен", "Алгоритмы: построение и анализ"},
            {"Эндрю Таненбаум", "Современные операционные системы"},
            {"Стив Макконнелл", "Совершенный код"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.books_list_view);

        // Переопределяем getView, чтобы заполнять оба текстовых поля стандартной разметки simple_list_item_2
        ArrayAdapter<String[]> adapter = new ArrayAdapter<String[]>(
                this,
                android.R.layout.simple_list_item_2,
                android.R.id.text1,
                books
        ) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView text1 = view.findViewById(android.R.id.text1);
                TextView text2 = view.findViewById(android.R.id.text2);

                String[] item = getItem(position);
                if (item != null) {
                    text1.setText((position + 1) + ". " + item[1]);
                    text2.setText(item[0]);
                }
                return view;
            }
        };

        listView.setAdapter(adapter);
    }
}

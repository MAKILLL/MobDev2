package ru.mirea.lotov.recyclerviewapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        recyclerView.setAdapter(new EventRecyclerViewAdapter(getEvents()));
    }

    private List<HistoricalEvent> getEvents() {
        List<HistoricalEvent> list = new ArrayList<>();
        list.add(new HistoricalEvent("1440 — Книгопечатание Гутенберга", "Изобретение печатного станка с подвижными литерами в Европе.", "ic_event_book"));
        list.add(new HistoricalEvent("1492 — Открытие Америки", "Экспедиция Христофора Колумба достигла берегов Нового Света.", "ic_event_globe"));
        list.add(new HistoricalEvent("1703 — Основание Санкт-Петербурга", "Петр I заложил Петропавловскую крепость в устье Невы.", "ic_event_history"));
        list.add(new HistoricalEvent("1869 — Периодическая таблица", "Д. И. Менделеев сформулировал периодический закон химических элементов.", "ic_event_science"));
        list.add(new HistoricalEvent("1903 — Первый полет братьев Райт", "Первый управляемый полет на самолете с двигателем.", "ic_event_space"));
        list.add(new HistoricalEvent("1957 — Запуск первого спутника", "СССР вывел на орбиту первый искусственный спутник Земли «Спутник-1».", "ic_event_space"));
        list.add(new HistoricalEvent("1961 — Полет Юрия Гагарина", "Первый полет человека в космос на корабле «Восток-1».", "ic_event_space"));
        list.add(new HistoricalEvent("1969 — Создание ARPANET", "Передача первого сообщения между узлами предшественника интернета.", "ic_event_science"));
        list.add(new HistoricalEvent("1989 — Всемирная паутина (WWW)", "Тим Бернерс-Ли предложил концепцию гипертекстовой сети Web.", "ic_event_globe"));
        list.add(new HistoricalEvent("2008 — Выход Android 1.0", "Релиз первой коммерческой версии ОС Android на HTC Dream.", "ic_event_history"));
        return list;
    }
}

package ru.mirea.lotov.fragmentapp;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class BlankFragment extends Fragment {
    private static final String TAG = "BlankFragment";

    private final String[] tasks = {
            "[Выполнено] Спроектировать Clean Architecture",
            "[Выполнено] Разделить проект на модули",
            "[Выполнено] Настроить ViewModel и LiveData",
            "[Выполнено] Подключить Retrofit и Picasso",
            "[В процессе] Изучить Fragment и FragmentManager"
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        Log.d(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_blank, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        int numberStudent = requireArguments().getInt("my_number_student", 0);
        Log.d(TAG, "Номер студента по списку: " + numberStudent);

        TextView textNumber = view.findViewById(R.id.textViewStudentNumber);
        textNumber.setText("Студент №" + numberStudent + " (Лотов) — Список дел");

        ListView listView = view.findViewById(R.id.listViewTasks);
        listView.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, tasks));
    }
}

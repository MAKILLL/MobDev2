package ru.mirea.lotov.resultapifragmentapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DataFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_data, container, false);

        EditText editText = view.findViewById(R.id.editTextInfo);
        Button button = view.findViewById(R.id.buttonOpenBottomSheet);

        button.setOnClickListener(click -> {
            String text = editText.getText().toString();
            Bundle bundle = new Bundle();
            bundle.putString("key", text);

            // Передаем данные в дочерний BottomSheetFragment и дублируем в Activity
            getChildFragmentManager().setFragmentResult("requestKey", bundle);
            getParentFragmentManager().setFragmentResult("requestKey", bundle);

            BottomSheetFragment bottomSheet = new BottomSheetFragment();
            bottomSheet.show(getChildFragmentManager(), "ModalBottomSheet");
        });

        return view;
    }
}

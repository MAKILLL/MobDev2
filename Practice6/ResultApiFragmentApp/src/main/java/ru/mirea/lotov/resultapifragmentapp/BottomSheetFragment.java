package ru.mirea.lotov.resultapifragmentapp;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class BottomSheetFragment extends BottomSheetDialogFragment {
    private static final String TAG = "BottomSheetFragment";
    private TextView textViewData;
    private String receivedText = "";

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Слушаем результат от родительского фрагмента по общему ключу requestKey
        getParentFragmentManager().setFragmentResultListener("requestKey", this, (requestKey, bundle) -> {
            receivedText = bundle.getString("key", "");
            Log.d(TAG, "Get text: " + receivedText);
            if (textViewData != null) {
                textViewData.setText(receivedText.isEmpty() ? "(пустая строка)" : receivedText);
            }
        });
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bottom_sheet, container, false);
        textViewData = view.findViewById(R.id.textViewBottomSheetData);
        if (!receivedText.isEmpty()) {
            textViewData.setText(receivedText);
        }
        return view;
    }
}

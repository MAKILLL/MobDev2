package ru.mirea.lotov.scrollviewapp;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.math.BigInteger;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout wrapper = findViewById(R.id.wrapper);

        // Используем BigInteger, т.к. 2^99 не помещается в long
        BigInteger value = BigInteger.ONE;
        BigInteger ratio = BigInteger.valueOf(2);

        for (int i = 1; i <= 100; i++) {
            View itemView = getLayoutInflater().inflate(R.layout.item, wrapper, false);
            TextView textView = itemView.findViewById(R.id.textView);
            textView.setText("Элемент " + i + ": " + value.toString());
            wrapper.addView(itemView);
            value = value.multiply(ratio);
        }
    }
}

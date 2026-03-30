package ru.egorenkova.a4112;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private GameViewModel viewModel;
    private EditText etInput;
    private TextView tvStatus;
    private Button btnCheck;
    private Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация элементов интерфейса
        etInput = findViewById(R.id.etInput);
        tvStatus = findViewById(R.id.tvStatus);
        btnCheck = findViewById(R.id.btnCheck);
        btnReset = findViewById(R.id.btnReset);

        // Создание ViewModel
        viewModel = new ViewModelProvider(this).get(GameViewModel.class);

        // Наблюдение за статусом игры
        viewModel.getStatusText().observe(this, status -> {
            tvStatus.setText(status);
        });

        // Наблюдение за окончанием игры
        viewModel.isGameOver().observe(this, isOver -> {
            if (isOver != null && isOver) {
                btnCheck.setVisibility(View.GONE);
                etInput.setVisibility(View.GONE);
                btnReset.setVisibility(View.VISIBLE);
                hideKeyboard();
            }
        });

        // Наблюдение за победой/поражением для цвета текста
        viewModel.isGameWon().observe(this, isWon -> {
            if (isWon != null) {
                if (isWon) {
                    tvStatus.setTextColor(getColor(android.R.color.holo_green_dark));
                } else if (viewModel.isGameOver().getValue() != null &&
                        viewModel.isGameOver().getValue()) {
                    tvStatus.setTextColor(getColor(android.R.color.holo_red_dark));
                }
            }
        });

        // Обработчик кнопки "Проверить"
        btnCheck.setOnClickListener(v -> {
            String inputText = etInput.getText().toString();
            if (inputText.isEmpty()) {
                Toast.makeText(this, "Введите число!", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int number = Integer.parseInt(inputText);
                viewModel.checkNumber(number);
                etInput.setText("");
                hideKeyboard(); // Скрываем клавиатуру
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Введите корректное число", Toast.LENGTH_SHORT).show();
            }
        });

        // Обработчик кнопки "Играть снова"
        btnReset.setOnClickListener(v -> {
            viewModel.resetGame();
            btnCheck.setVisibility(View.VISIBLE);
            etInput.setVisibility(View.VISIBLE);
            btnReset.setVisibility(View.GONE);
            tvStatus.setTextColor(getColor(android.R.color.darker_gray));
            etInput.setText("");
            etInput.requestFocus();
        });
    }

    // Метод для скрытия клавиатуры
    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}
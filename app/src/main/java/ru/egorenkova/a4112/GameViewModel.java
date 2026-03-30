package ru.egorenkova.a4112;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class GameViewModel extends ViewModel {
    // Параметры из варианта
    private final int LOWER = 12;
    private final int UPPER = 92;
    private final int TARGET = 74;
    private final int MAX_ATTEMPTS = 5;

    // Состояние игры - ИНИЦИАЛИЗИРУЕМ СРАЗУ!
    private MutableLiveData<Integer> attemptsLeft = new MutableLiveData<>();
    private MutableLiveData<String> statusText = new MutableLiveData<>();
    private MutableLiveData<Boolean> isGameOver = new MutableLiveData<>();
    private MutableLiveData<Boolean> isGameWon = new MutableLiveData<>();

    public LiveData<Integer> getAttemptsLeft() {
        return attemptsLeft;
    }

    public LiveData<String> getStatusText() {
        return statusText;
    }

    public LiveData<Boolean> isGameOver() {
        return isGameOver;
    }

    public LiveData<Boolean> isGameWon() {
        return isGameWon;
    }

    public void resetGame() {
        attemptsLeft.setValue(MAX_ATTEMPTS);
        statusText.setValue("Введите число от " + LOWER + " до " + UPPER);
        isGameOver.setValue(false);
        isGameWon.setValue(false);
    }

    public void checkNumber(int input) {
        if (isGameOver.getValue() != null && isGameOver.getValue()) {
            return;
        }

        int currentAttempts = attemptsLeft.getValue() != null ? attemptsLeft.getValue() : MAX_ATTEMPTS;

        if (input < LOWER || input > UPPER) {
            statusText.setValue("Число вне диапазона " + LOWER + "-" + UPPER);
            return;
        }

        if (input == TARGET) {
            statusText.setValue("Победа! Загаданное число: " + TARGET);
            isGameOver.setValue(true);
            isGameWon.setValue(true);
        } else {
            currentAttempts--;
            attemptsLeft.setValue(currentAttempts);
            if (currentAttempts <= 0) {
                statusText.setValue("Проигрыш! Было загадано: " + TARGET);
                isGameOver.setValue(true);
                isGameWon.setValue(false);
            } else {
                if (input < TARGET) {
                    statusText.setValue("Мало! Осталось попыток: " + currentAttempts);
                } else {
                    statusText.setValue("Много! Осталось попыток: " + currentAttempts);
                }
            }
        }
    }
}
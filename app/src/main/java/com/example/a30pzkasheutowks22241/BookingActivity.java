package com.example.a30pzkasheutowks22241;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class BookingActivity extends AppCompatActivity {

    private TextView timerText;
    private Button cancelButton;
    private CountDownTimer countDownTimer;
    private long timeLeftInMillis = 900000; // 15 минут = 900000 мс

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        timerText = findViewById(R.id.timerText);
        cancelButton = findViewById(R.id.cancelButton);

        // Запуск таймера
        startTimer();

        cancelButton.setOnClickListener(v -> {
            if (countDownTimer != null) countDownTimer.cancel();
            // Возврат на главный экран
            finish();
        });
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateTimer();
            }

            @Override
            public void onFinish() {
                // Таймер завершился → запускаем секундомер поездки
                Intent intent = new Intent(BookingActivity.this, DrivingActivity.class);
                startActivity(intent);
                finish();
            }
        }.start();
    }

    private void updateTimer() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;
        timerText.setText(String.format("%02d:%02d", minutes, seconds));
    }
}
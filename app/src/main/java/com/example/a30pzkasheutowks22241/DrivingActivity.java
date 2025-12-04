package com.example.a30pzkasheutowks22241;

import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class DrivingActivity extends AppCompatActivity {

    private TextView stopwatchText;
    private Button stopButton;
    private long startTime = 0;
    private Handler timerHandler = new Handler();
    private Runnable timerRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driving);

        stopwatchText = findViewById(R.id.stopwatchText);
        stopButton = findViewById(R.id.stopButton);

        startTime = SystemClock.elapsedRealtime();
        timerRunnable = new Runnable() {
            @Override
            public void run() {
                long millis = SystemClock.elapsedRealtime() - startTime;
                int seconds = (int) (millis / 1000);
                int minutes = seconds / 60;
                seconds = seconds % 60;
                stopwatchText.setText(String.format("%02d:%02d", minutes, seconds));
                timerHandler.postDelayed(this, 500);
            }
        };
        timerHandler.postDelayed(timerRunnable, 0);

        stopButton.setOnClickListener(v -> {
            timerHandler.removeCallbacks(timerRunnable);
            showAlert();
        });
    }

    private void showAlert() {
        new AlertDialog.Builder(this)
                .setTitle("Поездка завершена")
                .setMessage("Спасибо за поездку!")
                .setPositiveButton("OK", (dialog, which) -> finish())
                .show();
    }
}
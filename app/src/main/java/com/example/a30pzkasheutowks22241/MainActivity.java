package com.example.a30pzkasheutowks22241;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView car1, car2, car3;
    private LinearLayout bottomMenu;
    private TextView selectedCarText;
    private Button bookButton;
    private int selectedCar = 0; // 0 - не выбрано, 1,2,3 - номер авто

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        car1 = findViewById(R.id.car1);
        car2 = findViewById(R.id.car2);
        car3 = findViewById(R.id.car3);
        bottomMenu = findViewById(R.id.bottomMenu);
        selectedCarText = findViewById(R.id.selectedCarText);
        bookButton = findViewById(R.id.bookButton);

        // Обработчики нажатий на машины
        car1.setOnClickListener(v -> selectCar(1));
        car2.setOnClickListener(v -> selectCar(2));
        car3.setOnClickListener(v -> selectCar(3));

        bookButton.setOnClickListener(v -> {
            if (selectedCar != 0) {
                Intent intent = new Intent(MainActivity.this, BookingActivity.class);
                intent.putExtra("SELECTED_CAR", selectedCar);
                startActivity(intent);
            }
        });
    }

    private void selectCar(int carNumber) {
        selectedCar = carNumber;

        // Сброс цвета у всех
        car1.setColorFilter(null);
        car2.setColorFilter(null);
        car3.setColorFilter(null);

        // Подсветка выбранной
        switch (carNumber) {
            case 1:
                car1.setColorFilter(Color.argb(150, 0, 255, 0)); // Зелёный
                break;
            case 2:
                car2.setColorFilter(Color.argb(150, 0, 255, 0));
                break;
            case 3:
                car3.setColorFilter(Color.argb(150, 0, 255, 0));
                break;
        }

        // Показываем нижнее меню
        bottomMenu.setVisibility(View.VISIBLE);
        selectedCarText.setText("Выбрана машина: " + carNumber);
    }
}
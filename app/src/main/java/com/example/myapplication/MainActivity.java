package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvTitle, tvBody, tvChip1, tvChip2, tvChip3;
    private ImageView btnSettings;
    private View main;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        main = findViewById(R.id.main);
        tvTitle = findViewById(R.id.tvArticleTitle);
        tvBody = findViewById(R.id.tvArticleBody);
        tvChip1 = findViewById(R.id.tvChip1);
        tvChip2 = findViewById(R.id.tvChip2);
        tvChip3 = findViewById(R.id.tvChip3);
        btnSettings = findViewById(R.id.btnSettings);

        applySettings();

        btnSettings.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, settings_activity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        applySettings();
    }

    private void applySettings() {
        SharedPreferences prefs = getSharedPreferences("Settings", MODE_PRIVATE);
        String lang = prefs.getString("language", "en");
        String size = prefs.getString("text_size", "medium");

        boolean isArabic = "ar".equals(lang);
        main.setLayoutDirection(isArabic ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);

        tvTitle.setText(isArabic ? "النظام الشمسي" : "The Solar System");
        tvBody.setText(isArabic
                ? "يتكون نظامنا الشمسي من نجمنا المركزي الشمس، وكل ما يرتبط به بقوة الجاذبية. تدور ثمانية كواكب حول شمسنا، ترافقها الأقمار والمذنبات وملايين الكويكبات. لكل عالم طابعه الخاص، من السهول الصخرية الحارقة إلى عمالقة الغاز الدوامية."
                : "Our solar system consists of the Sun and everything bound to it by gravity. Eight planets travel around our central star, accompanied by moons, comets, and countless asteroids. Each world has its own unique landscape, from scorching rocky plains to swirling gas giants.");
        tvChip1.setText(isArabic ? "٨ كواكب" : "8 planets");
        tvChip2.setText(isArabic ? "٤٫٦ مليار سنة" : "4.6B yrs");
        tvChip3.setText(isArabic ? "نجم واحد" : "1 star");

        float titleSize = 26f, bodySize = 18f, chipSize = 14f;
        if ("small".equals(size)) {
            titleSize = 22f;
            bodySize = 14f;
            chipSize = 12f;
        } else if ("large".equals(size)) {
            titleSize = 32f;
            bodySize = 24f;
            chipSize = 18f;
        }

        tvTitle.setTextSize(titleSize);
        tvBody.setTextSize(bodySize);
        tvChip1.setTextSize(chipSize);
        tvChip2.setTextSize(chipSize);
        tvChip3.setTextSize(chipSize);
    }
}
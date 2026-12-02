package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class settings_activity extends AppCompatActivity {

    RadioGroup rg_language, rg_size;
    RadioButton rb_english, rb_arabic, rb_small, rb_medium, rb_large;
    TextView tv_title, tv_subtitle, tv_language_label, tv_size_label, tv_preview_label, tv_preview;
    ImageView btn_back;
    View main;
    SharedPreferences sharedPreferences;
    String language, text_size;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        main = findViewById(R.id.main);
        rg_language = findViewById(R.id.rgLanguage);
        rg_size = findViewById(R.id.rgSize);
        rb_english = findViewById(R.id.rbEnglish);
        rb_arabic = findViewById(R.id.rbArabic);
        rb_small = findViewById(R.id.rbSmall);
        rb_medium = findViewById(R.id.rbMedium);
        rb_large = findViewById(R.id.rbLarge);
        tv_title = findViewById(R.id.tvTitle);
        tv_subtitle = findViewById(R.id.tvSubtitle);
        tv_language_label = findViewById(R.id.tvLanguageLabel);
        tv_size_label = findViewById(R.id.tvSizeLabel);
        tv_preview_label = findViewById(R.id.tvPreviewLabel);
        tv_preview = findViewById(R.id.tvPreview);
        btn_back = findViewById(R.id.btnBack);

        sharedPreferences = getSharedPreferences("Settings", MODE_PRIVATE);
        language = sharedPreferences.getString("language", "en");
        text_size = sharedPreferences.getString("text_size", "medium");


        if (language.equals("ar")) {
            main.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
            tv_title.setText("الإعدادات");
            tv_subtitle.setText("اجعله يناسبك");
            tv_language_label.setText("اللغة");
            rb_english.setText("الإنجليزية");
            rb_arabic.setText("العربية");
            tv_size_label.setText("حجم النص");
            rb_small.setText("صغير");
            rb_medium.setText("متوسط");
            rb_large.setText("كبير");
            tv_preview_label.setText("معاينة");
            tv_preview.setText("الكون شاسع ومليء بالروائع والأسرار.");
            rg_language.check(R.id.rbArabic);
        } else {
            main.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
            tv_title.setText("Settings");
            tv_subtitle.setText("Make it yours");
            tv_language_label.setText("Language");
            rb_english.setText("English");
            rb_arabic.setText("Arabic");
            tv_size_label.setText("Text size");
            rb_small.setText("Small");
            rb_medium.setText("Medium");
            rb_large.setText("Large");
            tv_preview_label.setText("Preview");
            tv_preview.setText("The universe is vast and full of wonders.");
            rg_language.check(R.id.rbEnglish);
        }


        if (text_size.equals("small")) {
            tv_preview.setTextSize(14);
            rg_size.check(R.id.rbSmall);
        } else if (text_size.equals("large")) {
            tv_preview.setTextSize(24);
            rg_size.check(R.id.rbLarge);
        } else {
            tv_preview.setTextSize(18);
            rg_size.check(R.id.rbMedium);
        }


        rg_language.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rbArabic) {
                    language = "ar";
                } else {
                    language = "en";
                }
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("language", language);
                editor.apply();
                Toast.makeText(settings_activity.this, "OK", Toast.LENGTH_SHORT).show();
                recreate();
            }
        });


        rg_size.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rbSmall) {
                    text_size = "small";
                } else if (checkedId == R.id.rbLarge) {
                    text_size = "large";
                } else {
                    text_size = "medium";
                }
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("text_size", text_size);
                editor.apply();
                Toast.makeText(settings_activity.this, "OK", Toast.LENGTH_SHORT).show();
                recreate();
            }
        });


        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(settings_activity.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });
    }
}
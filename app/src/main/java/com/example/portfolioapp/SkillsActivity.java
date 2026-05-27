package com.example.portfolioapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class SkillsActivity extends AppCompatActivity {

    Button homeBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_skills);

        homeBtn = findViewById(R.id.homeBtn);

        homeBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            SkillsActivity.this,
                            ProfileActivity.class);

            startActivity(intent);

        });
    }
}
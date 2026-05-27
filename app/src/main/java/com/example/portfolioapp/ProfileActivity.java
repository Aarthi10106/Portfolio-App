package com.example.portfolioapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    Button projectsBtn, skillsBtn, aboutBtn, contactBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        projectsBtn = findViewById(R.id.projectsBtn);
        skillsBtn = findViewById(R.id.skillsBtn);
        aboutBtn = findViewById(R.id.aboutBtn);
        contactBtn = findViewById(R.id.contactBtn);

        projectsBtn.setOnClickListener(v -> {
            Intent intent =
                    new Intent(
                            ProfileActivity.this,
                            ProjectsActivity.class);
            startActivity(intent);
        });

        skillsBtn.setOnClickListener(v -> {
            Intent intent =
                    new Intent(
                            ProfileActivity.this,
                            SkillsActivity.class);
            startActivity(intent);
        });

        aboutBtn.setOnClickListener(v -> {
            Intent intent =
                    new Intent(
                            ProfileActivity.this,
                            AboutActivity.class);
            startActivity(intent);
        });

        contactBtn.setOnClickListener(v -> {
            Intent intent =
                    new Intent(
                            ProfileActivity.this,
                            ContactActivity.class);
            startActivity(intent);
        });

    }
}
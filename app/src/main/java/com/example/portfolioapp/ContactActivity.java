package com.example.portfolioapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ContactActivity extends AppCompatActivity {

    Button homeBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        homeBtn=findViewById(R.id.homeBtn);

        homeBtn.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ContactActivity.this,
                            ProfileActivity.class);

            startActivity(intent);

        });
    }
}
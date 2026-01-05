package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

    public class QuizActivity extends AppCompatActivity {

        int score = 0;
        RadioGroup radioGroup;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_quiz);

            radioGroup = findViewById(R.id.radioGroup);
            Button btnSubmit = findViewById(R.id.btnSubmit);

            if (savedInstanceState != null) {
                score = savedInstanceState.getInt("score");
            }

            btnSubmit.setOnClickListener(v -> {
                int selected = radioGroup.getCheckedRadioButtonId();
                if (selected == R.id.opt2) {
                    score++;
                }
                Toast.makeText(this, "Score: " + score, Toast.LENGTH_SHORT).show();
            });
        }

        @Override
        protected void onSaveInstanceState(Bundle outState) {
            outState.putInt("score", score);
            super.onSaveInstanceState(outState);
        }
    }



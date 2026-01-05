package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class Registeractivity extends BaseActivity {

    EditText etRegName, etRegEmail, etRegUsername, etRegPassword;
    Button btnRegister, btnClear; // Added btnClear
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registeractivity);

        prefs = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);

        etRegName = findViewById(R.id.etRegName);
        etRegEmail = findViewById(R.id.etRegEmail);
        etRegUsername = findViewById(R.id.etRegUsername);
        etRegPassword = findViewById(R.id.etRegPassword);
        btnRegister = findViewById(R.id.btnRegister);

        // Optional: add a Clear button in your layout with id btnClear
        btnClear = findViewById(R.id.btnClear);
        btnClear.setOnClickListener(v -> {
            etRegName.setText("");
            etRegEmail.setText("");
            etRegUsername.setText("");
            etRegPassword.setText("");
            Toast.makeText(Registeractivity.this, "Fields are cleared!", Toast.LENGTH_SHORT).show();
        });

        btnRegister.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        String name = etRegName.getText().toString().trim();
        String email = etRegEmail.getText().toString().trim();
        String username = etRegUsername.getText().toString().trim();
        String password = etRegPassword.getText().toString();

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password) || TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please fill username, email and password", Toast.LENGTH_SHORT).show();
            return;
        }

        // Save user credentials to SharedPreferences (keyed by username)
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("user_" + username, password);
        editor.putString("email_" + username, email);
        editor.putString("name_" + username, name);
        editor.apply();

        Toast.makeText(this, "Registration successful. Please login.", Toast.LENGTH_SHORT).show();
        finish(); // return to LoginActivity
    }
}


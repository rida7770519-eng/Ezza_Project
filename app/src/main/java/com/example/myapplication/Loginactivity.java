package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Loginactivity extends BaseActivity {

    EditText etUsername, etPassword;
    Button btnLogin;
    TextView tvRegister, tvForgot;
    SharedPreferences prefs;

    // Hard-coded fallback credentials (for demo)
    final String FALLBACK_USER = "admin";
    final String FALLBACK_PASS = "1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginactivity);

        prefs = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);
        tvForgot = findViewById(R.id.tvForgot);

        btnLogin.setOnClickListener(v -> attemptLogin());

        tvRegister.setOnClickListener(v ->
                startActivity(new Intent(Loginactivity.this, Registeractivity.class)));

        tvForgot.setOnClickListener(v ->
                startActivity(new Intent(Loginactivity.this, ForgetPasswordactivity.class)));
    }

    private void attemptLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Enter username and password", Toast.LENGTH_SHORT).show();
            return;
        }

        // Check if user is registered locally
        String storedPass = prefs.getString("user_" + username, null);

        if (storedPass != null && storedPass.equals(password)) {
            onLoginSuccess(username);
            return;
        }

        // Fallback to hard-coded admin credentials
        if (username.equals(FALLBACK_USER) && password.equals(FALLBACK_PASS)) {
            onLoginSuccess(username);
            return;
        }

        Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
    }

    private void onLoginSuccess(String username) {
        Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(Loginactivity.this, Homeactivity.class);
        intent.putExtra("username", username);
        startActivity(intent);
        finish();
    }
}
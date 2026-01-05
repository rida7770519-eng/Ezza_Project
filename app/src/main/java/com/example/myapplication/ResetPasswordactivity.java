package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordactivity extends BaseActivity{
    EditText etResetUsername, etNewPassword, etConfirmPassword;
    Button btnResetPassword;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_passwordactivity);

        prefs = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);

        etResetUsername = findViewById(R.id.etResetUsername);
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnResetPassword = findViewById(R.id.btnResetPassword);

        // If launched from ForgotPassword, pre-fill username
        String usernameFromIntent = getIntent().getStringExtra("username");
        if (usernameFromIntent != null) {
            etResetUsername.setText(usernameFromIntent);
            etResetUsername.setEnabled(false); // optional lock so user doesn't change
        }

        btnResetPassword.setOnClickListener(v -> resetPassword());
    }

    private void resetPassword() {
        String username = etResetUsername.getText().toString().trim();
        String newPass = etNewPassword.getText().toString();
        String confirm = etConfirmPassword.getText().toString();

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(newPass) || TextUtils.isEmpty(confirm)) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!newPass.equals(confirm)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!prefs.contains("user_" + username)) {
            Toast.makeText(this, "No such registered username", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("user_" + username, newPass);
        editor.apply();

        Toast.makeText(this, "Password reset successful. Please login.", Toast.LENGTH_SHORT).show();
        finish(); // back to LoginActivity
    }
}

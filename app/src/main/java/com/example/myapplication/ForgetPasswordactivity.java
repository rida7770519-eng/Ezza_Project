package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class ForgetPasswordactivity extends BaseActivity{
    EditText etForgotUsernameOrEmail;
    Button btnSendReset;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_passwordactivity);

        prefs = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        etForgotUsernameOrEmail = findViewById(R.id.etForgotUsernameOrEmail);
        btnSendReset = findViewById(R.id.btnSendReset);

        btnSendReset.setOnClickListener(v -> attemptSendReset());
    }

    private void attemptSendReset() {
        String input = etForgotUsernameOrEmail.getText().toString().trim();
        if (TextUtils.isEmpty(input)) {
            Toast.makeText(this, "Enter registered username or email", Toast.LENGTH_SHORT).show();
            return;
        }

        // Try to find username from email or username
        String foundUsername = null;
        // Check if given input matches username stored
        if (prefs.contains("user_" + input)) {
            foundUsername = input;
        } else {
            // Search over saved usernames by scanning keys (simple approach)
            // In SharedPreferences we stored email_<username> keys; we must find username whose email matches
            for (String key : prefs.getAll().keySet()) {
                if (key.startsWith("email_")) {
                    String username = key.substring("email_".length());
                    String email = prefs.getString(key, "");
                    if (email.equalsIgnoreCase(input)) {
                        foundUsername = username;
                        break;
                    }
                }
            }
        }

        if (foundUsername == null) {
            Toast.makeText(this, "No registered user found with that username/email", Toast.LENGTH_SHORT).show();
            return;
        }

        // For demo: directly navigate to ResetPasswordActivity with username
        Intent i = new Intent(ForgetPasswordactivity.this, ResetPasswordactivity.class);
        i.putExtra("username", foundUsername);
        startActivity(i);
        finish();
    }
}
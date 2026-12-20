package com.example.myfirstapp;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextInputEditText email = findViewById(R.id.email);

        TextInputEditText password = findViewById(R.id.password);

        TextInputLayout emailLayout =
                findViewById(R.id.emailLayout);

        MaterialButton loginButton =
                findViewById(R.id.loginButton);

        loginButton.setOnClickListener(v -> {

            String emailText = email.getText().toString().trim();
            String passwordText = password.getText().toString();

            if (!Patterns.EMAIL_ADDRESS.matcher(emailText).matches()) {

                emailLayout.setError("Enter a valid email");

            } else {

                emailLayout.setError(null);

                if (passwordText.trim().isEmpty()) {

                    password.setError("Enter password");

                } else {

                    Toast.makeText(MainActivity.this,
                            "Form submitted successfully",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
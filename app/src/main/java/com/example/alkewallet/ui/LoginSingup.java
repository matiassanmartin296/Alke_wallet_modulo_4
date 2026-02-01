package com.example.alkewallet.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.alkewallet.R;

public class LoginSingup extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_singup);

        Button btnLogin = findViewById(R.id.btn_go_login);
        Button btnSignup = findViewById(R.id.btn_go_signup);

        // Ir a Login
        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(LoginSingup.this, LoginActivity.class);
            startActivity(new Intent(this, LoginActivity.class));
        });

        // Ir a Signup
        btnSignup.setOnClickListener(v -> {
            Intent intent = new Intent(LoginSingup.this, LoginActivity.class);
            startActivity(new Intent(this, RegisterActivity.class));
        });
    }
}
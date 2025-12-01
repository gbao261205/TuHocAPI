package com.vibecoding.apiuser;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {

    TextView tvLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register);

        tvLogin = findViewById(R.id.TvLogin);
        tvLogin.setOnClickListener(view -> {
           Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
           startActivity(intent);
           finish();
        });
    }
}
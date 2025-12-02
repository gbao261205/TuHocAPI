package com.vibecoding.apiuser;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import Service.APIService;
import Service.RegisterRequest;
import Service.RegisterResponse;
import Service.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;

public class RegisterActivity extends AppCompatActivity {

    private static String TAG = "RegisterActivity";

    TextView tvLogin, tvNotice;
    EditText edtUsername;
    EditText edtPassword;
    EditText edtFullName;
    EditText edtPhoneNumber;
    EditText edtEmail;
    Button btnRegister;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register);

        //Ánh xạ
        tvLogin = findViewById(R.id.TvLogin);
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        edtFullName = findViewById(R.id.edtFullName);
        edtPhoneNumber = findViewById(R.id.edtPhoneNumber);
        edtEmail = findViewById(R.id.edtEmail);
        btnRegister = findViewById(R.id.btnRegister);
        tvNotice = findViewById(R.id.tvNotice);

        tvLogin.setOnClickListener(view -> {
           Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
           startActivity(intent);
           finish();
        });

        btnRegister.setOnClickListener(view -> {
            String inputUsername = edtUsername.getText().toString().trim();
            String inputPassword = edtPassword.getText().toString().trim();
            String inputFullName = edtFullName.getText().toString().trim();
            String inputPhoneNumber = edtPhoneNumber.getText().toString().trim();
            String inputEmail = edtEmail.getText().toString().trim();

            if (inputUsername.isEmpty() || inputPassword.isEmpty() || inputFullName.isEmpty() || inputPhoneNumber.isEmpty() || inputEmail.isEmpty()) {
                tvNotice.setText("Vui lòng nhập đầy đủ thông tin đăng ký.");
                tvNotice.setVisibility(TextView.VISIBLE);
                return;
            }

            attemptRegister(inputUsername, inputPassword, inputFullName, inputPhoneNumber, inputEmail);
        });

    }

    private void attemptRegister(String username, String password, String fullName, String phoneNumber, String email) {
        RegisterRequest registerRequest = new RegisterRequest(username, password, fullName, phoneNumber, email);

        APIService apiService = RetrofitClient.getClient().create(APIService.class);
        Call<RegisterResponse> call = apiService.registerUser(registerRequest);

        call.enqueue(new Callback<RegisterResponse>() {
            @Override
            public void onResponse(Call<RegisterResponse> call, retrofit2.Response<RegisterResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    RegisterResponse registerResponse = response.body();

                    if (registerResponse.getSuccess()) {
                        Log.d(TAG, "Đăng ký thành công");

                        Intent intent = new Intent(RegisterActivity.this, OtpActivity.class);
                        intent.putExtra("email", email);
                        startActivity(intent);
                    }
                } else {
                    // Xử lý lỗi khi đăng ký thất bại
                    Log.e(TAG, "Đăng ký thất bại, Mã trạng thái: " + response.code());
                    tvNotice.setText("Đăng ký thất bại");
                    tvNotice.setVisibility(TextView.VISIBLE);
                    edtPassword.setText("");
                }
            }

            @Override
            public void onFailure(Call<RegisterResponse> call, Throwable t) {
                Log.e(TAG, "Lỗi kết nối mạng: " + t.getMessage());
                tvNotice.setText("Lỗi kết nối mạng");
                tvNotice.setVisibility(TextView.VISIBLE);
            }
        });
    }
}
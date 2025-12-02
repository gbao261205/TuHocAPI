package com.vibecoding.apiuser;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import Service.APIService;
import Service.LoginRequest;
import Service.LoginResponse;
import Service.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private static final String TAG = "LoginActivity";

    TextView tvRegister;
    TextView tvNotice;
    Button btnLogin;
    EditText edtUsername;
    EditText edtPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        //Ánh xạ
        tvRegister = findViewById(R.id.TvRegister);
        tvNotice = findViewById(R.id.tvNotice);
        btnLogin = findViewById(R.id.btnLogin);
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);

        tvRegister.setOnClickListener(view -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        btnLogin.setOnClickListener(view -> {

            String inputUsername = edtUsername.getText().toString().trim();
            String inputPassword = edtPassword.getText().toString().trim();

            if (inputUsername.isEmpty() || inputPassword.isEmpty()) {
                tvNotice.setText("Vui lòng nhập đầy đủ Tên đăng nhập và Mật khẩu.");
                tvNotice.setVisibility(TextView.VISIBLE);
                return; // Dừng lại, không gọi API
            }

            attemptLogin(inputUsername, inputPassword);
        });


    }

    private void attemptLogin(String inputUsername, String inputPassword) {
        // Thực hiện kiểm tra đăng nhập ở đây
        LoginRequest loginRequest = new LoginRequest(inputUsername, inputPassword);

        APIService apiService = RetrofitClient.getClient().create(APIService.class);
        Call<LoginResponse> call = apiService.loginUser(loginRequest);

        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null){
                    LoginResponse loginResponse = response.body();
                    String accessToken = loginResponse.getAccessToken();

                    Log.d(TAG, "Đăng nhập thành công, Access Token: " + accessToken);

                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                } else if (response.code() == 401) {
                    Log.e(TAG, "Đăng nhập thất bại, Tên đăng nhập hoặc mật khẩu không chính xác");
                    tvNotice.setText("Tên đăng nhập hoặc mật khẩu không chính xác");
                    tvNotice.setVisibility(TextView.VISIBLE);
                } else {
                    Log.e(TAG, "Đăng nhập thất bại, Mã trạng thái: " + response.code());
                    tvNotice.setText("Đăng nhập thất bại");
                    tvNotice.setVisibility(TextView.VISIBLE);
                    edtPassword.setText("");
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Log.e(TAG, "Lỗi kết nối mạng: " + t.getMessage());
                tvNotice.setText("Lỗi kết nối mạng");
                tvNotice.setVisibility(TextView.VISIBLE);
            }
        });

    }

}

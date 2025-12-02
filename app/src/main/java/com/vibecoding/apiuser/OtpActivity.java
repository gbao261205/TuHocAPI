package com.vibecoding.apiuser;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import Service.APIService;
import Service.RetrofitClient;
import Service.VerifyOtpRequest;
import Service.VerifyOtpResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class OtpActivity extends AppCompatActivity {

    private static final String TAG = "OtpActivity";

    EditText edtOtp;
    Button btnSendOTP;
    TextView tvNotice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);

        //Ánh xạ
        edtOtp = findViewById(R.id.edtOtp);
        btnSendOTP = findViewById(R.id.btnSendOTP);
        tvNotice = findViewById(R.id.tvNotice);

        btnSendOTP.setOnClickListener(view -> {
            String inputOtp = edtOtp.getText().toString().trim();
            String email = getIntent().getStringExtra("email");

            if (inputOtp.isEmpty()) {
                tvNotice.setText("Vui lòng nhập mã OTP.");
                tvNotice.setVisibility(TextView.VISIBLE);
                return;
            }

            attemptSendOTP(email, inputOtp);
        });

    }

    private void attemptSendOTP(String email, String inputOtp) {
        VerifyOtpRequest verifyOtpRequest = new VerifyOtpRequest(email, inputOtp);

        APIService apiService = RetrofitClient.getClient().create(APIService.class);
        Call<VerifyOtpResponse> call = apiService.verifyOtp(verifyOtpRequest);
        call.enqueue(new Callback<VerifyOtpResponse>() {
            @Override
            public void onResponse(Call<VerifyOtpResponse> call, Response<VerifyOtpResponse> response) {
                if (response.isSuccessful() && response.body() != null){
                    VerifyOtpResponse verifyOtpResponse = response.body();

                    if (verifyOtpResponse.getSuccess()){
                        Log.d(TAG, "Xác thực OTP thành công");

                        Intent intent = new Intent(OtpActivity.this, LoginActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Log.d(TAG, "Xác thực OTP thất bại");
                        tvNotice.setText("Xác thực OTP thất bại");
                        tvNotice.setVisibility(TextView.VISIBLE);
                        edtOtp.setText("");
                    }
                }
            }

            @Override
            public void onFailure(Call<VerifyOtpResponse> call, Throwable t) {
                Log.e(TAG, "Lỗi kết nối mạng: " + t.getMessage());
                tvNotice.setText("Lỗi kết nối mạng");
                tvNotice.setVisibility(TextView.VISIBLE);
            }
        });
    }
}

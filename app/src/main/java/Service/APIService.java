package Service;

import java.util.List;

import Model.User;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface APIService {
    @GET("users/1")
    Call<List<User>> getUsersById();

    @GET("users/{id}")
    Call<User> getUserDynamic(@Path("id") int UserId);

    @GET("users")
    Call<List<User>> getAllUser();

    @POST("api/login")
    Call<LoginResponse> loginUser(@Body LoginRequest requestBody);

    @POST("api/otp/send")
    Call<RegisterResponse> registerUser(@Body RegisterRequest requestBody);

    @POST("api/otp/verify")
    Call<VerifyOtpResponse> verifyOtp(@Body VerifyOtpRequest requestBody);
}

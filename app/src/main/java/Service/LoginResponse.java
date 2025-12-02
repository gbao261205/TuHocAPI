package Service;

public class LoginResponse {
    private String accessToken;
    private String userId;
    private String message; // Có thể là "Đăng nhập thành công"

    // Getter và Setter (Bắt buộc)
    public String getAccessToken() {
        return accessToken;
    }

    public String getUserId() {
        return userId;
    }

    public String getMessage() {
        return message;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

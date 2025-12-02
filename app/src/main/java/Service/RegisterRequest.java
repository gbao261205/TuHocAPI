package Service;

public class RegisterRequest {
    // username, password, full_name, phone, email
    private String username;
    private String password;
    private String full_name;
    private String phone;
    private String email;

    public RegisterRequest(String username, String password, String full_name, String phone, String email) {
        this.username = username;
        this.password = password;
        this.full_name = full_name;
        this.phone = phone;
        this.email = email;
    }
}

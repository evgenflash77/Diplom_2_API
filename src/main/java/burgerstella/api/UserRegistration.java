package burgerstella.api;

public class UserRegistration {
    private final String email;
    private final String password;

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public UserRegistration(String email, String password) {
        this.email = email;
        this.password = password;
    }
    public String toJson() {
        return String.format("{\"email\": \"%s\", \"password\": \"%s\"}", email, password);
    }


}

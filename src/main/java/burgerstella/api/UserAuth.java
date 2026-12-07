package burgerstella.api;

public class UserAuth {
    private final String email;
    private final String password;
    private final String name;

    public UserAuth(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public String getEmail(){
        return email; }
    public String getPassword() {
        return password; }
    public String getName() {
        return name; }

    public String toJsonString() {
        return String.format(
                "{\"email\": \"%s\", \"password\": \"%s\", \"name\": \"%s\"}",
                email, password, name
        );

    }
}
package burgerstella.api;
import java.util.UUID;

public class UserData {
    public static final String BASE_URL = "https://stellarburgers.education-services.ru";

    // Статический пользователь (оставлен для других тестов, где нужна стабильность)
    public static final UserAuth REGISTERED_USER = new UserAuth(
            "deathstarstarbbhu@gmail.com",
            "obivankenobihu",
            "LukLeymabbhu"
    );

    public static String accessToken;
    public static String refreshToken;

    public static void setTokens(String accessToken, String refreshToken) {
        UserData.accessToken = accessToken;
        UserData.refreshToken = refreshToken;
    }

    public static String getBaseUrl() {
        return BASE_URL;
    }

    public static UserAuth getRegisteredUser() {
        return REGISTERED_USER;
    }

    // НОВЫЙ МЕТОД: генерирует пользователя с уникальным email
    public static UserAuth getUniqueUser() {
        String uniqueEmail = "test_" + UUID.randomUUID().toString() + "@stellarburgers.test";
        String uniqueName = "User_" + uniqueEmail.substring(0, 8);
        return new UserAuth(uniqueEmail, "obivankenobimma", uniqueName);
    }

    public static String getAccessToken() {
        return accessToken;
    }

    public static String getRefreshToken() {
        return refreshToken;
    }

    public static UserRegistration getInvalidEmailCredentials() {
        return new UserRegistration(
                "wrong-login-123@test.com",
                "obivankenobi"
        );
    }

    public static UserRegistration getInvalidPasswordCredentials() {
        return new UserRegistration(
                "deathstarveider@gmail.com",
                "wrongpassword456!"
        );
    }
}
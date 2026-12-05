package murach.data;

import jakarta.servlet.http.Cookie;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import murach.business.User;
import murach.util.CookieUtil;

/** Self-contained verification checks for UserIO and CookieUtil. */
public class UserIOAndCookieSelfTest {
    public static void main(String[] args) throws IOException {
        Path tempFile = Files.createTempFile("email-list-test-", ".txt");
        try {
            // Seed without trailing newline to verify UserIO.add avoids line concatenation.
            Files.writeString(tempFile, "joel@murach.com|Joel|Murach", StandardCharsets.UTF_8);

            User newUser = new User("Hoàng", "Long", "long@example.com");
            assert UserIO.add(newUser, tempFile);

            List<User> users = UserIO.getUsers(tempFile);
            assert users.size() == 2;
            assert "joel@murach.com".equals(users.get(0).getEmail());
            assert "long@example.com".equals(users.get(1).getEmail());
            assert "Hoàng".equals(users.get(1).getFirstName());

            User found = UserIO.getUser("LONG@EXAMPLE.COM", tempFile);
            assert found != null && "Long".equals(found.getLastName());
            assert UserIO.getUser("missing@example.com", tempFile) == null;

            Cookie[] cookies = {
                new Cookie("firstNameCookie", "Ho%C3%A0ng+Long"),
                new Cookie("emailCookie", "long%40example.com")
            };
            assert "Hoàng Long".equals(CookieUtil.getCookieValue(cookies, "firstNameCookie"));
            assert "long@example.com".equals(CookieUtil.getCookieValue(cookies, "emailCookie"));
            assert "".equals(CookieUtil.getCookieValue(cookies, "unknown"));
            assert "".equals(CookieUtil.getCookieValue(null, "emailCookie"));
            System.out.println("UserIO and CookieUtil checks passed");
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}

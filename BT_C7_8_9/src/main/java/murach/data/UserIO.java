package murach.data;

import jakarta.servlet.ServletContext;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import murach.business.User;

/** Reads and appends pipe-delimited User records for the email list and download exercises. */
public class UserIO {
    private static final String SEED_RESOURCE = "/WEB-INF/EmailList.txt";
    private static final Path FALLBACK_FILE =
            Path.of(System.getProperty("java.io.tmpdir"), "bt_c7_1_EmailList.txt");

    /**
     * Resolves a writable file path for EmailList.txt, seeding a temp file from the
     * WAR resource if the servlet container runs without an unpacked filesystem path.
     */
    public static Path resolveStoragePath(ServletContext context) throws IOException {
        String realPath = context.getRealPath(SEED_RESOURCE);
        if (realPath != null) {
            Path path = Path.of(realPath);
            if (Files.exists(path)) {
                return path;
            }
        }
        if (!Files.exists(FALLBACK_FILE)) {
            try (InputStream in = context.getResourceAsStream(SEED_RESOURCE)) {
                if (in != null) {
                    Files.copy(in, FALLBACK_FILE);
                } else {
                    Files.createFile(FALLBACK_FILE);
                }
            }
        }
        return FALLBACK_FILE;
    }

    /** Appends a user record, ensuring a leading newline if the existing file does not end with one. */
    public static synchronized boolean add(User user, Path filepath) {
        try {
            if (Files.exists(filepath) && Files.size(filepath) > 0) {
                byte[] existing = Files.readAllBytes(filepath);
                byte last = existing[existing.length - 1];
                if (last != '\n' && last != '\r') {
                    Files.writeString(filepath, System.lineSeparator(), StandardCharsets.UTF_8,
                            StandardOpenOption.APPEND);
                }
            }
            String record = sanitizeField(user.getEmail()) + "|"
                    + sanitizeField(user.getFirstName()) + "|"
                    + sanitizeField(user.getLastName()) + System.lineSeparator();
            Files.writeString(filepath, record, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean add(User user, String filepath) {
        return add(user, Path.of(filepath));
    }

    /** Looks up a user by email (case-insensitive), returning null if not found. */
    public static User getUser(String email, Path filepath) {
        if (email == null || email.isBlank()) {
            return null;
        }
        for (User user : getUsers(filepath)) {
            if (user.getEmail().equalsIgnoreCase(email.trim())) {
                return user;
            }
        }
        return null;
    }

    public static User getUser(String email, String filepath) {
        return getUser(email, Path.of(filepath));
    }

    /** Reads all valid pipe-delimited users from the storage file. */
    public static synchronized ArrayList<User> getUsers(Path filepath) {
        ArrayList<User> users = new ArrayList<>();
        if (!Files.exists(filepath)) {
            return users;
        }
        try (BufferedReader in = Files.newBufferedReader(filepath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = in.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length < 3) {
                    continue;
                }
                users.add(new User(parts[1], parts[2], parts[0]));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    public static ArrayList<User> getUsers(String filepath) {
        return getUsers(Path.of(filepath));
    }

    private static String sanitizeField(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("|", " ").replace("\r", " ").replace("\n", " ").trim();
    }
}

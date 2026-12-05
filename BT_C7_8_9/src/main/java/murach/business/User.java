package murach.business;

import java.io.Serializable;

/** Represents a registered email list or download user. */
public class User implements Serializable {
    private String firstName;
    private String lastName;
    private String email;

    public User() {
        this.firstName = "";
        this.lastName = "";
        this.email = "";
    }

    public User(String firstName, String lastName, String email) {
        this.firstName = firstName == null ? "" : firstName;
        this.lastName = lastName == null ? "" : lastName;
        this.email = email == null ? "" : email;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName == null ? "" : firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName == null ? "" : lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email == null ? "" : email; }
}

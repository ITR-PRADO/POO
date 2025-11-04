public class UserProfile {
    private String username;
    private String email;
    private String password; // Very insecure!

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        this.email = email;
    }

    public String getPassword() {
        return "********"; // Don't expose the real password
    }

    public void setPassword(String password) {
        if (password == null || password.length() <= 8) {
            throw new IllegalArgumentException("Password must be longer than 8 characters.");
        }
        this.password = password;
    }

    public void displayProfile() {
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
    }

}
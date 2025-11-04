public class Main {
    public static void main(String[] args) {
        // Create a user profile
        UserProfile user = new UserProfile();
        user.setUsername("testuser");
        try {
            user.setEmail("test@example.com");
            user.setPassword("aSecurePassword123");
        } catch (IllegalArgumentException e) {
            System.err.println("Error setting user details: " + e.getMessage());
            return;
        }

        // Display the profile
        System.out.println("--- User Profile ---");
        user.displayProfile();
        System.out.println("Password: " + user.getPassword()); // Shows placeholder

        System.out.println("\n--- Exporters ---");

        // Create exporters
        IProfileExporter jsonExporter = new JsonProfileExporter();
        IProfileExporter xmlExporter = new XmlProfileExporter();

        // Export the profile using different exporters
        System.out.print("JSON Export: ");
        jsonExporter.export(user);

        System.out.print("XML Export: ");
        xmlExporter.export(user);

        // --- Demonstrate validation ---
        System.out.println("\n--- Testing Validation ---");
        try {
            System.out.println("\nAttempting to set an invalid email...");
            user.setEmail("invalid-email");
        } catch (IllegalArgumentException e) {
            System.err.println("Caught expected error: " + e.getMessage());
        }

        try {
            System.out.println("\nAttempting to set a short password...");
            user.setPassword("short");
        } catch (IllegalArgumentException e) {
            System.err.println("Caught expected error: " + e.getMessage());
        }
    }
}

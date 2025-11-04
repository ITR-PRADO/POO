public class JsonProfileExporter implements IProfileExporter {
    @Override
    public void export(UserProfile profile) {
        // Logic to export to JSON...
        System.out.println("{\"username\": \"" + profile.getUsername() + "\"}");
    }
}

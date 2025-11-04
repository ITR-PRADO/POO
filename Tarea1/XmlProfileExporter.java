public class XmlProfileExporter implements IProfileExporter {
    @Override
    public void export(UserProfile profile) {
        // Logic to export to XML...
        System.out.println("<profile>\n    <username>" + profile.getUsername() + "</username>\n</profile>");
    }
}

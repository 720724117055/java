class ApplicationConfig {
    static String appName;
    static String version;
    static int maxSessions;
    static {
        appName = "Student Management System";
        version = "2.0";
        maxSessions = 100;
        System.out.println("Application Configuration Initialized!");
    }
    static void displayConfig() {
        System.out.println("\nApplication Details:");
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }
    static boolean checkVersion(String requiredVersion) {
        return version.equals(requiredVersion);
    }
}

public class Application{
    public static void main(String[] args) {
        ApplicationConfig.displayConfig();
        String v = "2.0";

        if (ApplicationConfig.checkVersion(v)) {
            System.out.println("\nVersion " + v + " is supported.");
        } else {
            System.out.println("\nVersion " + v + " is not supported.");
        }
    }
}

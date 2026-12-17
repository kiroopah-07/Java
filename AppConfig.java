
class AppConfig {
    static String appName;
    static String version;
    static int maxSessions;

    static {
        appName = "Student Application";
        version = "1.0";
        maxSessions = 100;
        System.out.println("Configuration Loaded");
    }

    static void display() {
        System.out.println("Application: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    static void checkVersion(String v) {
        if (version.equals(v))
            System.out.println("Version Supported");
        else
            System.out.println("Version Not Supported");
    }

    public static void main(String[] args) {
        AppConfig.display();
        AppConfig.checkVersion("1.0");
        AppConfig.checkVersion("2.0");
    }
}

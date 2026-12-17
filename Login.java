
class Login {
    String username;
    int attempts;
    boolean locked = false;

    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded");
    }

    Login(String username) {
        this.username = username;
        attempts = 0;
    }

    void login(boolean correctPassword) {
        if (!isEligible(this)) {
            System.out.println(username + " Account Locked");
            return;
        }

        if (correctPassword) {
            System.out.println(username + " Login Successful");
            attempts = 0;
        } else {
            attempts++;
            System.out.println(username + " Wrong Password");
            if (attempts == maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked");
            }
        }
    }

    static boolean isEligible(Login user) {
        return !user.locked && user.attempts < maxAttempts;
    }

    public static void main(String[] args) {
        Login u1 = new Login("Arun");
        Login u2 = new Login("Bala");
        Login u3 = new Login("Ravi");

        u1.login(true);

        u2.login(false);
        u2.login(false);

        u3.login(false);
        u3.login(false);
        u3.login(false);
        u3.login(true);

        System.out.println("Bala Eligible: " + isEligible(u2));
        System.out.println("Ravi Eligible: " + isEligible(u3));
    }
}

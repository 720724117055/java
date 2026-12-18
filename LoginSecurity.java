class User {
    static int maxAttempts;
    String username;
    String password;
    int attempts = 0;
    boolean locked = false;

    static {
        maxAttempts = 3;
        System.out.println("Login Security Policy Loaded!");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
    }

    User(String name, String pass) {
        username = name;
        password = pass;
    }

    static boolean canLogin(User u) {
        return !u.locked && u.attempts < maxAttempts;
    }

    void login(String enteredPassword) {

        System.out.println("\nUser: " + username);

        if (!canLogin(this)) {
            System.out.println("Account is Locked!");
            return;
        }

        if (password.equals(enteredPassword)) {
            System.out.println("Login Successful!");
            attempts = 0;
        } else {
            attempts++;
            System.out.println("Incorrect Password!");
            System.out.println("Attempts Used: " + attempts);

            if (attempts == maxAttempts) {
                locked = true;
                System.out.println("Account Locked!");
            } else {
                System.out.println("Remaining Attempts: " + (maxAttempts - attempts));
            }
        }
    }
}

public class LoginSecurity {
    public static void main(String[] args) {

        // Creating three user objects
        User u1 = new User("Arun", "1234");
        User u2 = new User("Rahul", "5678");
        User u3 = new User("Priya", "abcd");

        u1.login("1234");
        u2.login("1111");
        u2.login("2222");
        u2.login("3333");
        u2.login("5678");
        u3.login("wrong");
        u3.login("wrong");
        u3.login("abcd");
        System.out.println("\n--- Login Eligibility ---");

        System.out.println("Arun can login: " + User.canLogin(u1));
        System.out.println("Rahul can login: " + User.canLogin(u2));
        System.out.println("Priya can login: " + User.canLogin(u3));
    }
}

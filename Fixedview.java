import java.util.Arrays;
import java.util.List;
public class Fixedview{
    public static void resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
    }
    public static void main(String[] args) {
        String[] roster = {"MANAGER", "WORKER", "SUPERVISOR"};
        resetShiftRoster(roster, "OPEN");
        System.out.println("After resetting:");
        System.out.println(Arrays.toString(roster));
        List<String> list = Arrays.asList(roster);
        list.set(1, "ADMIN");
        System.out.println("After modifying list:");
        System.out.println(Arrays.toString(roster));
        try {
            list.add("WORKER");
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements to fixed-size list!");
        }
    }
}

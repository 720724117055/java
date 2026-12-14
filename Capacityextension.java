import java.util.Arrays;
class Event {
    String name;
    Event(String name) {
        this.name = name;
    }
}
public class Capacityextension{
    public static Event[] growQueue(Event[] current, int newCapacity) {
        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                "New capacity cannot be smaller than current capacity"
            );
        }
        return Arrays.copyOf(current, newCapacity);
    }
    public static void main(String[] args) {
        Event[] current = new Event[3];
        current[0] = new Event("Event A");
        current[1] = new Event("Event B");
        current[2] = new Event("Event C");
        Event[] expanded = growQueue(current, 5);
        for (int i = 0; i < expanded.length; i++) {
            if (expanded[i] != null) {
                System.out.println(expanded[i].name);
            } else {
                System.out.println("null");
            }
        }
    }
}

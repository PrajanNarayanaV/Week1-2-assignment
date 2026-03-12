import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Problem1 {

    private Map<String, Integer> usernameToId;

    private Map<String, Integer> attemptFrequency;

    private AtomicInteger userIdGenerator;

    public Problem1() {
        usernameToId = new ConcurrentHashMap<>();
        attemptFrequency = new ConcurrentHashMap<>();
        userIdGenerator = new AtomicInteger(1);
    }

    public boolean registerUser(String username) {
        if (usernameToId.containsKey(username)) {
            return false;
        }
        int userId = userIdGenerator.getAndIncrement();
        usernameToId.put(username, userId);
        return true;
    }

    public boolean checkAvailability(String username) {

        attemptFrequency.put(username,
                attemptFrequency.getOrDefault(username, 0) + 1);

        return !usernameToId.containsKey(username);
    }


    public List<String> suggestAlternatives(String username) {
        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            String suggestion = username + i;
            if (!usernameToId.containsKey(suggestion)) {
                suggestions.add(suggestion);
            }
        }


        if (username.contains("_")) {
            String alt = username.replace("_", ".");
            if (!usernameToId.containsKey(alt)) {
                suggestions.add(alt);
            }
        }

        return suggestions;
    }

    public String getMostAttempted() {
        String result = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry : attemptFrequency.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                result = entry.getKey();
            }
        }

        return result + " (" + max + " attempts)";
    }

    public static void main(String[] args) {

        Problem1 system = new Problem1();

        system.registerUser("john_doe");
        system.registerUser("admin");

        System.out.println(system.checkAvailability("john_doe"));
        System.out.println(system.checkAvailability("jane_smith"));

        System.out.println(system.suggestAlternatives("john_doe"));
        for (int i = 0; i < 10; i++) {
            system.checkAvailability("admin");
        }

        System.out.println(system.getMostAttempted());
    }
}
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UserServiceTest {
    public static void main(String[] args) {
        UserService userService = new UserService();

        // Test 1: non-empty input
        List<String> input = List.of("Alice", "Bob");
        List<String> result = userService.getUsers(input);
        if (!result.equals(input)) {
            throw new RuntimeException("Test 1 failed: expected " + input + ", got " + result);
        }
        System.out.println("Test 1 passed: non-empty input worked.");

        // Test 2: empty input
        List<String> emptyInput = new ArrayList<>();
        List<String> emptyResult = userService.getUsers(emptyInput);
        if (emptyResult == null || !emptyResult.isEmpty()) {
            throw new RuntimeException("Test 2 failed: expected empty list, got: " + emptyResult);
        }
        System.out.println("Test 2 passed: empty input handled, returned: " + emptyResult);

        // Test 3: null input
        List<String> nullResult = userService.getUsers(null);
        if (nullResult == null || !nullResult.isEmpty()) {
            throw new RuntimeException("Test 3 failed: expected empty list, got: " + nullResult);
        }
        System.out.println("Test 3 passed: null input handled, returned: " + nullResult);
    }
}

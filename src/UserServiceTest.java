import java.util.Arrays;
import java.util.List;

public class UserServiceTest {
    public static void main(String[] args) {
        UserService userService = new UserService();

        // Test null input
        List<String> nullResult = userService.getUsers(null);
        if (nullResult == null || !nullResult.isEmpty()) {
            throw new RuntimeException("Test failed: null input should return an empty list");
        }

        // Test empty list input
        List<String> emptyResult = userService.getUsers(Arrays.asList());
        if (emptyResult == null || !emptyResult.isEmpty()) {
            throw new RuntimeException("Test failed: empty list input should return an empty list");
        }

        // Test normal list input
        List<String> normalInput = Arrays.asList("Alice", "Bob");
        List<String> normalResult = userService.getUsers(normalInput);
        if (normalResult == null || normalResult.size() != 2 || !normalResult.containsAll(normalInput)) {
            throw new RuntimeException("Test failed: normal list input should return the correct sublist of same size");
        }

        System.out.println("All tests passed successfully!");
    }
}

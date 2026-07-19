import java.util.ArrayList;
import java.util.List;

public class UserServiceTest {
    public static void main(String[] args) {
        UserService service = new UserService();

        // Test 1: null input
        try {
            List<String> result = service.getUsers(null);
            if (result != null && result.isEmpty()) {
                System.out.println("Test 1 (null input): PASSED");
            } else {
                System.out.println("Test 1 (null input): FAILED - result was " + result);
                System.exit(1);
            }
        } catch (Exception e) {
            System.out.println("Test 1 (null input): FAILED with exception:");
            e.printStackTrace();
            System.exit(1);
        }

        // Test 2: empty input
        try {
            List<String> result = service.getUsers(new ArrayList<>());
            if (result != null && result.isEmpty()) {
                System.out.println("Test 2 (empty input): PASSED");
            } else {
                System.out.println("Test 2 (empty input): FAILED - result was " + result);
                System.exit(1);
            }
        } catch (Exception e) {
            System.out.println("Test 2 (empty input): FAILED with exception:");
            e.printStackTrace();
            System.exit(1);
        }

        // Test 3: non-empty input
        try {
            List<String> input = List.of("Alice", "Bob");
            List<String> result = service.getUsers(input);
            if (result != null && result.size() == 2 && result.get(0).equals("Alice") && result.get(1).equals("Bob")) {
                System.out.println("Test 3 (non-empty input): PASSED");
            } else {
                System.out.println("Test 3 (non-empty input): FAILED - result was " + result);
                System.exit(1);
            }
        } catch (Exception e) {
            System.out.println("Test 3 (non-empty input): FAILED with exception:");
            e.printStackTrace();
            System.exit(1);
        }

        System.out.println("All tests passed successfully.");
    }
}

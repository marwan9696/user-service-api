import java.util.Collections;
import java.util.List;

public class UserService {
    public List<String> getUsers(List<String> input) {
        // Bug: throws NullPointerException when input is null or empty
        if (input == null || input.isEmpty()) {
            return Collections.emptyList();
        }
        return input.subList(0, input.size());
    }
}

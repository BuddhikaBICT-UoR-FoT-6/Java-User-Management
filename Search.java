import java.util.*;

public class Search {
    public static User findById(List<User> users, int id) {
        return users.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }
    
    public static List<User> findByName(List<User> users, String name) {
        List<User> results = new ArrayList<>();
        for (User user : users) {
            if (user.getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(user);
            }
        }
        return results;
    }
    
    public static List<User> findByRole(List<User> users, String role) {
        List<User> results = new ArrayList<>();
        for (User user : users) {
            if (user.getRole() != null && user.getRole().equals(role)) {
                results.add(user);
            }
        }
        return results;
    }
    
    public static User findFirst(List<User> users, String condition) {
        return users.isEmpty() ? null : users.get(0);
    }
}
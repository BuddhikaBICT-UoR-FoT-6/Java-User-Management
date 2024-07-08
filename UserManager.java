import java.util.*;

public class UserManager {
    private List<User> users = new ArrayList<>();
    
    public void addUser(User u) {
        users.add(u);
        Repository.save(u);
        System.out.println("Added user: " + u.getName());
    }
    
    public void deleteUser(int id) {
        users.removeIf(u -> u.getId() == id);
        Repository.delete(id);
        System.out.println("Deleted user with ID: " + id);
    }
    
    public void listUsers() {
        for(User u : users) {
            System.out.println("[" + u.getId() + "] " + u.getName() + " - " + u.getRole());
        }
    }
    
    public void searchUser(String name) {
        List<User> results = Search.findByName(users, name);
        for (User u : results) {
            System.out.println("Found: " + u.getName());
        }
    }
    
    public void updateUser(int id, String newName, String newRole) {
        User user = Search.findById(users, id);
        if (user != null) {
            user.setName(newName);
            user.setRole(newRole);
            System.out.println("Updated user: " + newName);
        }
    }
    
    public User getUser(int id) {
        return Search.findById(users, id);
    }
}
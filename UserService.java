import java.util.List;

public class UserService {
    private UserManager manager = new UserManager();
    
    public User getUser(int id) {
        return Repository.findById(id);
    }
    
    public List<User> getAllUsers() {
        return Repository.findAll();
    }
    
    public boolean createUser(User user) {
        if (Validator.isValidUser(user)) {
            Repository.save(user);
            return true;
        }
        return false;
    }
    
    public boolean updateUser(User user) {
        if (Validator.isValidUser(user)) {
            Repository.update(user);
            return true;
        }
        return false;
    }
    
    public boolean deleteUser(int id) {
        User user = Repository.findById(id);
        if (user != null) {
            Repository.delete(id);
            return true;
        }
        return false;
    }
    
    public List<User> searchByName(String name) {
        return Search.findByName(Repository.findAll(), name);
    }
}
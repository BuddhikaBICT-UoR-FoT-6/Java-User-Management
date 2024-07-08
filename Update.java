public class Update {
    private UserService service = new UserService();
    
    public void updateUser(User u) {
        if (u == null || u.getId() == 0) {
            System.out.println("Invalid user");
            return;
        }
        
        User existing = service.getUser(u.getId());
        if (existing != null) {
            Repository.update(u);
            System.out.println("User updated: " + u.getName());
        } else {
            System.out.println("User not found");
        }
    }
    
    public void updateName(int userId, String newName) {
        User user = service.getUser(userId);
        if (user != null) {
            user.setName(newName);
            Repository.update(user);
            System.out.println("Name updated");
        }
    }
    
    public void updateRole(int userId, String newRole) {
        User user = service.getUser(userId);
        if (user != null) {
            user.setRole(newRole);
            Repository.update(user);
            System.out.println("Role updated");
        }
    }
}
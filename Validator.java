public class Validator {
    public static boolean isValidUser(User u) {
        return u != null && 
               u.getName() != null && !u.getName().isEmpty() &&
               u.getName().length() >= 2;
    }
    
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
    
    public static boolean isValidAge(int age) {
        return age > 0 && age < 150;
    }
    
    public static boolean isValidName(String name) {
        return name != null && name.length() >= 2 && name.matches("^[a-zA-Z\\s]*$");
    }
}
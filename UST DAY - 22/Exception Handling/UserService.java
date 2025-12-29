class UserService{
    public static void registerUser(String username, String password) throws InvalidUserDataException{
        if((username == null || username.isEmpty()) || (password == null || password.length() < 8)){
            System.out.println("User " + username + " registered successfully.");
        }
    }
    public static void deleteUser(String userId) throws OperationDeniedException{
        if("admin".equalsIgnoreCase(userId)){
            throw new OperationDeniedException("admin cannot deleted as user");
        }
        System.out.println("User " + userId + " deleted successfully.");
    }
    public static void main(String[] args) {
        try{
        UserService.registerUser("testuser","securepass123");
        UserService.registerUser(null,"short");
        }catch(Exception e){
                System.out.println("Registration Failed: " + e.getMessage());
        }
        try{
             UserService.deleteUser("admin");
        UserService.deleteUser("normaluser");
        }catch(Exception e){
                System.out.println("Deletion Failed: " + e.getMessage());
        }
    }
}
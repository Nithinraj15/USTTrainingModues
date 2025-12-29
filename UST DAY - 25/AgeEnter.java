public class AgeEnter {
    public static void getAge(int age) throws InvalidAgeException {
        if(age < 18){
            throw new InvalidAgeException("To Study in School you age is < 18");
        }else{
            System.out.println("You can enter School");
        }
    }
    public static void main(String[] args) {
        try {
            AgeEnter.getAge(17);
        } catch (InvalidAgeException ex) {
            System.err.println(ex.getMessage());
        }
    }
}

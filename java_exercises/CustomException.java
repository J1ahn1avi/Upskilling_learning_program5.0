import java.util.*;

class InvalidAgeException extends Exception{
    public InvalidAgeException(String message){
        super(message);
    }
}
class CustomException{
    public static void main(String [] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("enter your age:");
        int age=scan.nextInt();
        try{
            if(age<18){
                throw new InvalidAgeException("Age must be 18 or above to vote.");
            }
            System.out.println("You are eligible to vote.");
        }catch(InvalidAgeException e){
            System.out.println("Caught an exception: " + e.getMessage());
        }
        scan.close();
    }

}
//run with java -cp . CustomException
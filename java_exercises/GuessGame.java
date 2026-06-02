import java.util.Scanner;
class GuessGame{
    public static void main(String [] args){
        Scanner scan=new Scanner(System.in);
        //Generate a random number between 1 and 100.

        int randomNumber=(int)(Math.random()*100)+1;
        System.out.println("Guess the number.");
        int user=scan.nextInt();
        while(user!=randomNumber){
            if(user>randomNumber){
                System.out.println("Too high! Try again.");
            }
            else{
                System.out.println("Too low! Try again.");
            }
            user=scan.nextInt();
        }
        System.out.println("Correct! The number was " + randomNumber);
    }
}
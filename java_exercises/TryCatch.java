import java.util.*;
class TryCatch{
    public static void main(String [] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number:");
        int a=scan.nextInt();
        System.out.println("Enter another number:");
        int b=scan.nextInt();
        try{
            int res=a/b;
            System.out.println(res);
        }catch(ArithmeticException e){
            System.out.println("Cannot divide by zero.");
        }
    }
}
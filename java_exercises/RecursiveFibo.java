import java.util.*;
class RecursiveFibo{
    public static int fib(int n){
        if(n==0) return 0;
        else if(n==1) return 1;
        else return fib(n-1)+fib(n-2);
    }

    public static void main(String [] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a positive number: ");
        int n=scan.nextInt();
        System.out.println(fib(n));
    }
}
import java.util.*;
class FactorialCal{
    public static void main(String [] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("enter a positive number: ");
        int n=scan.nextInt();
        int f0=0;
        int f1=1;
        int f2=1;
        for(int i=2;i<=n;i++){
            f2=f1+f2;
            f0=f1;
            f1=f2;
        }
        System.out.println(f2);
    }
}
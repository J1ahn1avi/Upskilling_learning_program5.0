import java.util.*;
class TypeCast{
    public static void main(String [] args){
        Scanner scan=new Scanner(System.in);
        double a=scan.nextDouble();
        int b = (int) a;
        System.out.println("Original double value: " + a);
        System.out.println("Casted int value: " + b);

        
        int c = 10;
        double d = (double) c;
        System.out.println("Original int value: " + c);
        System.out.println("Casted double value: " + d);
    }
}
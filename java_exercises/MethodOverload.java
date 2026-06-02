import java.util.Scanner;
class MethodOverload{
    public static int square(int num){
        return num*num;
    }
    public static int cube(int num){
        return num*num*num;
    }
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=scan.nextInt();
        System.out.println(square(n));
        System.out.println(cube(n));
    }
}
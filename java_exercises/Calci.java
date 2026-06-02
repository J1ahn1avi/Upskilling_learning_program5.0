import java.util.Scanner;
public class Calci {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        System.out.print("Choose the operation (1-4): 1. Add 2. Subtract 3. Multiply 4. Divide: ");
        String ch = scan.next();
        switch (ch) {
            case "1":
                System.out.println(a + b);
                break;
            case "2":
                System.out.println(a - b);
                break;
            case "3":
                System.out.println(a * b);
                break;
            case "4":
                System.out.println(a / b);
                break;
            default:
                System.out.println("Invalid operator");
        }
    }
}
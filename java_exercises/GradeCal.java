import java.util.*;
class GradeCal{
    public static void main(String[] main){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter your score: ");
        int score=scan.nextInt();
        if(score>=90){
            System.out.println("Grade: A");
        }
        else if(score>=80){
            System.out.println("Grade: B");
        }
        else if(score>=70){
            System.out.println("Grade: C");
        }
        else if(score>=60){
            System.out.println("Grade: D");
        }
        else{
            System.out.println("Grade: F");
        }
    }
}
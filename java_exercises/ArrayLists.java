import java.util.*;
class ArrayLists{
    public static void main(String[] args){
        ArrayList<String> names=new ArrayList<>();
        Scanner scan=new Scanner(System.in);
        System.out.println("Number of students: ");
        int n=scan.nextInt();
        scan.nextLine();
        for(int i=0;i<n;i++){
            System.out.println("Enter name of student "+(i+1)+": ");
            String name=scan.nextLine();
            names.add(name);
        }
        System.out.println("Names of students:");
        for(String i:names){
            System.out.println(i);
        }

    }
}
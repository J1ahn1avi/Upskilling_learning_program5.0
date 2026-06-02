import java.util.Scanner;
class StringRev{
    public static void main(String [] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a string:");
        String s=scan.nextLine();
        //using loop
        String rev="";
        for(int i=s.length()-1;i>=0;i--){
            rev+=s.charAt(i);
        }
        System.out.println("Reversed string: " + rev);
        //using StringBuilder
        StringBuilder sb=new StringBuilder(s);  
        System.out.println("Reversed string using StringBuilder: " + sb.reverse().toString());
    }
}
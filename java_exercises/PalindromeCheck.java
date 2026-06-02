import java.util.Scanner;
class PalindromeCheck{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        //Remove any non-alphanumeric characters and convert to lowercase.
        String temp=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        String rev="";
        for(int i=temp.length()-1;i>=0;i--){
            rev+=temp.charAt(i);
        }
        System.out.println(temp.equals(rev));
    }
}
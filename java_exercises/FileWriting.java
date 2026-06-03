import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
public class FileWriting {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String text = scan.nextLine();
        try{
            FileWriter writer = new FileWriter("output.txt");
            writer.write(text);
            writer.close();
            System.out.println("Data written successfully.");
        } catch (IOException e) {
            System.out.println("An error occured.");
        }
        scan.close();
    }
}

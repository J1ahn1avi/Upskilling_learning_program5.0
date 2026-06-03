import java.util.*;
import java.io.*;
class FileReading{
    public static void main(String[] args){
        try{
            File file=new File("output.txt");
            Scanner reader=new Scanner(file);
            while(reader.hasNextLine()){
                String data=reader.nextLine();
                System.out.println(data);
            }
            reader.close();
        }
        catch(FileNotFoundException e){
            System.out.println("file not found.");
        }
    }
}
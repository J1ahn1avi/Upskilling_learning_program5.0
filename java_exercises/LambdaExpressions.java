import java.util.*;
public class LambdaExpressions {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Jahnavi");
        names.add("Bob");
        names.add("Aarohi");
        names.add("David");

        Collections.sort(names, (a, b) -> a.compareTo(b));
        
        System.out.println("Sorted List: ");
        for (String n : names) {
            System.out.println(n);
        }
    }
}

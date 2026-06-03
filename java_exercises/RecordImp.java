import java.util.*;

record Person(String name, int age) {}
public class RecordImp {
    public static void main(String[] args) {
        Person p1=new Person("Jahnavi", 22);
        Person p2 = new Person("Bob", 25);
        Person p3 = new Person("Jahnavi", 22);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        List<Person> people = Arrays.asList(p1, p2, p3);

        people.stream().sorted((a,b) -> Integer.compare(b.age(), a.age())).forEach(System.out::println);

    }
}

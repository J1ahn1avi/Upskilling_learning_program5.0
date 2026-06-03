import java.util.*;

class HashMaps {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter number of students: ");
        int n = scan.nextInt();
        scan.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("Enter Student ID:");
            int id = scan.nextInt();
            scan.nextLine();

            System.out.println("Enter Student Name:");
            String name = scan.nextLine();
            map.put(id, name);
        }
        System.out.println("Enter ID to search: ");
        int searchId = scan.nextInt();
        String searchedName = map.get(searchId);
        if (searchedName != null) {
            System.out.println("Student Name: " + searchedName);
        } else {
            System.out.println("Student not found.");
        }
        scan.close();
    }
}
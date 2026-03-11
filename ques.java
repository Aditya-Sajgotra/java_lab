import java.util.*;

public class ques {

    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();

        String name;

        Integer marks;

        Integer n;

        System.out.println("Enter the number of entries :");

        Scanner s1 = new Scanner(System.in);

        n = s1.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.println("Enter the name of the student :");

            name = s1.next();

            System.out.println("Enter the marks of the student :");

            marks = s1.nextInt();

            map.put(name, marks);

        }

        for (String key : map.keySet()) {

            System.out.println("Name :" + key + " Marks:" + map.get(key));

        }

        int max = Collections.max(map.values());

        for (String key : map.keySet()) {

            if (map.get(key) == max) {

                System.out.println("Student :" + key + " has Max marks :" + max);

            }

        }

        int sum = 0;

        for (String key : map.keySet()) {

            sum += map.get(key);

        }

        System.out.println("Avg marks :" + sum / map.size());

        TreeMap<Integer, String> tree = new TreeMap<>(Collections.reverseOrder());

        for (String key : map.keySet()) {

            tree.put(map.get(key), key);

        }

        System.out.println("Descending order :");

        for (Integer key : tree.keySet()) {

            System.out.println("Name :" + tree.get(key) + " marks :" + key);

        }

    }
}
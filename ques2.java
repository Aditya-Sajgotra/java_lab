import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class ques2 {

    public static void main(String[] args) throws FileNotFoundException {

        Map<String, Integer> map = new HashMap<>();
        File obj = new File("hello.txt");
        Scanner s1 = new Scanner(obj);

        int totalWords = 0;
        String longest = "";

        while (s1.hasNextLine()) {
            String data = s1.nextLine();

            String[] wordsArr = data.split("\\s+");

            for (String word : wordsArr) {

                word = word.toLowerCase();
                totalWords++;

                map.put(word, map.getOrDefault(word, 0) + 1);

                if (word.length() > longest.length()) {
                    longest = word;
                }
            }
        }

        System.out.println("Total words " + totalWords);
        System.out.println("OCccurences of words");

        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }

        System.out.println("Longest word " + longest);
    }
}
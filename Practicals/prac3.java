public class prac3 {
    public static void main(String[] args) {

        String text = "Java";

        System.out.println("Length is " + text.length());

        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());

        System.out.println("Substring is " + text.substring(1, 3));

        System.out.println("Replaced string is " + text.replace('a', '@'));

        System.out.println("Contains 'Ja' " + text.contains("Ja"));
    }
}

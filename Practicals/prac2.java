public class prac2 {
    public static void main(String[] args) {
        String s = "25";
        System.out.println(s.getClass().getName());

        Integer a = Integer.parseInt(s);
        System.out.println(a.getClass().getName());

        String d = Integer.toString(a);
        System.out.println(d.getClass().getName());


        System.out.println("Next number is " + (a + 1));
    }
}

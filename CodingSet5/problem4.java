import java.util.*;

public class problem4 {
    public static void main(String[] args) {
        String s1,s2;
        Scanner s = new Scanner(System.in);
        s1 = s.next();
        s2 = s.next();
        try{
            int a = Integer.parseInt(s1);
            int b = Integer.parseInt(s2);
            System.out.println(a/b);
        }
        catch(NumberFormatException e){
            System.out.println("enter a valid number");
        }
        catch(ArithmeticException e){
            System.out.println("Cant divide by zero");
        }
    }
}

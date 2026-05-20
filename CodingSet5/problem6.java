import java.util.*;

public class problem6 {
    public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);
        String a =  s1.next();

        try{
            int b = Integer.parseInt(a);
            System.out.println(b);
        }
        catch(NumberFormatException e){
            System.out.println("enter a valid number");
        }
        finally{
            System.out.println("Ended");
        }
    }
}

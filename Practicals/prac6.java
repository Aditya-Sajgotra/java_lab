import java.util.Scanner;

public class prac6 {
    public static void main(String[] args) {
        int a,b;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a ");
        a = s.nextInt();
        System.out.println("Enter b");
        b = s.nextInt();

        try{
            double c = a/b;
            System.out.println("Answer is " + c);
        }
        catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
}

import java.util.*;

public class problem7 {
    public static void main(String[] args) {
        class AgeError extends Exception {
            AgeError(String m) {
                super("Invalid Age");
            }
        }

        class AgeCheck {
            void checkAge(int a) throws AgeError {
                if (a < 18) {
                    throw new AgeError("Age < 18");
                }
            }
        }
        Scanner s1 = new Scanner(System.in);
        int b = s1.nextInt();
        AgeCheck a1 = new AgeCheck();

        try {
            a1.checkAge(b);
            System.out.println("Valid Age");
        } catch (AgeError e) {
            System.out.println(e.getMessage());
        }

    }
}

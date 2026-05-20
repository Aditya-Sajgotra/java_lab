import java.util.*;

public class problem8 {
    public static void main(String[] args) {
        class InsufficientBalance extends Exception {
            InsufficientBalance(String m) {
                super(m);
            }
        }
        class Bank {
            int accNo;
            int bal;

            Bank(int a, int b) {
                accNo = a;
                bal = b;
            }

            void deduct(int a) throws InsufficientBalance {
                if (bal < a) {
                    throw new InsufficientBalance("Not enough amount");
                } else {
                    bal -= a;
                    System.out.println("Deduction successful");
                }
            }

        }
        Bank b1 = new Bank(123, 100000);
        try {
            b1.deduct(99999999);
        } catch (InsufficientBalance e) {
            System.out.println(e.getMessage());
        }
    }
}

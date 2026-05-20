import java.util.Scanner;

class InsufficientBalance extends Exception{
    InsufficientBalance(String m){
        super(m);
    }
}
class Bank{
    int accNo;
    int bal;
    Bank(int a, int b){
        accNo = a;
        bal = b;
    }
    void withdraw(int b) throws InsufficientBalance{
        if(bal < b){
            throw new InsufficientBalance("Not enough Balance");
        }
        else{
            bal-= b;
            System.out.println("Withdraw successful");
        }
    }
}
public class prac7 {
    public static void main(String[] args) {
        int amount;
        System.out.println("Enter amount");
        Scanner s = new Scanner(System.in);
        amount = s.nextInt();
        Bank b = new Bank(123, 9000);
        try{
            b.withdraw(amount);
        }
        catch(InsufficientBalance e ){
            System.out.println(e.getMessage());
        }
    }
}

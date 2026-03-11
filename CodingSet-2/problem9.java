public class problem9 {
    public static void main(String[] args) {
        class BankAccount{
            String accountHolderName;
            double balance;

            BankAccount(String n, double b){
                accountHolderName = n;
                balance = b;
            }

            void display(){
                System.out.println("balance : " + balance);
            }
            void deposit(double amount){
                balance += amount;
                display();
            }
        }
        BankAccount b = new BankAccount("abc", 50000);
        b.deposit(1000000);
    }    
}
